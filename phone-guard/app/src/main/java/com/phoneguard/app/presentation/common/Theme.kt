package com.phoneguard.app.presentation.common

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * ثيم مؤقت جدًا لضمان بناء المشروع الهيكلي (Skeleton) وعرض شاشة قابلة للتشغيل.
 *
 * هذا ليس Design System — Design System الكامل (Colors/Typography/Spacing/
 * Shapes/Buttons/Cards/Dialogs المركزية) سيُبنى بشكل مقصود في PHASE 17،
 * وفق القسم 34 من المواصفات. لا تُستخدم هذه الألوان كمرجع نهائي.
 */
private val TemporaryDarkColorScheme = darkColorScheme(
    primary = Color(0xFF4FA8E0),
    background = Color(0xFF0E1621),
    surface = Color(0xFF152233),
)

@Composable
fun PhoneGuardTheme(
    content: @Composable () -> Unit
) {
    // isSystemInDarkTheme() غير مستخدَم فعليًا بعد (Skeleton فقط)؛ سيُفعَّل
    // دعم Light/Dark الكامل عند بناء Design System في PHASE 17.
    isSystemInDarkTheme()

    MaterialTheme(
        colorScheme = TemporaryDarkColorScheme,
        content = content
    )
}
