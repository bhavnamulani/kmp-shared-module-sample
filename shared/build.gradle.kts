plugins {
 id("org.jetbrains.kotlin.multiplatform")
 id("com.android.library")
 id("org.jetbrains.compose")
 id("org.jetbrains.kotlin.plugin.compose")
}
kotlin {
 androidTarget { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
 listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach {
   it.binaries.framework { baseName = "Shared"; isStatic = true }
 }
 sourceSets {
  commonMain.dependencies {
   implementation(compose.runtime)
   implementation(compose.foundation)
   implementation(compose.material3)
   implementation(compose.ui)
  }
  commonTest.dependencies { implementation(kotlin("test")) }
 }
}
android {
 namespace = "dev.bhavna.sharedcart.shared"
 compileSdk = 35
 defaultConfig { minSdk = 26 }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
