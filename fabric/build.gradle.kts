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

    minecraft(libs.minecraft)
}