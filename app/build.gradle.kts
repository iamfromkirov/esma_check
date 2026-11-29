plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Путь к файлу ключа и пароли приходят из переменных окружения
// (в GitHub Actions - из секретов репозитория, см. .github/workflows/build.yml).
// Если KEYSTORE_PATH не задан, release-сборка получится неподписанной.
val keystorePath: String? = System.getenv("KEYSTORE_PATH")

android {
    namespace = "com.example.connectioncheck"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.connectioncheck"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        if (keystorePath != null) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (keystorePath != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

// Внешних зависимостей нет: приложение использует только Android SDK.
