package com.inmobi.media;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.v9  reason: case insensitive filesystem */
public final class C6048v9 extends C5904l9 {
    public final C6034u9 y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6048v9(C6034u9 u9Var, C5810f5 f5Var) {
        super(u9Var.c.getBeaconUrl(), f5Var);
        C8255OooO0o0.OooOOO0(u9Var, "novatiqData");
        this.y = u9Var;
        this.t = false;
        this.u = false;
        this.x = false;
    }

    public final void f() {
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            this.y.getClass();
            ((C5825g5) f5Var).a("Novatiq", "preparing Novatiq request with data - hyperId - " + this.y.a + " - sspHost - " + this.y.f4577b + " - pubId - inmobi");
        }
        super.f();
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.put("sptoken", this.y.a);
        }
        HashMap hashMap2 = this.j;
        if (hashMap2 != null) {
            this.y.getClass();
            hashMap2.put("sspid", "i6i");
        }
        HashMap hashMap3 = this.j;
        if (hashMap3 != null) {
            hashMap3.put("ssphost", this.y.f4577b);
        }
        HashMap hashMap4 = this.j;
        if (hashMap4 != null) {
            this.y.getClass();
            hashMap4.put("pubid", "inmobi");
        }
    }
}
