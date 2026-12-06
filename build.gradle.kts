plugins {
    java
    alias(libs.plugins.shadow)
}

group = "me.cworldstar"
version = properties["version"] as String

repositories {
    mavenCentral()
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
    maven("https://jitpack.io")
}

dependencies {
    compileOnly(platform(libs.fawe.bom))
    compileOnly(libs.spigot.api)
    compileOnly(libs.slimefun4) {
        exclude(group = "io.github.baked-libs", module = "dough-api")
    }
    compileOnly(libs.fawe.bukkit)
    compileOnly(libs.fawe.core)
    implementation(libs.infinity.lib)
}

tasks.compileJava {
    options.encoding = "UTF-8"
    options.release = 17
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand("version" to project.version.toString())
    }
}

tasks.shadowJar {
    archiveBaseName.set("SFDrugs")
    minimize()
    relocate("io.github.mooy1.infinitylib", "me.cworldstar.sfdrugs.infinitylib")
    exclude("META-INF/*")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
