# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in /usr/local/Cellar/android-sdk/24.4.1/tools/proguard/proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Keep Room entities
-keep class com.invoiceorganizer.data.local.entity.** { *; }

# Keep domain models
-keep class com.invoiceorganizer.domain.model.** { *; }

# Keep Hilt generated classes
-keep class dagger.hilt.** {*;}
-dontwarn dagger.hilt .**

# Keep Navigation arguments
-keepclassmembers class ** {
    @androidx.navigation.navargs NavType <fields>;
}

# Keep CameraX
-keep class androidx.camera.** { *; }
-dontwarn androidx.camera.**

# Keep Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepclassmembers class kotlinx.coroutines.internal.MainDispatcherFactory {
    public <methods>;
}

# BigDecimal serialization
-keepclassmembers class java.math.BigDecimal {
    private int scale;
    private int[] mag;
}
