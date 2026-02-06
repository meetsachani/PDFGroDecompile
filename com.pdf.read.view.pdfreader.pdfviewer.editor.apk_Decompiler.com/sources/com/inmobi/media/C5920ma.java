package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.ma  reason: case insensitive filesystem */
public abstract class C5920ma {
    public static final void a(C5905la laVar) {
        C8255OooO0o0.OooOOO0(laVar, "telemetryType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (laVar instanceof C5845ha) {
            linkedHashMap.put("trigger", ((C5845ha) laVar).a);
            C5862ic icVar = C5862ic.a;
            C5862ic.b("BillingClientConnectionError", linkedHashMap, C5922mc.SDK);
        } else if (laVar instanceof C5860ia) {
            linkedHashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(((C5860ia) laVar).a));
            C5862ic icVar2 = C5862ic.a;
            C5862ic.b("IAPFetchFailed", linkedHashMap, C5922mc.SDK);
        } else if (laVar instanceof C5890ka) {
            String str = ((C5890ka) laVar).a;
            if (str != null) {
                linkedHashMap.put("trigger", str);
            }
            C5862ic icVar3 = C5862ic.a;
            C5862ic.b("BillingClientNotCompatible", linkedHashMap, C5922mc.SDK);
        } else if (laVar instanceof C5875ja) {
            C5862ic icVar4 = C5862ic.a;
            C5862ic.b("IAPFetchSuccess", linkedHashMap, C5922mc.SDK);
        }
    }
}
