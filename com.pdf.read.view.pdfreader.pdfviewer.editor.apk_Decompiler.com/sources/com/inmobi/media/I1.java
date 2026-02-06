package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class I1 extends Lambda implements Function0 {
    public final /* synthetic */ K1 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I1(K1 k1) {
        super(0);
        this.a = k1;
    }

    public final Object invoke() {
        K1 k1 = this.a;
        C5810f5 f5Var = k1.j;
        if (f5Var != null) {
            String a2 = k1.M;
            C8255OooO0o0.OooOO0o(a2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(a2, "loadWithRetry success");
        }
        this.a.I0();
        return Unit.INSTANCE;
    }
}
