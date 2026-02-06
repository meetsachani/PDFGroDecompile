package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.e8  reason: case insensitive filesystem */
public final class C5798e8 extends Ic {
    public final WeakReference d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5798e8(C7 c7) {
        super(c7, (byte) 6);
        C8255OooO0o0.OooOOO0(c7, "adUnit");
        this.d = new WeakReference(c7);
    }

    public final void a(Object obj) {
        short shortValue = ((Number) obj).shortValue();
        C7 c7 = (C7) this.d.get();
        if (c7 != null) {
            if (shortValue != 0) {
                c7.a((WeakReference<E0>) new WeakReference(c7.r()), shortValue, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            } else if (2 == c7.Q()) {
                c7.d((byte) 4);
                C6066x k = c7.k();
                Ya x = c7.x();
                E0 r = c7.r();
                if (k instanceof C6018t7) {
                    C6018t7 t7Var = (C6018t7) k;
                    t7Var.H = x;
                    t7Var.K = c7.T();
                    S0 s = c7.s();
                    s.getClass();
                    s.i = SystemClock.elapsedRealtime();
                    c7.u0();
                    c7.z0();
                    if (r != null) {
                        c7.f(r);
                    }
                } else if (r != null) {
                    r.a((Q0) c7, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    public final void c() {
        E0 r;
        super.c();
        C7 c7 = (C7) this.d.get();
        if (c7 != null && (r = c7.r()) != null) {
            r.a((Q0) c7, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    public final void a() {
        C7 c7 = (C7) this.d.get();
        if (c7 == null) {
            b((short) 13);
            return;
        }
        E0 r = c7.r();
        if (r != null) {
            b(Short.valueOf(c7.c(r)));
        }
    }
}
