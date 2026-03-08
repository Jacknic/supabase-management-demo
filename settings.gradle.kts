@file:Suppress("UnstableApiUsage")

import org.gradle.api.internal.FeaturePreviews


pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }

    versionCatalogs {
        create("androidx") {
            from("androidx.gradle:gradle-version-catalog:2025.12.00")
        }
        create("supabase") {
            from("com.jacknic.catalog:supabase:3.3.0")
        }
        create("ktor") {
            from("io.ktor:ktor-version-catalog:3.3.3")
        }
    }
}
rootProject.name = "Management"
enableFeaturePreview(FeaturePreviews.Feature.TYPESAFE_PROJECT_ACCESSORS.name)


include(":app")
include(":data")