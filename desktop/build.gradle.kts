import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.materialIconsExtended)
}

compose.desktop {
    application {
        mainClass = "com.example.desktop.MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Exe)
            packageName = "HesabiStore"
            packageVersion = "1.0.1"
            description = "Hesabi Store - Windows desktop application"
            vendor = "Hesabi Store"
            windows {
                console = true
                perUserInstall = true
                dirChooser = true
            }
        }
    }
}

kotlin {
    jvmToolchain(21)
}
