plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.fitzone.app"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.fitzone.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // ViewBinding : génère une classe binding pour chaque layout XML
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
}
