plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.prabirkundu.androidtesting_mockito"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.prabirkundu.androidtesting_mockito"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)


    testImplementation(libs.mockito.core)
    testImplementation(libs.mockito.kotlin)

    // Other dependencies
    implementation("com.google.code.gson:gson:2.10.1")
}