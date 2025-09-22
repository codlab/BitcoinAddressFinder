import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

@Suppress("DSL_SCOPE_VIOLATION")
plugins {
    application
    alias(libs.plugins.kotlin.jvm)
}

val mainClassInManifest = "net.ladenthin.bitcoinaddressfinder.cli.Main"

group = "net.ladenthin.bitcoinaddressfinder"
version = "0.0.1"

repositories {
    mavenCentral()
    google()
    mavenLocal()
}

application {
    mainClass.set(mainClassInManifest)

    applicationDefaultJvmArgs =
        listOf("-Xmx4096M")
}

tasks.withType<Jar> {
    duplicatesStrategy = DuplicatesStrategy.INCLUDE

    manifest {
        attributes["Main-Class"] = mainClassInManifest
    }
}

dependencies {
    api("org.java-websocket:Java-WebSocket:1.6.0")
    api("org.zeromq:jeromq:0.6.0")
    api("org.jspecify:jspecify:1.0.0")
    api("org.bitcoinj:bitcoinj-core:0.17")
    api("com.google.guava:guava:33.5.0-jre")
    api("com.google.code.gson:gson:2.13.2")
    api("org.yaml:snakeyaml:2.5")
    api("org.slf4j:slf4j-api:2.0.17")
    api("ch.qos.logback:logback-classic:1.5.18")
    api("org.apache.maven:maven-artifact:3.9.11")

    api("org.lmdbjava:lmdbjava:0.9.1")
    api("org.jocl:jocl:2.0.5")
    api("commons-io:commons-io:2.20.0")
    api("commons-codec:commons-codec:1.19.0")

    testImplementation("org.hamcrest:hamcrest:3.0")
    testImplementation("org.mockito:mockito-core:5.20.0")
    testImplementation("com.tngtech.java:junit-dataprovider:1.13.1")

    testApi(kotlin("test"))
}

tasks {
    withType<KotlinCompile> {
        kotlinOptions {
            jvmTarget = libs.versions.java.get()
        }
    }

    withType<JavaCompile> {
        options.compilerArgs.addAll(listOf("--add-exports", "java.base/sun.nio.ch=ALL-UNNAMED"))
        options.compilerArgs.addAll(listOf("--add-opens=java.base/java.lang=ALL-UNNAMED"))
        options.compilerArgs.addAll(
            listOf(
                "--add-opens",
                "java.base/java.lang.reflect=ALL-UNNAMED"
            )
        )
        options.compilerArgs.addAll(listOf("--add-opens", "java.base/java.io=ALL-UNNAMED"))
        options.compilerArgs.addAll(listOf("--add-exports", "jdk.unsupported/sun.misc=ALL-UNNAMED"))
        options.compilerArgs.addAll(listOf("--add-exports", "java.base/jdk.internal.misc=ALL-UNNAMED"))
        options.compilerArgs.addAll(listOf("--add-exports", "java.base/jdk.internal.ref=ALL-UNNAMED"))

        sourceCompatibility = libs.versions.java.get()
        targetCompatibility = libs.versions.java.get()
    }
}
