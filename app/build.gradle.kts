plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.gms)
    alias(libs.plugins.map.secret)

}



android {
    namespace = "com.example.handimanautocare"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.handimanautocare"
        minSdk = 30
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.activity.compose)

    implementation ("com.google.android.material:material:1.12.0")

    // Coil for Jetpack Compose
    implementation ("io.coil-kt:coil-compose:2.6.0")



// Optional extras
    //implementation("com.google.firebase:firebase.analytics")
    //implementation("com.google.firebase:firebase.database")
    //implementation("com.google.firebase:firebase-firestore-ktx")



    // Compose — prefer the BOM to align versions
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.play.services.location)
    debugImplementation(libs.androidx.ui.tooling)

    implementation(libs.androidx.foundation.layout.android)
    implementation(libs.androidx.foundation.android)
    //implementation("androidx.core:core-splashscreen:1.0.1")

    // Navigation
    implementation(libs.androidx.navigation.compose)

    // Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.auth.ktx)
    implementation(libs.firebase.database)
    implementation("com.google.firebase:firebase-firestore-ktx")

    // Firestore Database
    implementation ("com.google.firebase:firebase-storage-ktx")
    implementation ("com.google.dagger:hilt-android:2.51.1")



    // Google Sign-In / Credentials
    implementation(libs.play.services.auth)
    implementation("androidx.credentials:credentials:1.2.2")
    implementation("androidx.credentials:credentials-play-services-auth:1.2.2")
    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.0")

    // Charts
    implementation("com.github.tehras:charts:0.2.4-alpha")

    // Lottie
    implementation(libs.lottie.compose)

    // CSV
    implementation("com.github.doyaaaaaken:kotlin-csv-jvm:1.7.0")

    // Icons
    implementation("androidx.compose.material:material-icons-extended")

    // Google Maps Compose
    implementation ("com.google.maps.android:maps-compose:4.3.3")

    // Google Play Services Maps (required by Maps Compose)
    implementation ("com.google.android.gms:play-services-maps:18.2.0")

    // Google Maps SDK -- these are here for the data model.  Remove these dependencies and replace
    // with the compose versions.
    //implementation("com.google.android.gms:play-services-maps:18.2.0")
    // KTX for the Maps SDK for Android library
    //implementation("com.google.maps.android:maps-ktx:5.0.0")
    // KTX for the Maps SDK for Android Utility Library
    //implementation("com.google.maps.android:maps-utils-ktx:5.0.0")

    // Google Maps Compose library
    val mapsComposeVersion = "4.4.1"
    implementation("com.google.maps.android:maps-compose:$mapsComposeVersion")
    // Google Maps Compose utility library
    implementation("com.google.maps.android:maps-compose-utils:$mapsComposeVersion")
    // Google Maps Compose widgets library
    implementation("com.google.maps.android:maps-compose-widgets:$mapsComposeVersion")

    // Tests
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.test.manifest)
    testImplementation("junit:junit:4.13.2")
}