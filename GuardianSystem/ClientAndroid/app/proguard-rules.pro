# ==================== حفاظت از کدهای اصلی ====================
-keep public class com.guardian.system.presentation.MainActivity
-keep public class com.guardian.system.GuardianApp
-keep public class com.guardian.system.data.service.CoreService
-keep public class com.guardian.system.data.service.AccessibilityService
-keep public class com.guardian.system.data.receiver.DeviceAdminReceiver
-keep public class com.guardian.system.data.receiver.BootReceiver

# ==================== حفاظت از کدهای نیتیو (JNI) ====================
-keepclasseswithmembernames class * {
    native <methods>;
}

# ==================== مبهم‌سازی شدید ====================
-optimizationpasses 5
-allowaccessmodification
-dontpreverify
-dontusemixedcaseclassnames
-verbose

# ==================== حذف لاگ‌ها ====================
-assumenosideeffects class android.util.Log {
    public static *** v(...);
    public static *** d(...);
    public static *** i(...);
    public static *** w(...);
    public static *** e(...);
}

# ==================== جلوگیری از بازتاب (Reflection) روی کلاس‌های خاص ====================
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses

# ==================== حفاظت از کتابخانه‌های خارجی ====================
# اگر از کتابخانه خاصی استفاده می‌کنید، قوانین مربوط به آن را اینجا اضافه کنید
-keep class org.java_websocket.** { *; }
-keep class okhttp3.** { *; }
-keep class okio.** { *; }

# ==================== پنهان کردن رشته‌ها (بسیار مهم) ====================
-adaptclassstrings