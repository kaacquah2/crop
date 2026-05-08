# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in C:\Users\OSCARPACK\AppData\Local\Android\Sdk/tools/proguard/proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.kts.

# Keep Room database
-keep class * extends androidx.room.RoomDatabase
-keep class com.cropguard.ai.data.local.** { *; }

# Keep Hilt
-keep class dagger.hilt.android.** { *; }
-keep @dagger.hilt.android.lifecycle.HiltViewModel class *

# Keep TFLite
-keep class org.tensorflow.lite.** { *; }
-keep class org.tensorflow.lite.gpu.** { *; }
-dontwarn org.tensorflow.lite.**

# Keep Coil
-keep class coil.** { *; }
