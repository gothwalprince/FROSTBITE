# FROSTBITE Release R8 / ProGuard Rules

# Preserve ViewModel no-arg constructors instantiated via ViewModelProvider reflection
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    public <init>();
}

# Preserve BuildConfig fields if accessed dynamically
-keepclassmembers class com.thevengeance.frostbite.BuildConfig {
    public static final <fields>;
}

# Strip verbose debug logging calls in release builds
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
}
