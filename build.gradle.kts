// This file is for my whole project.
// 'apply false' means these plugins are available for my modules (like ':app') to use,
// but they're not being used on the root project itself.

plugins {
    // I'm using the alias from my libs.versions.toml file.
    // This makes my Android App plugin available.
    alias(libs.plugins.android.application) apply false

    // This makes my Kotlin plugin available.
    alias(libs.plugins.kotlin.android) apply false

    // This makes my Compose plugin available.
    alias(libs.plugins.kotlin.compose) apply false

    // This makes my KSP plugin available.
    alias(libs.plugins.ksp) apply false
}
