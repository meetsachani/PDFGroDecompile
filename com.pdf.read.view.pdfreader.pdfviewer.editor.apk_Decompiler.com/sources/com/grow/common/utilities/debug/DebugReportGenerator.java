package com.grow.common.utilities.debug;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.Keep;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import com.grow.common.utilities.debug.collector.DeviceInfoCollector;
import com.grow.common.utilities.debug.model.AdPlacement;
import com.grow.common.utilities.debug.model.DebugReport;
import com.grow.common.utilities.debug.model.DeviceInfo;
import com.grow.common.utilities.debug.model.PlacementAnalyticsData;
import com.grow.common.utilities.debug.model.PlacementOpportunity;
import com.grow.common.utilities.debug.model.SessionInfo;
import com.ironsource.d9;
import com.ironsource.uq;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class DebugReportGenerator {
    @NotNull
    public static final DebugReportGenerator INSTANCE = new DebugReportGenerator();

    private DebugReportGenerator() {
    }

    public static /* synthetic */ void recordPlacementOpportunity$default(DebugReportGenerator debugReportGenerator, String str, String str2, float f, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 8) != 0) {
            str3 = PlacementOpportunity.ENGAGEMENT_MEDIUM;
        }
        debugReportGenerator.recordPlacementOpportunity(str, str2, f, str3);
    }

    public static /* synthetic */ AdPlacement registerPlacement$default(DebugReportGenerator debugReportGenerator, String str, String str2, String str3, String str4, String str5, int i, String str6, Map map, int i2, int i3, Object obj) {
        int i4 = i3;
        return debugReportGenerator.registerPlacement(str, str2, str3, str4, str5, (i4 & 32) != 0 ? -1 : i, (i4 & 64) != 0 ? "" : str6, (i4 & 128) != 0 ? HISPj7KHQ7.BsUTWEAMAI() : map, (i4 & 256) != 0 ? 5 : i2);
    }

    @NotNull
    public final DebugReport generateReport(long j, @NotNull Context context, boolean z) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context2, "context");
        long currentTimeMillis = System.currentTimeMillis();
        DeviceInfo collectDeviceInfo = new DeviceInfoCollector(context2).collectDeviceInfo();
        AdDataCollector.Companion.getClass();
        AdDataCollector HISPj7KHQ7 = C6333HISPj7KHQ7.HISPj7KHQ7();
        String sessionId = C6333HISPj7KHQ7.HISPj7KHQ7().getSessionId();
        SessionTracker sessionTracker = SessionTracker.INSTANCE;
        long sessionStartTime = sessionTracker.getSessionStartTime();
        long duration = sessionTracker.getDuration();
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        SessionInfo sessionInfo = new SessionInfo(sessionId, sessionStartTime, duration, adAutoLogger.getTotalScreenTime(), j, 0, adAutoLogger.getTotalBackgroundTime(), getMemoryUsage(context2), z);
        return new DebugReport(currentTimeMillis, collectDeviceInfo, HISPj7KHQ7.getAllAdEvents(), sessionInfo, EmptyList.INSTANCE, new PlacementAnalyticsData(0, 0, 0, 0.0d, 0.0d, 0.0d, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, 4095, (C8263OyIbF7L6XB) null));
    }

    public final long getMemoryUsage(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        Object systemService = context.getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem - memoryInfo.availMem;
    }

    public final void recordPlacementOpportunity(@NotNull String str, @Nullable String str2, float f, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str3, "userEngagement");
        AdDataCollector.Companion.getClass();
        C6333HISPj7KHQ7.HISPj7KHQ7().recordPlacementOpportunity(str, str2, f, str3);
    }

    @Nullable
    public final AdPlacement registerPlacement(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull Map<String, String> map, int i2) {
        String str7 = str;
        C8255OooO0o0.OooOOO0(str7, d9.j);
        String str8 = str2;
        C8255OooO0o0.OooOOO0(str8, uq.d);
        String str9 = str3;
        C8255OooO0o0.OooOOO0(str9, "activityName");
        String str10 = str4;
        C8255OooO0o0.OooOOO0(str10, "placementType");
        String str11 = str5;
        C8255OooO0o0.OooOOO0(str11, "adType");
        String str12 = str6;
        C8255OooO0o0.OooOOO0(str12, "screenLocation");
        Map<String, String> map2 = map;
        C8255OooO0o0.OooOOO0(map2, "contextMap");
        return new AdPlacement(str7, str8, str9, str10, str11, i, str12, map2, i2, false, 0, 1536, (C8263OyIbF7L6XB) null);
    }
}
