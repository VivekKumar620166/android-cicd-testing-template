# Strip verbose debug logs in R8 release builds
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

# Preserve kotlinx.serialization metadata and generated serializers
-keepattributes *Annotation*,InnerClasses
-dontnote kotlinx.serialization.SerializationKt
-keep,includedescriptorclasses class com.vivek.**$$serializer { *; }
-keepclassmembers class com.vivek.** {
    *** Companion;
}

# Retain Retrofit service interfaces and OkHttp TLS classes
-keepattributes Signature,Exceptions
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}
