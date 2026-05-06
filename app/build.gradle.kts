plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.chefconnect"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.chefconnect"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    //noinspection UseTomlInstead,GradleDependency
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.activity:activity-compose:1.8.0")

    // Compose BOM
    implementation(platform("androidx.compose:compose-bom:2023.08.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    // Navigation Compose
    implementation("androidx.navigation:navigation-compose:2.7.5")

    // Retrofit + Gson
    //noinspection NewerVersionAvailable
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    //noinspection NewerVersionAvailable
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    //noinspection NewerVersionAvailable
    implementation("com.google.code.gson:gson:2.10.1")

    // Coil para imágenes
    //noinspection NewerVersionAvailable
    implementation("io.coil-kt:coil-compose:2.4.0")

    // DataStore (para favoritos)
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Corrutinas
    //noinspection NewerVersionAvailable
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Notificaciones
    implementation("androidx.core:core:1.12.0")
    debugImplementation("androidx.compose.ui:ui-tooling")
}