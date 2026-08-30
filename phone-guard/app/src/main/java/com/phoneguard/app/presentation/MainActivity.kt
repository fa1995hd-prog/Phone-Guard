package com.phoneguard.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.phoneguard.app.presentation.common.PhoneGuardTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * نقطة الدخول الوحيدة للواجهة الرسومية.
 *
 * PHASE 3 (هيكل أساسي فقط): تعرض شاشة نصية بسيطة فقط للتأكد من أن بنية
 * Compose + Hilt + Navigation تُصنَّف (compile) بشكل صحيح.
 *
 * المنطق الفعلي القادم لاحقًا حسب المراحل:
 *   - PHASE 5: Onboarding flow (اختيار نوع القفل، الصلاحيات).
 *   - PHASE 12: شاشة "أدخل القفل" عند كل فتح للتطبيق.
 *   - PHASE 11: Dashboard الفعلي.
 *   - يجب أن يُستبدل محتوى هذه الـ Activity بـ NavHost حقيقي عند تلك المرحلة،
 *     وليس أن يبقى نصًا ثابتًا.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhoneGuardTheme {
                SkeletonPlaceholderScreen()
            }
        }
    }
}

@Composable
private fun SkeletonPlaceholderScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Phone Guard — PHASE 3 Skeleton\n(لا منطق فعلي بعد)",
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}
