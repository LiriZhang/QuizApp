@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    id("com.google.devtools.ksp") version "2.3.6"
    //id("org.jetbrains.kotlin.native.cocoapods")
}

kotlin {
/*cocoapods {
        summary = "QuizApp shared module"
        homepage = "https://github.com/exam/quizapp"
        ios.deploymentTarget = "15.0"
        framework {
            baseName = "shared"
            isStatic = true
        }
        // Thêm dòng này để GitHub tự động tải SDK AdMob cho iOS khi build
        pod("Google-Mobile-Ads-SDK") {
            version = "~> 11.0"
        }
    }*/
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_21)
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }
    wasmJs {
        browser {
            commonWebpackConfig {
                outputFileName = "quizapp.js"
            }
        }
        binaries.executable()
    }
    js(IR) {
        browser {
            commonWebpackConfig {
                outputFileName = "quizapp.js"
            }
        }
        binaries.executable()
    }
    sourceSets {
        val iosArm64Main by getting {
            kotlin.srcDir("build/generated/ksp/iosArm64/iosArm64Main/kotlin")
        }
        val iosSimulatorArm64Main by getting {
            kotlin.srcDir("build/generated/ksp/iosSimulatorArm64/iosSimulatorArm64Main/kotlin")
        }

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)

            // JetBrains Lifecycle & ViewModel for KMP
            implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
            // Thay vì dùng bản androidx thuần Android, hãy dùng bản multiplatform của JetBrains:
            implementation("org.jetbrains.androidx.navigation:navigation-compose:2.8.0-alpha10") // hoặc phiên bản mới nhất

            // Coil 3
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)

            // Ktor Client & Kotlinx Serialization
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.androidx.room.common)
        }
        androidMain.dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.navigation.compose)
            implementation(libs.androidx.compose.material.icons)
            implementation(libs.media3.exoplayer)
            implementation(libs.media3.ui)
            implementation(libs.google.admob)
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.room.ktx)
            implementation(libs.androidx.room.common)
            implementation("androidx.sqlite:sqlite-bundled:2.7.1")
            implementation(libs.ktor.client.okhttp)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.room.common)
            implementation("androidx.sqlite:sqlite-bundled:2.7.1")
        }
        val wasmJsMain by getting {
            dependencies {
                implementation(libs.ktor.client.js)
            }
        }
        val jsMain by getting {
            kotlin.srcDir("src/wasmJsMain/kotlin")
            resources.srcDir("src/wasmJsMain/resources")
            dependencies {
                implementation(libs.ktor.client.js)
            }
        }
    }
}

dependencies {
    "kspAndroid"(libs.room.compiler)
    "kspIosArm64"(libs.room.compiler)
    "kspIosSimulatorArm64"(libs.room.compiler)
}

android {
    namespace = "com.exam.quizapp"
    compileSdk = 37

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.exam.quizapp.shared.resources"
}
