-keep class com.lunova.app.models.** { *; }

# Retrofit, Gson and general network dependencies obfuscation ignores
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }
-keep class com.google.gson.** { *; }
