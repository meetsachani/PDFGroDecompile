package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class L0 extends Lambda implements Function1 {
    public final /* synthetic */ Q0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L0(Q0 q0) {
        super(1);
        this.a = q0;
    }

    public final Object invoke(Object obj) {
        short s;
        C5764c4 c4Var = (C5764c4) obj;
        C8255OooO0o0.OooOOO0(c4Var, "it");
        Q0 q0 = this.a;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        int ordinal = c4Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 18) {
                switch (ordinal) {
                    case 12:
                        s = 2101;
                        break;
                    case 13:
                        s = 2102;
                        break;
                    case 14:
                        s = 2103;
                        break;
                    case 15:
                        s = 2104;
                        break;
                    case 16:
                        s = 2105;
                        break;
                }
            } else {
                s = 2228;
            }
            q0.a(inMobiAdRequestStatus, true, s);
            return Unit.INSTANCE;
        }
        s = 2100;
        q0.a(inMobiAdRequestStatus, true, s);
        return Unit.INSTANCE;
    }
}
