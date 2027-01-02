plugins {
    id("com.gradleup.shadow")
    id("java-plugin")
}

tasks {
    shadowJar {
        archiveClassifier.set("")

        mergeServiceFiles()
    }

    build {
        dependsOn(shadowJar)
    }
}