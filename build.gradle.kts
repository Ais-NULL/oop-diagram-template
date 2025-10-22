plugins {
    kotlin("jvm") version "2.1.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Tambahkan JUnit di sini kalau nanti mau pakai unit test
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

kotlin {
    // Sesuaikan dengan versi JDK yang kamu pakai (17 atau 21)
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}

application {
    // Menentukan file main (MainCheck.kt)
    mainClass.set("com.polman.oop.diagram2code.MainCheckKt")
}
