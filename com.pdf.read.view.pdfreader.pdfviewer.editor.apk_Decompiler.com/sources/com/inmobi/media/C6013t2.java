package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.t2  reason: case insensitive filesystem */
public final class C6013t2 implements C5972q2 {
    public final void a(C5852i2 i2Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
        C6027u2.b(C6027u2.a, i2Var);
        C5867j2 b2 = Db.b();
        b2.getClass();
        b2.a("id = ?", new String[]{String.valueOf(i2Var.a)});
    }

    public final void a(C5852i2 i2Var, C5764c4 c4Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOOO0(c4Var, IronSourceConstants.EVENTS_ERROR_CODE);
        C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
        if (i2Var.f == 0) {
            C6027u2.a.a(i2Var, c4Var.name());
        }
        C6027u2 u2Var = C6027u2.a;
        C6027u2.c(u2Var, i2Var);
        u2Var.h();
    }
}
