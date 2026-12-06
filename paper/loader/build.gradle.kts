plugins {
    id("shadow-plugin")

    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(libs.masher)
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }

    shadowJar {
        from(project(":paper").tasks.jar.get())

        manifest {
            attributes(mapOf("paperweight-mappings-namespace" to "mojang"))
        }
    }
}