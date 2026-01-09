import org.jetbrains.compose.ExperimentalComposeLibrary
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree
import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.androidLibrary)
    id("maven-publish")
}


fun loadLocalProperties(project: Project): Properties {
    val properties = Properties()
    val localPropertiesFile = project.rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        FileInputStream(localPropertiesFile).use { properties.load(it) }
    }
    return properties
}
val localProperties = loadLocalProperties(project)
repositories {
//    maven {
//        url = uri("https://maven.pkg.github.com/m2pfintech/android-form-validator")
//        credentials {
//            username = localProperties.getProperty("gpr.user") ?: System.getenv("GITHUB_USERNAME")
//            password = localProperties.getProperty("gpr.token") ?: System.getenv("GITHUB_TOKEN")
//        }
//    }
    google()
    mavenCentral()
}

kotlin {
    androidTarget {
//        compilations["main"].compilerOptions {
//            jvmTarget.set(JavaVersion.VERSION_1_8.toString())
//            freeCompilerArgs.add("-Xjdk-release=${JavaVersion.VERSION_1_8}")
//        }
        //https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-test.html
//        @OptIn(ExperimentalKotlinGradlePluginApi::class)
//        instrumentedTestVariant {
//            sourceSetTree.set(KotlinSourceSetTree.test)
//            dependencies {
//                debugImplementation(libs.androidx.testManifest)
//                implementation(libs.androidx.junit4)
//            }
//        }
    }

    jvm()

    js {
        browser()
        binaries.executable()
    }


        iosX64()
        iosArm64()
        iosSimulatorArm64()


    sourceSets {
        all {
            languageSettings {
                optIn("org.jetbrains.compose.resources.ExperimentalResourceApi")
                optIn("androidx.compose.material3.ExperimentalMaterial3Api")
            }
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation("org.jetbrains.compose.ui:ui:1.6.2")
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.kotlinx.datetime)
//            implementation(libs.form.validator)
            implementation(libs.bundles.coil.common)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            @OptIn(ExperimentalComposeLibrary::class)
            implementation(compose.uiTest)
        }

        androidMain.dependencies {
            implementation(compose.uiTooling)
            implementation(libs.androidx.activity.compose)
        }

        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
        }

        iosMain.dependencies {
        }

    }
}

android {
    namespace = "co.finflux.microfinance.empower"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }

    sourceSets["main"].apply {
        manifest.srcFile("src/androidMain/AndroidManifest.xml")
        res.srcDirs("src/androidMain/res")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11"
    }
}

compose.experimental {
    web.application {}
}

publishing {
    publications {
        create<MavenPublication>("gpr") {
            from(components["kotlin"])
            artifactId = "design-system"
        }
    }
    repositories {
//        maven {
//            name = "GitHubPackages"
//            url = uri("https://maven.pkg.github.com/m2pfintech/Empower-Design-System")
//            credentials {
//                username = localProperties.getProperty("gpr.user") ?: System.getenv("GITHUB_USERNAME")
//                password = localProperties.getProperty("gpr.token") ?: System.getenv("GITHUB_TOKEN")
//            }
//        }
    }
}

group = "co.finflux.empower"
version = "1.0.2"


task("testClasses")
