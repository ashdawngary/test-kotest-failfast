plugins {
    kotlin("jvm") version "2.2.20"
}

repositories {
    mavenCentral()
}

dependencies {
    // Keep all Kotlin libs on the same version as the plugin:
    implementation(platform("org.jetbrains.kotlin:kotlin-bom:2.2.20"))
    implementation(kotlin("stdlib"))

    testImplementation("io.kotest:kotest-runner-junit5:6.0.4")
    testImplementation("io.kotest:kotest-assertions-core:6.0.4")
}

tasks.test {
    useJUnitPlatform()
    testLogging { events("passed", "skipped", "failed") }
}

kotlin {
    jvmToolchain(17)
}
