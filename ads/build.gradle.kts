plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.ads.control"
    compileSdk = 37

    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)

    // Coroutines + lifecycle
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.core.splashscreen)

    // Google Mobile Ads + UMP consent
    implementation(libs.play.services.ads)
    implementation(libs.user.messaging.platform)

    // Google Play Billing
    implementation(libs.billing)

    // Tracking SDKs
    implementation(libs.firebase.analytics)
    implementation(libs.adjust)
    implementation(libs.appsflyer)
    implementation(libs.facebook)

    // UI helpers
    implementation(libs.lottie)
    implementation(libs.shimmer)
    implementation(libs.gson)
    implementation(libs.multidex)
    implementation(libs.arrow.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
