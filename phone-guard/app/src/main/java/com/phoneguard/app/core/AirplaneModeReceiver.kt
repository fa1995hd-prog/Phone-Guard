package com.phoneguard.app.core

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings

/**
 * مراقبة Airplane Mode (القسم 25 من المواصفات) — فقط إذا فعّل المستخدم هذه
 * الميزة صراحة من الإعدادات (سيُتحقق من ذلك فعليًا في PHASE 14 قبل أي
 * استدعاء لـ SecurityEventManager).
 *
 * قيود صادقة لن تتغير:
 *   - لا يمكن منع تفعيل وضع الطيران بالقوة.
 *   - محاولة توثيق الحدث بصريًا (كاميرا/موقع) هي BEST-EFFORT فقط، بنفس قيود
 *     ProtectionMonitoringService (راجع تعليقات تلك الخدمة).
 *
 * PHASE 3: Stub هيكلي فقط.
 */
class AirplaneModeReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val isAirplaneModeOn = Settings.Global.getInt(
            context.contentResolver,
            Settings.Global.AIRPLANE_MODE_ON,
            0
        ) != 0

        if (isAirplaneModeOn) {
            // TODO(PHASE 14):
            //   1. تحقق أن المستخدم فعّل ميزة "مراقبة Airplane Mode" من الإعدادات
            //   2. SecurityEventManager.createEvent(AIRPLANE_MODE_ENABLED)
            //   3. محاولة استخدام ProtectionMonitoringService إن كانت حية (best-effort)
        }
        // لا شيء يُفعل عند تعطيل وضع الطيران (نراقب التفعيل فقط، وفق القسم 25)
    }
}
