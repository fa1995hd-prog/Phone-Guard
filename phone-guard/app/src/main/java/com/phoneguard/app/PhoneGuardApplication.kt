package com.phoneguard.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * نقطة الدخول الرئيسية لتطبيق Phone Guard.
 *
 * PHASE 3 (هيكل أساسي فقط): لا يوجد هنا أي منطق تهيئة فعلي بعد.
 * التهيئات القادمة في المراحل اللاحقة:
 *   - PHASE 7: تهيئة SecurityEventManager / WorkManager Configuration مخصص.
 *   - PHASE 12: تهيئة قنوات الإشعارات (Notification Channels).
 *   - PHASE 38: تهيئة Logger (بدون تسجيل أي بيانات حساسة إطلاقًا).
 */
@HiltAndroidApp
class PhoneGuardApplication : Application()
