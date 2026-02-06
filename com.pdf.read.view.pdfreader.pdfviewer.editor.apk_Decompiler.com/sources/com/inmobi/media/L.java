package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.RootConfig;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class L extends Ic {
    public final C5810f5 d;
    public final WeakReference e;
    public K f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L(Q0 q0, C5810f5 f5Var) {
        super(q0, (byte) 0);
        C8255OooO0o0.OooOOO0(q0, "adUnit");
        this.d = f5Var;
        this.e = new WeakReference(q0);
    }

    public final void a(Object obj) {
        C6067x0 x0Var = (C6067x0) obj;
        Q0 q0 = (Q0) this.e.get();
        if (q0 != null) {
            q0.b((byte) 0);
            if (this.f != null) {
                Y I = q0.I();
                K k = this.f;
                C8255OooO0o0.OooOO0(k);
                InMobiAdRequestStatus inMobiAdRequestStatus = k.a;
                K k2 = this.f;
                C8255OooO0o0.OooOO0(k2);
                q0.a(I, inMobiAdRequestStatus, k2.f4370b);
            } else if (x0Var == null) {
                q0.a(q0.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
            } else if (x0Var.m()) {
                q0.c(x0Var);
            } else {
                q0.d(x0Var);
            }
        }
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.e.get();
        if (q0 != null) {
            q0.b((byte) 0);
            q0.a(q0.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2117);
        }
    }

    public final void a() {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("AdFetcherTask", "executeTask " + this);
        }
        Q0 q0 = (Q0) this.e.get();
        if (q0 == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("AdFetcherTask", "adUnit is null. fail");
            }
            this.f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 2111);
            b((Object) null);
            return;
        }
        LinkedHashMap linkedHashMap = K2.a;
        if (!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", (J2) null)).isMonetizationDisabled()) {
            S0 s = q0.s();
            s.getClass();
            s.f = SystemClock.elapsedRealtime();
            try {
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).a("AdFetcherTask", "getting ad from store");
                }
                b(q0.p().a(q0.h0(), q0.F()));
            } catch (K e2) {
                C8255OooO0o0.OooOO0o(Q0.e(), "<get-TAG>(...)");
                this.f = e2;
                b((Object) null);
            }
        } else {
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).b("AdFetcherTask", "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
            }
            this.f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), 2012);
            b((Object) null);
        }
    }
}
