plugins {
    application
    id("org.beryx.runtime") version "2.0.1"
}


dependencies {
    implementation(project(":core"))
    implementation(project(":pdf"))
    implementation(project(":ui"))

    implementation(libs.guice)
    implementation(libs.flatlaf)

    runtimeOnly(libs.tinylog.impl)
}

application {
    mainClass.set("com.bertgarretsen.sole.app.Main")
}


runtime {
    options.set(listOf("--strip-debug", "--compress", "2", "--no-header-files", "--no-man-pages"))

    launcher {
        noConsole = true
    }

    jpackage {
        imageName = project.name
        appVersion = project.version.toString()

        skipInstaller = true;
    }
}
