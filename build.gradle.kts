plugins {
    application
    id("java")
}

group = "com.lapisdev.vanillacraft.discord"
version = "0.1.0"

repositories {
    mavenCentral()
}

application.mainClass = "com.lapisdev.vanillacraft.discord.VanillacraftDiscord"

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("net.dv8tion:JDA:6.4.1")
}

tasks.test {
    useJUnitPlatform()
}