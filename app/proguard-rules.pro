-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
-keepattributes Signature
-keepattributes InnerClasses,EnclosingMethod
-keepattributes Exceptions
-keepattributes *Annotation*

# Gson
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
-keep,allowobfuscation class * extends com.google.gson.reflect.TypeToken

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }

# Marmot domain models (Gson reflection)
-keep class com.livetelly.tv.feature.marmot.domain.** { *; }
-keepclassmembers class com.livetelly.tv.feature.marmot.domain.** {
    <init>(...);
}

-dontwarn javax.annotation.**
-dontwarn kotlin.Unit
-keep class com.livetelly.tv.feature.marmot.iptv.IptvCacheStore$CachePayload { *; }
-keep class com.livetelly.tv.feature.marmot.epg.** { *; }
-keep class com.livetelly.tv.SignatureMark { *; }
-keep class com.livetelly.tv.feature.marmot.update.** { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.IptvSourceRepository$SavedM3uSource { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.LanM3uServer$RemoteChannelItem { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.LanM3uServer$RemoteSourcesState { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.AppConfigBackup$BackupPayload { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.LanM3uServer$RemoteGroupItem { *; }
-keep class com.livetelly.tv.feature.marmot.cinema.** { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.LanM3uServer$RemoteCinemaItem { *; }
-keep class com.livetelly.tv.feature.marmot.iptv.LanM3uServer$* { *; }
