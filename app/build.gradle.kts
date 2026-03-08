plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.jacknic.android.management"
}

dependencies {
    api(projects.data)

    implementation(androidx.navigation.navigationCompose)
    implementation(androidx.navigation.navigationUiKtx)
    implementation(androidx.hilt.hiltNavigationCompose)
    implementation(androidx.composeFoundation.foundation)
    implementation(androidx.composeFoundation.foundationLayout)
    implementation(androidx.composeMaterial.materialIconsExtended)
    implementation(androidx.composeMaterial3.material3)
    implementation(androidx.composeMaterial.material)

    implementation(libs.coil)
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
}