package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class M extends X1 {
    public final N a;

    /* renamed from: b  reason: collision with root package name */
    public final C5995rc f4381b;

    public M(N n, C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(n, "adImpressionCallbackHandler");
        this.a = n;
        this.f4381b = rcVar;
    }

    public final void a(C5852i2 i2Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        this.a.a(this.f4381b);
    }

    public final void a(C5852i2 i2Var, String str) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOOO0(str, "error");
        LinkedHashMap a2 = this.f4381b.a();
        a2.put("networkType", E3.q());
        a2.put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2178);
        a2.put("reason", str);
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
    }
}
