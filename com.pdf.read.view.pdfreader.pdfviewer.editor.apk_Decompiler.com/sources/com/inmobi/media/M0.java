package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class M0 extends Lambda implements Function1 {
    public final /* synthetic */ Q0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public M0(Q0 q0) {
        super(1);
        this.a = q0;
    }

    public final Object invoke(Object obj) {
        C5764c4 c4Var = (C5764c4) obj;
        C8255OooO0o0.OooOOO0(c4Var, "it");
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).b(e, "load with retry failed - max retry reached - No network");
        }
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, C6023tc.a(c4Var));
        return Unit.INSTANCE;
    }
}
