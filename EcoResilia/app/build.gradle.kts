import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
    id("com.google.gms.google-services")
}

googleServices {
    missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN
}

// Solo URL publica HTTPS; las claves de IA viven en el servidor.
val amparaAssistantUrl =
    (project.findProperty("amparaAssistantProxyUrl") as? String)
        ?.trim()
        ?.trimEnd('/')
        ?: ""

require(
    amparaAssistantUrl.isEmpty() ||
    amparaAssistantUrl.matches(
        Regex("""^https://[A-Za-z0-9.-]+(?::[0-9]{2,5})?(?:/[A-Za-z0-9/_-]*)?$""")
    )
) {
    "La URL del asistente debe usar HTTPS y no incluir credenciales."
}

android {
    namespace = "com.ecoresilia.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ecoresilia.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 28
        versionName = "0.9.1-ampara-integracion"
        buildConfigField(
            "String",
            "ASSISTANT_PROXY_URL",
            "\"$amparaAssistantUrl\""
        )
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)

    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.ui:ui-tooling-preview")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("org.osmdroid:osmdroid-android:6.1.20")
    implementation("com.google.android.gms:play-services-location:21.3.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation(platform("com.google.firebase:firebase-bom:33.5.1"))
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-auth")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.9.0")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    testImplementation("junit:junit:4.13.2")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
