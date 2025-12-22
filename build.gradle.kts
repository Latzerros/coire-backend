plugins {
    kotlin("jvm") version libs.versions.kotlin.get()
}

group = "net.coire"

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.bundles.ktor.server)
    implementation(libs.bundles.kotlinx.serialization)
    implementation(libs.bundles.slf4j)
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}