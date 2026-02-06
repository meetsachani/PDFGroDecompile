package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class B7 extends Lambda implements Function1 {
    public final /* synthetic */ C7 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B7(C7 c7) {
        super(1);
        this.a = c7;
    }

    public final Object invoke(Object obj) {
        C5764c4 c4Var = (C5764c4) obj;
        C8255OooO0o0.OooOOO0(c4Var, "it");
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, C6023tc.a(c4Var));
        return Unit.INSTANCE;
    }
}
