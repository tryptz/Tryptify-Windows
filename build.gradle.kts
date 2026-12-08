// The root build file as it was in tryptz/Tryptify's branch `windows`, Android
// plugins included, though no module here applies them. Kept on purpose: on
// the build's classpath, AGP 9.0.0 raises the Kotlin Gradle plugin (and so the
// compiler, the Compose compiler and serialization) from the catalog's 2.1.0
// to 2.2.10, and that is the build GitHub's Windows machine proved. Taking
// them out builds with Kotlin 2.1.0 instead (docs/windows-port.md, "What was
// copied from tryptz/Tryptify").
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.jetbrains.compose) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.android.test) apply false
    alias(libs.plugins.baselineprofile) apply false
}
