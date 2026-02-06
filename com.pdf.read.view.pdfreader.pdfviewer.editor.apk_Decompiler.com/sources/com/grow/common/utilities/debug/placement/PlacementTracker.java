package com.grow.common.utilities.debug.placement;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.annotation.Keep;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import com.grow.common.utilities.debug.model.AdPlacement;
import com.grow.common.utilities.debug.model.PlacementOpportunity;
import com.grow.common.utilities.debug.model.PlacementPerformance;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00OoOo.C2515BsUTWEAMAI;
import oOOO0O0O.o00OoOo.C2528eyd3OXAZgV;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.o0oOo00.C6341HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PlacementTracker {
    @NotNull
    public static final C6341HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    @Nullable
    public static volatile PlacementTracker INSTANCE;
    @NotNull
    private final C8491OoooOO0 _activePlacements;
    @NotNull
    private final C8491OoooOO0 _performanceData;
    @NotNull
    private final Context context;
    @NotNull
    private final List<PlacementOpportunity> placementOpportunities;
    @NotNull
    private final ConcurrentHashMap<String, PlacementPerformance> placementPerformance;
    @NotNull
    private final ConcurrentHashMap<String, AdPlacement> registeredPlacements;

    public /* synthetic */ PlacementTracker(Context context2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context2);
    }

    private final String getCurrentMemoryPressure() {
        Runtime runtime = Runtime.getRuntime();
        double freeMemory = (((double) (runtime.totalMemory() - runtime.freeMemory())) / ((double) runtime.maxMemory())) * ((double) 100);
        return freeMemory > 80.0d ? PlacementOpportunity.MEMORY_HIGH : freeMemory > 60.0d ? PlacementOpportunity.MEMORY_NORMAL : PlacementOpportunity.MEMORY_LOW;
    }

    private final String getCurrentNetworkCondition() {
        Object systemService = this.context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? (networkCapabilities == null || !networkCapabilities.hasTransport(0)) ? "NONE" : PlacementOpportunity.NETWORK_MOBILE : PlacementOpportunity.NETWORK_WIFI;
    }

    /* access modifiers changed from: private */
    public static final PlacementPerformance recordAdClick$lambda$5(PlacementPerformance placementPerformance2) {
        C8255OooO0o0.OooOOO0(placementPerformance2, "performance");
        return PlacementPerformance.copy$default(placementPerformance2, (String) null, 0, 0, 0, 0, placementPerformance2.getAdClicks() + 1, 0, 0.0d, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524255, (Object) null).calculateMetrics();
    }

    /* access modifiers changed from: private */
    public static final PlacementOpportunity recordAdFailure$lambda$6(String str, PlacementOpportunity placementOpportunity) {
        PlacementOpportunity placementOpportunity2 = placementOpportunity;
        C8255OooO0o0.OooOOO0(placementOpportunity2, "opportunity");
        return PlacementOpportunity.copy$default(placementOpportunity2, (String) null, 0, (String) null, (String) null, 0.0f, (String) null, (String) null, (String) null, (String) null, false, false, str, 2047, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PlacementPerformance recordAdFailure$lambda$7(PlacementPerformance placementPerformance2) {
        C8255OooO0o0.OooOOO0(placementPerformance2, "performance");
        return PlacementPerformance.copy$default(placementPerformance2, (String) null, 0, 0, 0, 0, 0, placementPerformance2.getAdFailures() + 1, 0.0d, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524223, (Object) null).calculateMetrics();
    }

    /* access modifiers changed from: private */
    public static final PlacementPerformance recordAdLoad$lambda$2(long j, PlacementPerformance placementPerformance2) {
        long j2 = j;
        C8255OooO0o0.OooOOO0(placementPerformance2, "performance");
        int adLoads = placementPerformance2.getAdLoads() + 1;
        return PlacementPerformance.copy$default(placementPerformance2, (String) null, 0, 0, adLoads, 0, 0, 0, adLoads == 1 ? (double) j2 : ((placementPerformance2.getAverageLoadTime() * ((double) placementPerformance2.getAdLoads())) + ((double) j2)) / ((double) adLoads), 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524151, (Object) null).calculateMetrics();
    }

    /* access modifiers changed from: private */
    public static final PlacementOpportunity recordAdShow$lambda$3(PlacementOpportunity placementOpportunity) {
        PlacementOpportunity placementOpportunity2 = placementOpportunity;
        C8255OooO0o0.OooOOO0(placementOpportunity2, "opportunity");
        return PlacementOpportunity.copy$default(placementOpportunity2, (String) null, 0, (String) null, (String) null, 0.0f, (String) null, (String) null, (String) null, (String) null, false, true, (String) null, 3071, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PlacementPerformance recordAdShow$lambda$4(PlacementPerformance placementPerformance2) {
        C8255OooO0o0.OooOOO0(placementPerformance2, "performance");
        return PlacementPerformance.copy$default(placementPerformance2, (String) null, 0, 0, 0, placementPerformance2.getAdShows() + 1, 0, 0, 0.0d, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524271, (Object) null).calculateMetrics();
    }

    public static /* synthetic */ void recordOpportunity$default(PlacementTracker placementTracker, String str, String str2, float f, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 8) != 0) {
            str3 = PlacementOpportunity.ENGAGEMENT_MEDIUM;
        }
        placementTracker.recordOpportunity(str, str2, f, str3);
    }

    /* access modifiers changed from: private */
    public static final PlacementPerformance recordOpportunity$lambda$1(PlacementPerformance placementPerformance2) {
        C8255OooO0o0.OooOOO0(placementPerformance2, "performance");
        return PlacementPerformance.copy$default(placementPerformance2, (String) null, placementPerformance2.getTotalOpportunities() + 1, 0, 0, 0, 0, 0, 0.0d, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524285, (Object) null);
    }

    private final void updateOpportunity(String str, Function1<? super PlacementOpportunity, PlacementOpportunity> function1) {
        int i;
        synchronized (this.placementOpportunities) {
            try {
                List<PlacementOpportunity> list = this.placementOpportunities;
                ListIterator<PlacementOpportunity> listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (C8255OooO0o0.OooO0o(listIterator.previous().getPlacementId(), str)) {
                            i = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i >= 0) {
                    List<PlacementOpportunity> list2 = this.placementOpportunities;
                    list2.set(i, function1.invoke(list2.get(i)));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void updatePlacementPerformance(String str, Function1<? super PlacementPerformance, PlacementPerformance> function1) {
        PlacementPerformance placementPerformance2 = this.placementPerformance.get(str);
        if (placementPerformance2 == null) {
            placementPerformance2 = new PlacementPerformance(str, 0, 0, 0, 0, 0, 0, 0.0d, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (String) null, (String) null, 524286, (C8263OyIbF7L6XB) null);
        }
        this.placementPerformance.put(str, function1.invoke(placementPerformance2));
        updateStateFlows();
    }

    private final void updateStateFlows() {
        C8491OoooOO0 ooooOO0 = this._activePlacements;
        Collection<AdPlacement> values = this.registeredPlacements.values();
        C8255OooO0o0.OooOO0o(values, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object next : values) {
            if (((AdPlacement) next).isActive()) {
                arrayList.add(next);
            }
        }
        C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, arrayList);
        C8491OoooOO0 ooooOO02 = this._performanceData;
        Map OooO0Oo = HISPj7KHQ7.OooO0Oo(this.placementPerformance);
        C7031OooOo0o oooOo0o2 = (C7031OooOo0o) ooooOO02;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, OooO0Oo);
    }

    public final void recordAdClick(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        updatePlacementPerformance(str, new oOOO0O0O.o.HISPj7KHQ7(15));
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Recorded ad click for placement: ".concat(str));
    }

    public final void recordAdFailure(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, "reason");
        updateOpportunity(str, new C2515BsUTWEAMAI(str2, 1));
        updatePlacementPerformance(str, new oOOO0O0O.o.HISPj7KHQ7(16));
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Recorded ad failure for placement: " + str + " - " + str2);
    }

    public final void recordAdLoad(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        updatePlacementPerformance(str, new C2528eyd3OXAZgV(j, 1));
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Recorded ad load for placement: " + str + " (" + j + "ms)");
    }

    public final void recordAdShow(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        updateOpportunity(str, new oOOO0O0O.o.HISPj7KHQ7(13));
        updatePlacementPerformance(str, new oOOO0O0O.o.HISPj7KHQ7(14));
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Recorded ad show for placement: ".concat(str));
    }

    public final void recordOpportunity(@NotNull String str, @Nullable String str2, float f, @NotNull String str3) {
        String str4 = str;
        C8255OooO0o0.OooOOO0(str4, d9.j);
        C8255OooO0o0.OooOOO0(str3, "userEngagement");
        if (!this.registeredPlacements.containsKey(str4)) {
            oOOO0O0O.o00O00O.HISPj7KHQ7.BsUTWEAMAI("Opportunity recorded for unregistered placement: ".concat(str4));
            return;
        }
        AdDataCollector.Companion.getClass();
        PlacementOpportunity placementOpportunity = r2;
        PlacementOpportunity placementOpportunity2 = new PlacementOpportunity(str, 0, C6333HISPj7KHQ7.HISPj7KHQ7().getSessionId(), str2, f, str3, getCurrentNetworkCondition(), PlacementOpportunity.APP_FOREGROUND, getCurrentMemoryPressure(), false, false, (String) null, 3586, (C8263OyIbF7L6XB) null);
        synchronized (this.placementOpportunities) {
            this.placementOpportunities.add(placementOpportunity);
        }
        updatePlacementPerformance(str4, new oOOO0O0O.o.HISPj7KHQ7(12));
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Recorded opportunity for placement: ".concat(str4));
    }

    private PlacementTracker(Context context2) {
        this.context = context2;
        this.registeredPlacements = new ConcurrentHashMap<>();
        this.placementOpportunities = new ArrayList();
        this.placementPerformance = new ConcurrentHashMap<>();
        this._activePlacements = C8503Oooooo0.HISPj7KHQ7(EmptyList.INSTANCE);
        this._performanceData = C8503Oooooo0.HISPj7KHQ7(HISPj7KHQ7.BsUTWEAMAI());
    }
}
