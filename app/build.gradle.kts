plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "io.github.cutcutcut.motionedit"
    compileSdk = 34
    defaultConfig {
        applicationId = "io.github.cutcutcut.motionedit"
        minSdk = 29
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0-alpha"
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildTypes { release { isMinifyEnabled = true; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt")) } }
}
