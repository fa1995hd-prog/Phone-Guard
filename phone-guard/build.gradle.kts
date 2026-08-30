// ملف Gradle الجذري (Root) — لا يحتوي على منطق بناء فعلي،
// فقط تطبيق الإضافات (plugins) بصيغة "apply false" على مستوى المشروع.
//
// ملاحظة مهمة: لا يوجد هنا تطبيق لأي Kotlin Gradle Plugin (kotlin-android)
// لأن AGP 9.3 يستخدم "Built-in Kotlin" افتراضيًا (راجع libs.versions.toml).

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.hilt.android) apply false
    alias(libs.plugins.ksp) apply false
}
