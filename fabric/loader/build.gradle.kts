plugins {
    alias(libs.plugins.fabric.loom)

    `java-plugin`
}

project.group = "${rootProject.group}.paper"

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    implementation(libs.masher)

    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)

    minecraft(libs.minecraft)
}

tasks {
    jar {
        from(project(":fabric").tasks.jar)
    }
}