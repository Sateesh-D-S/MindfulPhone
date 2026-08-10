# Hilt specific ProGuard rules
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Keep class members needed for Hilt Dagger
-keep class * extends android.app.Application
-keep class * extends android.app.Activity
-keep class * extends android.app.Service
-keep class * extends android.content.BroadcastReceiver
-keep class * extends android.content.ContentProvider

# Room Database keep rules
-keep class * extends androidx.room.RoomDatabase
-keep class * extends androidx.room.RoomDatabase {
    <init>(...);
}
-keep class * implements androidx.room.RoomDatabase
-keep class * extends androidx.room.RoomDatabase_Impl

# WorkManager keep rules
-keep class androidx.work.Worker { <init>(...); }
-keep class androidx.work.ListenableWorker { <init>(...); }
-keep class * extends androidx.work.Worker
-keep class * extends androidx.work.ListenableWorker

# Log suppression in release builds (optional but recommended for production apps)
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
}
