package com.phoneguard.app.deviceadmin

import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent

/**
 * Device Admin بالحد الأدنى المطلوب فقط (القسم 26-27 من المواصفات):
 *   1. استقبال onPasswordFailed() لتوثيق فشل قفل الجهاز الحقيقي كـ Security
 *      Event منفصل (لا نعرف ولا نسجّل كلمة المرور نفسها إطلاقًا — القسم 27).
 *   2. السماح لإزالة التطبيق أن تتطلب أولًا التعامل مع Device Admin.
 *
 * تنويه صادق (لن يتغير): هذا لا يمنع الحذف أو Factory Reset بشكل مطلق، ولا
 * يعني أن التطبيق يتحكم بشاشة القفل الحقيقية بأي شكل. راجع قسم
 * "Android Limitations" في README (سيُكتب في PHASE 41).
 *
 * PHASE 3: Stub هيكلي فقط، بدون أي منطق تسجيل أحداث فعلي بعد.
 * المنطق الفعلي (استدعاء SecurityEventManager) يُبنى في PHASE 6 و PHASE 7.
 */
class PhoneGuardDeviceAdminReceiver : DeviceAdminReceiver() {

    override fun onEnabled(context: Context, intent: Intent) {
        super.onEnabled(context, intent)
        // TODO(PHASE 6): تحديث حالة "Device Admin: مفعّل" في AppSettings/DataStore
    }

    override fun onDisabled(context: Context, intent: Intent) {
        super.onDisabled(context, intent)
        // TODO(PHASE 6): تحديث حالة "Device Admin: غير مفعّل"
    }

    override fun onPasswordFailed(context: Context, intent: Intent) {
        super.onPasswordFailed(context, intent)
        // TODO(PHASE 7): SecurityEventManager.createEvent(DEVICE_LOCK_FAILED)
        // ملاحظة أمانة: لا نقرأ ولا نخزّن أي جزء من كلمة/نمط قفل المستخدم هنا،
        // ولا يمكننا ذلك أساسًا — الـ callback لا يزوّدنا بها إطلاقًا.
    }
}
