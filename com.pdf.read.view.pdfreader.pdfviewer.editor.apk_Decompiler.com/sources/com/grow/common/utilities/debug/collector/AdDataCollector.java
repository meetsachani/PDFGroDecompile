package com.grow.common.utilities.debug.collector;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.grow.common.utilities.debug.model.PlacementOpportunity;
import com.grow.common.utilities.debug.placement.PlacementTracker;
import com.ironsource.d9;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.o0oOo00.C6341HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdDataCollector {
    @NotNull
    public static final C6333HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final C8218SJowARcXwM adControllerInstance$delegate = HISPj7KHQ7.Wja3o2vx62(new C2490Oooo0o0(29));
    @NotNull
    private final ConcurrentLinkedQueue<AdDebugInfo> adEvents = new ConcurrentLinkedQueue<>();
    @Nullable
    private PlacementTracker placementTracker;
    private long sessionCount1 = 1;
    @NotNull
    private final String sessionId = OooOOO0.cWbN6pumKk("toString(...)");

    private AdDataCollector() {
    }

    /* access modifiers changed from: private */
    public static final AdDataCollector adControllerInstance_delegate$lambda$2() {
        return new AdDataCollector();
    }

    public static /* synthetic */ void logAdEvent$default(AdDataCollector adDataCollector, String str, String str2, String str3, String str4, long j, String str5, int i, String str6, String str7, String str8, String str9, boolean z, int i2, String str10, String str11, int i3, Object obj) {
        int i4 = i3;
        adDataCollector.logAdEvent(str, str2, str3, str4, (i4 & 16) != 0 ? 0 : j, (i4 & 32) != 0 ? "" : str5, (i4 & 64) != 0 ? -1 : i, (i4 & 128) != 0 ? null : str6, (i4 & 256) != 0 ? null : str7, (i4 & 512) != 0 ? null : str8, (i4 & 1024) != 0 ? null : str9, (i4 & 2048) != 0 ? false : z, (i4 & 4096) != 0 ? 0 : i2, (i4 & 8192) != 0 ? null : str10, (i4 & 16384) != 0 ? null : str11);
    }

    public static /* synthetic */ void logAppOpenAdEvent$default(AdDataCollector adDataCollector, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
        adDataCollector.logAppOpenAdEvent(str, str2, str3, str4, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ void logInterstitialAdEvent$default(AdDataCollector adDataCollector, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, int i, Object obj) {
        int i2 = i;
        adDataCollector.logInterstitialAdEvent(str, str2, str3, str4, (i2 & 16) != 0 ? 0 : j, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7);
    }

    public static /* synthetic */ void logNativeAdEvent$default(AdDataCollector adDataCollector, String str, String str2, String str3, String str4, int i, long j, String str5, String str6, String str7, int i2, Object obj) {
        int i3 = i2;
        adDataCollector.logNativeAdEvent(str, str2, str3, str4, (i3 & 16) != 0 ? -1 : i, (i3 & 32) != 0 ? 0 : j, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7);
    }

    public static /* synthetic */ void logRewardedAdEvent$default(AdDataCollector adDataCollector, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
        adDataCollector.logRewardedAdEvent(str, str2, str3, str4, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ void recordPlacementOpportunity$default(AdDataCollector adDataCollector, String str, String str2, float f, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 8) != 0) {
            str3 = PlacementOpportunity.ENGAGEMENT_MEDIUM;
        }
        adDataCollector.recordPlacementOpportunity(str, str2, f, str3);
    }

    private final void trackPlacementEvent(String str, String str2, long j, String str3) {
        PlacementTracker placementTracker2 = this.placementTracker;
        if (placementTracker2 != null) {
            switch (str2.hashCode()) {
                case -2013651931:
                    if (str2.equals(AdDebugInfo.STATUS_LOADED)) {
                        placementTracker2.recordAdLoad(str, j);
                        return;
                    }
                    return;
                case -1769789433:
                    if (str2.equals(AdDebugInfo.STATUS_CLICKED)) {
                        placementTracker2.recordAdClick(str);
                        return;
                    }
                    return;
                case 79860977:
                    if (str2.equals(AdDebugInfo.STATUS_SHOWN)) {
                        placementTracker2.recordAdShow(str);
                        return;
                    }
                    return;
                case 2096857181:
                    if (str2.equals("Failed")) {
                        if (str3 == null) {
                            str3 = "Unknown error";
                        }
                        placementTracker2.recordAdFailure(str, str3);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    @NotNull
    public final List<AdDebugInfo> getAllAdEvents() {
        return OooOO0.o0000oo0(this.adEvents);
    }

    @NotNull
    public final String getSessionId() {
        long j = this.sessionCount1;
        String str = this.sessionId;
        return "session_" + j + "_" + str;
    }

    public final void initialize(long j, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C6341HISPj7KHQ7 hISPj7KHQ7 = PlacementTracker.Companion;
        hISPj7KHQ7.getClass();
        PlacementTracker access$getINSTANCE$cp = PlacementTracker.INSTANCE;
        if (access$getINSTANCE$cp == null) {
            synchronized (hISPj7KHQ7) {
                access$getINSTANCE$cp = PlacementTracker.INSTANCE;
                if (access$getINSTANCE$cp == null) {
                    Context applicationContext = context.getApplicationContext();
                    C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
                    access$getINSTANCE$cp = new PlacementTracker(applicationContext, (C8263OyIbF7L6XB) null);
                    PlacementTracker.INSTANCE = access$getINSTANCE$cp;
                }
            }
        }
        this.placementTracker = access$getINSTANCE$cp;
    }

    public final void logAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @NotNull String str5, int i, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, boolean z, int i2, @Nullable String str10, @Nullable String str11) {
        C8255OooO0o0.OooOOO0(str, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str4, "status");
        C8255OooO0o0.OooOOO0(str5, "activityName");
        AdDebugInfo adDebugInfo = r0;
        AdDebugInfo adDebugInfo2 = new AdDebugInfo(str, str2, str3, str4, j, System.currentTimeMillis(), str5, i, str6, str7, str8, UUID.randomUUID().toString(), str9, z, i2, getSessionId(), (String) null, InternetConnectivityTracker.INSTANCE.getConnectivityForAdEvent(), str11, 65536, (C8263OyIbF7L6XB) null);
        this.adEvents.offer(adDebugInfo);
        if (str10 != null) {
            trackPlacementEvent(str10, str4, j, str6);
        }
    }

    public final void logAppOpenAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        logAdEvent$default(this, AdDebugInfo.TYPE_APP_OPEN, str, str2, str3, j, str4, 0, str5, str6, (String) null, (String) null, false, 0, (String) null, (String) null, 32320, (Object) null);
    }

    public final void logInterstitialAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        logAdEvent$default(this, "Interstitial", str, str2, str3, j, str4, 0, str5, str6, (String) null, (String) null, false, 0, str7, (String) null, 24128, (Object) null);
    }

    public final void logNativeAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, long j, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        logAdEvent$default(this, AdDebugInfo.TYPE_NATIVE, str, str2, str3, j, str4, i, str5, str6, (String) null, (String) null, false, 0, str7, (String) null, 24064, (Object) null);
    }

    public final void logRewardedAdEvent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, @Nullable String str6) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "adUnitName");
        C8255OooO0o0.OooOOO0(str3, "status");
        C8255OooO0o0.OooOOO0(str4, "activityName");
        logAdEvent$default(this, AdDebugInfo.TYPE_REWARDED, str, str2, str3, j, str4, 0, str5, str6, (String) null, (String) null, false, 0, (String) null, (String) null, 32320, (Object) null);
    }

    public final void recordPlacementOpportunity(@NotNull String str, @Nullable String str2, float f, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str3, "userEngagement");
        PlacementTracker placementTracker2 = this.placementTracker;
        if (placementTracker2 != null) {
            placementTracker2.recordOpportunity(str, str2, f, str3);
        }
    }

    public final void setSessionId(long j) {
        Log.e("AdAutoLogger", "setSessionId: " + j);
        this.sessionCount1 = j;
    }
}
