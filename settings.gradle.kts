pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")

        gradlePluginPortal()
    }
}

rootProject.name = "GradleTemplate"

include("paper", "fabric")

listOf(
    "paper/loader" to "paper-loader",
    "fabric/loader" to "fabric-loader",
).forEach {
    includeProject(it.first, it.second)
}

fun includeProject(name: String) {
    includeProject(name) {
        this.name = name
    }
}

fun includeProject(folder: String, name: String) {
    includeProject(name) {
        this.name = name
        this.projectDir = file(folder)
    }
}

fun includeProject(name: String, block: ProjectDescriptor.() -> Unit) {
    include(name)
    project(":$name").apply(block)
}