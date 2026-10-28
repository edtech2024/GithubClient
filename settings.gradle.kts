pluginManagement {
    repositories {
        mavenCentral()
        google()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        google()
    }
    versionCatalogs {
        create("libs")
    }
}

rootProject.name = "GithubClient"

include(":app")
include(":shared:core:domain")
include(":shared:core:network")
include(":shared:core:database")
