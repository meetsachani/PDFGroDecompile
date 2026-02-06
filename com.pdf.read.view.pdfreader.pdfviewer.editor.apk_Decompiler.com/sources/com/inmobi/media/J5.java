package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class J5 extends Ic {
    public final WeakReference d;
    public final WeakReference e;
    public short f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J5(Q5 q5, E0 e0) {
        super(q5, (byte) 5);
        C8255OooO0o0.OooOOO0(q5, "adUnit");
        C8255OooO0o0.OooOOO0(e0, "eventListener");
        this.d = new WeakReference(q5);
        this.e = new WeakReference(e0);
    }

    public final void a(Object obj) {
        E0 e0;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Q5 q5 = (Q5) this.d.get();
        if (q5 != null && (e0 = (E0) this.e.get()) != null) {
            if (booleanValue) {
                C6066x k = q5.k();
                Ya x = q5.x();
                if (x != null) {
                    if (k instanceof C6018t7) {
                        C6018t7 t7Var = (C6018t7) k;
                        t7Var.H = x;
                        t7Var.K = q5.T();
                    } else {
                        q5.b(e0, 84);
                    }
                }
                q5.h(e0);
                return;
            }
            short s = this.f;
            if (s != 0) {
                q5.a((WeakReference<E0>) this.e, s, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            } else {
                q5.b(e0, 85);
            }
        }
    }

    public final void c() {
        super.c();
        Q5 q5 = (Q5) this.d.get();
        if (q5 != null && ((E0) this.e.get()) != null) {
            q5.a((WeakReference<E0>) this.e, 40, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    public final void a() {
        Q5 q5 = (Q5) this.d.get();
        E0 e0 = (E0) this.e.get();
        if (q5 == null || e0 == null) {
            b(Boolean.FALSE);
        } else if (q5.E0()) {
            short c = q5.c(e0);
            this.f = c;
            b(Boolean.valueOf(c == 0));
        } else {
            b(Boolean.FALSE);
        }
    }
}
