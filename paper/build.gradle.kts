plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(libs.masher)
}

tasks {
    jar {
        archiveFileName.set("${project.name}.jarinjar")
    }
}