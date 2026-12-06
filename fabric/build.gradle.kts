plugins {
    alias(libs.plugins.fabric.loom)

    `java-plugin`
}

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)
    compileOnly(libs.masher)

    minecraft(libs.minecraft)
}

tasks {
    jar {
        archiveFileName.set("${project.name}.jarinjar")
    }
}