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
}

rootProject.name = "Monochrome"

// Tryptify for Windows alone (docs/windows-port.md). The Android app and its
// modules stay in tryptz/Tryptify; this repository has no Android module, so
// the -Ptryptify.desktopOnly=true that build needed changes nothing here.
include(":desktop")
