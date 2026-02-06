package com.grow.common.utilities.debug;

import android.content.Context;
import androidx.annotation.Keep;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import com.grow.common.utilities.debug.model.AdPlacement;
import com.grow.common.utilities.debug.model.DebugReport;
import com.grow.common.utilities.debug.storage.JsonReportConverter;
import com.ironsource.d9;
import com.ironsource.uq;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdDebugReporter {
    @NotNull
    public static final AdDebugReporter INSTANCE = new AdDebugReporter();
    @Nullable
    private static Context applicationContext;
    @Nullable
    private static DebugReportGenerator debugReportGenerator;
    private static boolean isInitialized;
    private static long sessionCountq;

    private AdDebugReporter() {
    }

    public static /* synthetic */ void generateJsonReport$default(AdDebugReporter adDebugReporter, long j, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = null;
        }
        adDebugReporter.generateJsonReport(j, z, function2);
    }

    public static /* synthetic */ void logAdEvent$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, int i, Object obj) {
        int i2 = i;
        adDebugReporter.logAdEvent(str, str2, str3, str4, (i2 & 16) != 0 ? 0 : j, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7);
    }

    public static /* synthetic */ void logAppOpenAd$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
        adDebugReporter.logAppOpenAd(str, str2, str3, str4, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ void logInterstitialAd$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
        adDebugReporter.logInterstitialAd(str, str2, str3, str4, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ void logNativeAd$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, int i, long j, String str5, String str6, int i2, Object obj) {
        int i3 = i2;
        adDebugReporter.logNativeAd(str, str2, str3, str4, (i3 & 16) != 0 ? -1 : i, (i3 & 32) != 0 ? 0 : j, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6);
    }

    public static /* synthetic */ void logRewardedAd$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
        adDebugReporter.logRewardedAd(str, str2, str3, str4, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ AdPlacement registerPlacement$default(AdDebugReporter adDebugReporter, String str, String str2, String str3, String str4, String str5, int i, String str6, Map map, int i2, int i3, Object obj) {
        int i4 = i3;
        return adDebugReporter.registerPlacement(str, str2, str3, str4, str5, (i4 & 32) != 0 ? -1 : i, (i4 & 64) != 0 ? "" : str6, (i4 & 128) != 0 ? HISPj7KHQ7.BsUTWEAMAI() : map, (i4 & 256) != 0 ? 5 : i2);
    }

    public final void generateJsonReport(long j, boolean z, @Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        if (isInitialized) {
            DebugReportGenerator debugReportGenerator2 = debugReportGenerator;
            C8255OooO0o0.OooOO0(debugReportGenerator2);
            Context context = applicationContext;
            C8255OooO0o0.OooOO0(context);
            DebugReport generateReport = debugReportGenerator2.generateReport(j, context, z);
            JsonReportConverter jsonReportConverter = JsonReportConverter.INSTANCE;
            Context context2 = applicationContext;
            C8255OooO0o0.OooOO0(context2);
            File saveJsonReport = jsonReportConverter.saveJsonReport(context2, generateReport);
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, saveJsonReport.getAbsolutePath());
            }
        }
    }

    public final void initialize(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (!isInitialized) {
            sessionCountq = j;
            debugReportGenerator = DebugReportGenerator.INSTANCE;
            applicationContext = context.getApplicationContext();
            AdDataCollector.Companion.getClass();
            AdDataCollector HISPj7KHQ7 = C6333HISPj7KHQ7.HISPj7KHQ7();
            long j2 = sessionCountq;
            Context context2 = applicationContext;
            C8255OooO0o0.OooOO0(context2);
            HISPj7KHQ7.initialize(j2, context2);
            isInitialized = true;
        }
    }

    public final void logAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @NotNull String str5, @Nullable String str6, @Nullable String str7) {
        C8255OooO0o0.OooOOO0(str, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str4, "status");
        C8255OooO0o0.OooOOO0(str5, "activityName");
        if (isInitialized) {
            AdDataCollector.Companion.getClass();
            AdDataCollector.logAdEvent$default(C6333HISPj7KHQ7.HISPj7KHQ7(), str, str2, str3, str4, j, str5, 0, str6, str7, (String) null, (String) null, false, 0, (String) null, (String) null, 32320, (Object) null);
        }
    }

    public final void logAppOpenAd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        String str8 = str2;
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        String str9 = str3;
        C8255OooO0o0.OooOOO0(str3, "status");
        String str10 = str4;
        C8255OooO0o0.OooOOO0(str4, "activityName");
        if (isInitialized) {
            AdDataCollector.Companion.getClass();
            C6333HISPj7KHQ7.HISPj7KHQ7().logAppOpenAdEvent(str, str2, str3, str4, j, str5, str6);
        }
    }

    public final void logInterstitialAd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        String str8 = str2;
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        if (isInitialized) {
            AdDataCollector.Companion.getClass();
            AdDataCollector.logInterstitialAdEvent$default(C6333HISPj7KHQ7.HISPj7KHQ7(), str, str2, str3, str4, j, str5, str6, (String) null, 128, (Object) null);
        }
    }

    public final void logNativeAd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, long j, @Nullable String str5, @Nullable String str6) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        if (isInitialized) {
            AdDataCollector.Companion.getClass();
            AdDataCollector.logNativeAdEvent$default(C6333HISPj7KHQ7.HISPj7KHQ7(), str, str2, str3, str4, i, j, str5, str6, (String) null, 256, (Object) null);
        }
    }

    public final void logRewardedAd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        String str8 = str2;
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        String str9 = str3;
        C8255OooO0o0.OooOOO0(str3, "status");
        String str10 = str4;
        C8255OooO0o0.OooOOO0(str4, "activityName");
        if (isInitialized) {
            AdDataCollector.Companion.getClass();
            C6333HISPj7KHQ7.HISPj7KHQ7().logRewardedAdEvent(str, str2, str3, str4, j, str5, str6);
        }
    }

    @Nullable
    public final AdPlacement registerPlacement(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull Map<String, String> map, int i2) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, d9.j);
        String str8 = str2;
        C8255OooO0o0.OooOOO0(str2, uq.d);
        String str9 = str3;
        C8255OooO0o0.OooOOO0(str3, "activityName");
        String str10 = str4;
        C8255OooO0o0.OooOOO0(str4, "placementType");
        C8255OooO0o0.OooOOO0(str5, "adType");
        C8255OooO0o0.OooOOO0(str6, "screenLocation");
        C8255OooO0o0.OooOOO0(map, "context");
        if (!isInitialized) {
            return null;
        }
        DebugReportGenerator debugReportGenerator2 = debugReportGenerator;
        C8255OooO0o0.OooOO0(debugReportGenerator2);
        return debugReportGenerator2.registerPlacement(str, str2, str3, str4, str5, i, str6, map, i2);
    }
}
