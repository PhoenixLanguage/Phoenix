plugins {
    id("java")
    kotlin("jvm")
    antlr
}

dependencies {
    antlr("org.antlr:antlr4:4.13.2")
    implementation("org.antlr:antlr4-runtime:4.13.2")
    implementation("org.ow2.asm:asm:9.7")
    implementation("org.ow2.asm:asm-commons:9.7")
    implementation("io.github.classgraph:classgraph:4.8.179")
}

tasks.generateGrammarSource {
    arguments = arguments + listOf("-visitor", "-package", "me.felek.bright.parser")
    outputDirectory = file("${layout.buildDirectory.get()}/generated-src/antlr/main/me/felek/bright/parser")
}

tasks.compileKotlin {
    dependsOn(tasks.generateGrammarSource)
}

kotlin {
    jvmToolchain(17)
}