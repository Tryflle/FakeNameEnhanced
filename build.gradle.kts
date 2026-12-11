plugins {
    id("net.fabricmc.fabric-loom-remap") version("1.17.+")
    id("ploceus") version("1.17.+")
    kotlin("jvm") version "2.3.0"
    kotlin("plugin.serialization") version "2.3.0"
}

group = "com.github.tryflle"
version = "mod_version"()
base.archivesName = "FakeNameEnhanced-$version+1.8.9-ORNITHE"

ploceus {
    setIntermediaryGeneration(2)
}

repositories {
    maven("https://repo.polyfrost.org/releases/")
}

dependencies {
    minecraft("com.mojang:minecraft:${"minecraft_version"()}")
    mappings(loom.layered {
        mappings(ploceus.featherMappings("feather_version"()))
    })

    modImplementation("net.fabricmc:fabric-loader:${"fabric_version"()}")
    modImplementation("org.polyfrost.oneconfig:mod-toggles:1.0.0")
    ploceus.dependOsl("0.21.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
    modLocalRuntime("org.polyfrost:mod-api-fabric:1.0.2+build.3+mc1.8.9")
}

tasks.processResources {
    val v = project.version
    inputs.property("version", v)

    filesMatching("fabric.mod.json") {
        expand("version" to v)
    }
}

operator fun String.invoke() = rootProject.providers.gradleProperty(this).orNull
    ?: error("Property $this not found")