

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.daggerHilt)
    alias(libs.plugins.safeArgs)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.secret.gradle)

}



android {
    namespace = "rr.app.weatherapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "rr.app.weatherapp"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"


        val weatherApiKey: String = if (project.hasProperty("WEATHER_API_KEY")) project.property("WEATHER_API_KEY") as String else ""
        buildConfigField("String", "WEATHER_API_KEY", "\"$weatherApiKey\"")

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
    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures{
        buildConfig = true
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)

    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.retrofit.converter.scalar)
    implementation(libs.okhttp.client)

    implementation(libs.navigation.ui)
    implementation(libs.navigation.fragment)

    implementation(libs.dagger.hilt)

    kapt(libs.kapt.hilt.compiler)
    kapt(libs.kapt.dagger.android)

    kapt(libs.room.kapt)
    implementation(libs.room.ktx)
    implementation(libs.room.runtime)

    implementation(libs.glide)
    kapt(libs.glide.kapt)
    
    implementation(libs.google.map.play.service.location)
    implementation(libs.google.map.services.map)





}