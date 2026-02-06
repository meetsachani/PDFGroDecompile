package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.l7  reason: case insensitive filesystem */
public final class C5902l7 extends X1 {
    public final /* synthetic */ C6018t7 a;

    public C5902l7(C6018t7 t7Var) {
        this.a = t7Var;
    }

    public final void a(C5852i2 i2Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C6018t7 t7Var = this.a;
        LinkedHashMap linkedHashMap = t7Var.R;
        C5995rc rcVar = new C5995rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, t7Var.i.f, t7Var.getCreativeId(), "inmobiJson");
        rcVar.e = "nativeBeacon";
        O0 o0 = this.a.w;
        if (o0 != null) {
            rcVar.e = "nativeBeacon";
            if (o0.a.Z()) {
                rcVar.b();
            } else {
                o0.a.D.a(rcVar);
            }
        }
    }

    public final void a(C5852i2 i2Var, String str) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOOO0(str, "error");
        C6018t7 t7Var = this.a;
        LinkedHashMap linkedHashMap = t7Var.R;
        C5995rc rcVar = new C5995rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, t7Var.i.f, t7Var.getCreativeId(), "inmobiJson");
        rcVar.e = "nativeBeacon";
        LinkedHashMap a2 = rcVar.a();
        a2.put("networkType", E3.q());
        a2.put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2178);
        a2.put("reason", str);
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
    }
}
