package com.phoneguard.app.services

import android.app.Service
import android.content.Intent
import android.os.IBinder

/**
 * الخدمة الدائمة المركزية (راجع "مراجعة حرجة: التقاط الأدلة عندما يكون
 * التطبيق في الخلفية" في هذه المحادثة).
 *
 * القاعدة المعمارية الأساسية لهذه الخدمة (مثبّتة، لن تتغير في المراحل القادمة):
 *   1. تُبدأ فقط بينما التطبيق في المقدمة (مثلاً: المستخدم يضغط "تفعيل الحماية"
 *      من Dashboard). هذا يستوفي استثناء "نشاط مرئي" الرسمي لبدء Foreground
 *      Service من النظام.
 *   2. بمجرد أن تصبح تعمل، تُستخدم لتنفيذ عمليات الالتقاط (كاميرا/موقع) حتى لو
 *      وصل الحدث المُطلِق أثناء كون التطبيق بالخلفية (فشل قفل الجهاز الحقيقي،
 *      Airplane Mode) — لأن هذا لا يُعتبر "بدء" خدمة جديدة من الخلفية.
 *   3. BEST-EFFORT فقط: إذا قُتلت هذه الخدمة من النظام قبل وقوع الحدث، فإن
 *      التقاط الأدلة لتلك اللحظة تحديدًا غير ممكن، ويُسجَّل ذلك بصدق
 *      (EVIDENCE_CAPTURE_SKIPPED_BACKGROUND_RESTRICTION) بدل الادعاء بالنجاح.
 *
 * لا يوجد أي منطق التقاط فعلي بعد في PHASE 3 — هذا Stub هيكلي فقط، ليثبت أن
 * نوع foregroundServiceType="camera|location" المُعلن في Manifest صحيح
 * ويُصنَّف (compile) دون أخطاء. المنطق الفعلي يُبنى في:
 *   - PHASE 7: SecurityEventManager Pipeline والتواصل مع هذه الخدمة.
 *   - PHASE 8: منطق الكاميرا الفعلي (CameraX) داخل هذه الخدمة.
 *   - PHASE 9: منطق الموقع الفعلي (FusedLocationProviderClient).
 */
class ProtectionMonitoringService : Service() {

    override fun onBind(intent: Intent?): IBinder? {
        // ستُستخدم Binder حقيقية لاحقًا (PHASE 7) لتلقي أوامر الالتقاط
        // من SecurityEventManager دون الحاجة لبدء خدمة جديدة.
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // TODO(PHASE 7): استدعاء startForeground() بنوع الخدمة المناسب
        // (camera و/أو location حسب الحاجة الفعلية لحظة الاستدعاء)، مع إشعار
        // دائم واضح "Phone Guard — الحماية نشطة" (لا إشعار صامت مخفي).
        return START_NOT_STICKY
    }
}
