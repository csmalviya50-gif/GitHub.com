pluginManagement {
    repositories {
        google()
        mavenCentral()
        // Mirror of Maven Central; some artifacts are only reachable here.
        maven { url = uri("https://repo1.maven.org/maven2") }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://repo1.maven.org/maven2") }
        gradlePluginPortal()
    }
}

rootProject.name = "BattleRoyale"
include(":app")
