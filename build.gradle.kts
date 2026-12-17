plugins {
    kotlin("jvm") version "2.2.20"
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

val generated = layout.buildDirectory.dir("generated/site")
val umamiId = providers.environmentVariable("UMAMI_WEBSITE_ID").orElse("")
val umamiScript = providers.environmentVariable("UMAMI_SCRIPT_URL").orElse("")

val generateHtml by tasks.registering(JavaExec::class) {
    group = "build"
    description = "Render the CV as HTML."
    mainClass.set("SiteKt")
    classpath = sourceSets.main.get().runtimeClasspath
    javaLauncher.set(javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(21))
    })
    inputs.property("umamiWebsiteId", umamiId)
    inputs.property("umamiScriptUrl", umamiScript)
    outputs.dir(generated)
    doFirst {
        args(generated.get().asFile.absolutePath, umamiId.get(), umamiScript.get())
    }
}

tasks.register<Sync>("generateSite") {
    group = "build"
    description = "Generate the GitHub Pages site in build/site."
    from(generateHtml)
    from("site")
    into(layout.buildDirectory.dir("site"))
}
