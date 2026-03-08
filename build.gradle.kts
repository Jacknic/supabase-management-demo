import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import com.android.build.gradle.internal.api.BaseVariantOutputImpl
import com.android.build.gradle.internal.dsl.BaseAppModuleExtension
import com.android.sdklib.AndroidVersion.VersionCodes
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.compose.compiler) apply false
}

/**
 * 获取 Git 标签
 */
fun getGitTag(dir: String): String? {
    try {
        val undefined = "undefined"
        val process = Runtime.getRuntime().exec(
            arrayOf("git", "-C", dir, "name-rev", "--name-only", "--tags", "HEAD")
        )
        process.waitFor()
        val bufferedReader = process.inputStream.bufferedReader()
        val tag = bufferedReader.readLine()?.trim()
        if (tag != undefined) {
            return tag
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return null
}

/**
 * Android 模块统一配置
 */
fun Project.androidCommon() {
    extensions.configure<CommonExtension<*, *, *, *, *, *>>("android") {
        compileSdk = VersionCodes.BAKLAVA
        defaultConfig {
            minSdk = VersionCodes.N
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }

        buildFeatures {
            buildConfig = true
        }

        pluginManager.withPlugin(libs.plugins.compose.compiler.get().pluginId) {
            buildFeatures {
                compose = true
            }
            composeOptions {
                kotlinCompilerExtensionVersion = androidx.composeCompiler.compiler.get().version
            }
        }
    }
    dependencies {
        "testImplementation"(libs.junit)
        "androidTestImplementation"(androidx.testExt.junit)
    }
}

/**
 * 应用模块统一配置
 */
fun Project.androidApplication() = extensions.configure<BaseAppModuleExtension>("android") {
    androidCommon()

    signingConfigs {

        create("aosp") {
            keyAlias = "debugkey"
            storePassword = "android"
            keyPassword = "android"
            storeFile = rootProject.file("aosp.jks")
        }

        create("app") {
            initWith(getByName("aosp"))
        }
    }

    defaultConfig {
        applicationId = namespace
        targetSdk = VersionCodes.BAKLAVA
        versionCode = 1
        versionName = "0.1.0"
        signingConfig = signingConfigs["app"]
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        ndk {
            abiFilters.add("arm64-v8a")
        }
    }

    androidResources {
        @Suppress("UnstableApiUsage")
        localeFilters += listOf("zh-rCN")
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs["app"]
        }
        release {
            isMinifyEnabled = true
            signingConfig = signingConfigs["app"]
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
        }
    }

    packaging {
        resources {
            excludes += "/META-INF/**"
            excludes += "**/DebugProbesKt.bin"
        }
    }

    applicationVariants.all {
        if (buildType.name == "release") {
            outputs.forEach {
                val outputImpl = it as BaseVariantOutputImpl
                outputImpl.outputFileName = "${applicationId}-v${versionName}-$baseName.apk"
            }
        }
    }

    dependencies {
        "implementation"(androidx.appcompat.appcompat)
        "implementation"(androidx.lifecycle.lifecycleRuntime)
        "androidTestImplementation"(androidx.testEspresso.espressoCore)
    }
}

/**
 * 库模块统一配置
 */
fun Project.androidLibrary() = extensions.configure<LibraryExtension>("android") {
    pluginManager.apply("maven-publish")
    androidCommon()
    val names = mutableListOf(libs.catalog.get().group)
    names.add(name.replace("-", "."))
    namespace = names.joinToString(".")
    defaultConfig {
        consumerProguardFiles("consumer-rules.pro")
    }
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

/**
 * 库发布配置统一处理
 */
fun Project.mavenPublish() {
    configure<PublishingExtension> {
        repositories {
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/Jacknic/hmios-core")
                credentials {
                    username = System.getenv("GITHUB_ACTOR")
                    password = System.getenv("GITHUB_TOKEN")
                }
            }
        }
        publications {
            create<MavenPublication>("main") {
                val groupIdBuilder = StringBuilder(libs.catalog.get().group)
                if (parent != null && parent != rootProject) {
                    val parentName = parent!!.name
                    artifactId = "${parentName}-${project.name}"
                }
                groupId = groupIdBuilder.toString()
                var targetComponent: SoftwareComponent? = components.findByName("release")
                if (targetComponent == null) {
                    targetComponent = components.first {
                        it.name in listOf("java", "versionCatalog")
                    }
                    tasks.firstOrNull {
                        it.name in listOf("releaseSourcesJar", "kotlinSourcesJar")
                    }?.let { artifact(it) }
                }
                from(targetComponent!!)
                pom {
                    version = version
                    description.set(project.description)
                }
            }
        }
    }
}

/**
 * Hilt android 配置
 */
fun Project.hiltAndroid() {
    dependencies {
        "implementation"(libs.hilt.android)
        "ksp"(libs.hilt.compiler)
        "androidTestImplementation"(androidx.hilt.hiltCommon)
    }
}

/**
 * Kotlin android 配置
 */
fun Project.kotlinAndroid() {
    extensions.configure<KotlinAndroidProjectExtension>("kotlin") {
        jvmToolchain(17)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    dependencies {
        "testImplementation"(kotlin("test"))
        "androidTestImplementation"(kotlin("test"))
    }
}

/**
 * Compose 模块配置
 */
fun Project.kotlinCompose() {
    dependencies {
        "implementation"(androidx.activity.activityCompose)
        "implementation"(androidx.appcompat.appcompat)
        "implementation"(androidx.composeUi.ui)
        "implementation"(androidx.composeFoundation.foundationLayout)
        "implementation"(androidx.composeUi.uiToolingPreview)
        "implementation"(androidx.composeMaterial3.material3)
        "debugImplementation"(androidx.composeUi.uiTooling)
        "debugImplementation"(androidx.composeUi.uiTestManifest)
        "androidTestImplementation"(androidx.composeUi.uiTestJunit4)
    }
}

/**
 * 配置Kotlin模块
 */
fun Project.kotlinJvm() {
    pluginManager.apply("maven-publish")
    configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    configure<KotlinJvmProjectExtension> {
        compilerOptions {
            target {
                jvmTarget.set(JvmTarget.JVM_17)
            }
        }
    }
    dependencies {
        "testImplementation"(kotlin("test"))
        "testImplementation"(libs.junit)
    }
}

val gitTag = getGitTag(projectDir.absolutePath)

subprojects {
    pluginManager.withPlugin("kotlin") { kotlinJvm() }
    pluginManager.withPlugin("com.android.application") { androidApplication() }
    pluginManager.withPlugin("com.android.library") { androidLibrary() }
    pluginManager.withPlugin("org.jetbrains.kotlin.android") { kotlinAndroid() }
    pluginManager.withPlugin("org.jetbrains.kotlin.plugin.compose") { kotlinCompose() }
    pluginManager.withPlugin("com.google.dagger.hilt.android") { hiltAndroid() }
    pluginManager.withPlugin("maven-publish") {
        version = gitTag ?: "${libs.versions.module.get()}-SNAPSHOT"
        afterEvaluate { mavenPublish() }
    }
}