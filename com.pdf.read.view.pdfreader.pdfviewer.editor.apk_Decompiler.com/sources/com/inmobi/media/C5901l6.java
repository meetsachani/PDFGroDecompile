package com.inmobi.media;

import android.os.SystemClock;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: com.inmobi.media.l6  reason: case insensitive filesystem */
public final class C5901l6 {
    public static void a(C5841h6 h6Var, C6017t6 t6Var, Integer num, Function2 function2) {
        C8255OooO0o0.OooOOO0(h6Var, "funnelState");
        if (t6Var != null && h6Var.c > t6Var.f) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("plType", t6Var.a.c);
            linkedHashMap.put("impressionId", t6Var.a.f4575b);
            linkedHashMap.put("plId", Long.valueOf(t6Var.a.a));
            linkedHashMap.put("adType", t6Var.a.d);
            linkedHashMap.put("markupType", t6Var.a.e);
            linkedHashMap.put("creativeType", t6Var.a.f);
            linkedHashMap.put("metadataBlob", t6Var.a.g);
            linkedHashMap.put("isRewarded", Boolean.valueOf(t6Var.a.h));
            String str = t6Var.g;
            if (str == null) {
                str = t6Var.a.i;
            }
            linkedHashMap.put("trigger", str);
            linkedHashMap.put("urlType", t6Var.f4568b);
            if (num != null) {
                linkedHashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, num);
            }
            long j = t6Var.d;
            if (j != 0) {
                ScheduledExecutorService scheduledExecutorService = Xc.a;
                linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            }
            t6Var.f = h6Var.c;
            ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(new C6530OooOO0o(14, (Object) linkedHashMap, (Object) h6Var));
            if (t6Var.c <= ((TelemetryConfig.LandingPageConfig) t6Var.e.getValue()).getMaxFunnelsToTrackPerAd() && function2 != null) {
                String str2 = h6Var.f4506b;
                String str3 = t6Var.g;
                if (str3 == null) {
                    str3 = t6Var.a.i;
                }
                function2.invoke(str2, HISPj7KHQ7.SJowARcXwM(new Pair("$OPENMODE", str3), new Pair("$URLTYPE", t6Var.f4568b)));
            }
        }
    }

    public static String a(String str) {
        if (str == null || str.length() == 0 || !OooOO0.o0Oo0oo(str, "://", false)) {
            return "invalid";
        }
        if (C8337OooOOo0.o0ooOOo(str, "inmobideeplink://", true)) {
            return "inmobideeplink";
        }
        if (C8337OooOOo0.o0ooOOo(str, "inmobinativebrowser://", true)) {
            return "inmobinativebrowser";
        }
        if (C8337OooOOo0.o0ooOOo(str, "https://", true)) {
            return TournamentShareDialogURIBuilder.scheme;
        }
        if (C8337OooOOo0.o0ooOOo(str, "http://", true)) {
            return "http";
        }
        if (C8337OooOOo0.o0ooOOo(str, "market://", true)) {
            return "market";
        }
        return SDKConstants.PARAM_TOURNAMENTS_DEEPLINK;
    }

    public static /* synthetic */ void a(C5841h6 h6Var, C6017t6 t6Var, Integer num, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        a(h6Var, t6Var, num, (Function2) null);
    }

    public static final void a(Map map, C5841h6 h6Var) {
        C8255OooO0o0.OooOOO0(map, "$keyValueMap");
        C8255OooO0o0.OooOOO0(h6Var, "$funnelState");
        map.put("networkType", E3.q());
        String str = h6Var.a;
        C5862ic icVar = C5862ic.a;
        C5862ic.b(str, map, C5922mc.SDK);
    }
}
