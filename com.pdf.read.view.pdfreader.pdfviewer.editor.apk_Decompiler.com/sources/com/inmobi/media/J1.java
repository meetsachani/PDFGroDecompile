package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class J1 extends Lambda implements Function1 {
    public final /* synthetic */ K1 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J1(K1 k1) {
        super(1);
        this.a = k1;
    }

    public final Object invoke(Object obj) {
        C5764c4 c4Var = (C5764c4) obj;
        C8255OooO0o0.OooOOO0(c4Var, "it");
        K1 k1 = this.a;
        C5810f5 f5Var = k1.j;
        if (f5Var != null) {
            String a2 = k1.M;
            C8255OooO0o0.OooOO0o(a2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).b(a2, "loadWithRetry error - " + c4Var);
        }
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, C6023tc.a(c4Var));
        return Unit.INSTANCE;
    }
}
