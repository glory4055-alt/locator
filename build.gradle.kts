plugins {
    id("com.android.application") version "8.5.2"
    id("org.jetbrains.kotlin.android") version "1.9.24"
}

android {
    namespace = "ir.phonelocator.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "ir.phonelocator.app"
        minSdk = 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }

    sourceSets {
        getByName("main") {
            manifest.srcFile("AndroidManifest.xml")
            java.srcDir(layout.buildDirectory.dir("flatsrc").get().asFile)
        }
    }
}

// All .kt files sit next to this file (flat upload); copy them into a normal source dir before building.
val copyFlatSrc by tasks.registering(Copy::class) {
    from(layout.projectDirectory) { include("*.kt") }
    into(layout.buildDirectory.dir("flatsrc"))
}
tasks.configureEach {
    if (name != "copyFlatSrc" && name != "clean") dependsOn(copyFlatSrc)
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("org.osmdroid:osmdroid-android:6.1.18")
}
