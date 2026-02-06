package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.u4  reason: case insensitive filesystem */
public final class C6029u4 extends Ic {
    public final long d;
    public final C5810f5 e;
    public final WeakReference f;
    public K g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6029u4(Q0 q0, long j, C5810f5 f5Var) {
        super(q0, (byte) 2);
        C8255OooO0o0.OooOOO0(q0, "adUnit");
        this.d = j;
        this.e = f5Var;
        this.f = new WeakReference(q0);
    }

    public final void a(Object obj) {
        byte[] bArr = (byte[]) obj;
        Q0 q0 = (Q0) this.f.get();
        if (q0 != null) {
            if (this.g != null) {
                C5810f5 f5Var = this.e;
                if (f5Var != null) {
                    ((C5825g5) f5Var).d("GetSignalsWorker", "AdUnit " + q0 + " state - FAILED");
                }
                q0.d((byte) 3);
            }
            E0 r = q0.r();
            if (r != null) {
                K k = this.g;
                if (k != null) {
                    C5810f5 f5Var2 = this.e;
                    if (f5Var2 != null) {
                        ((C5825g5) f5Var2).a("GetSignalsWorker", "get signals failed", k);
                    }
                    q0.a((int) k.f4370b, this.d);
                    r.b(new InMobiAdRequestStatus(k.a.getStatusCode()));
                } else if (bArr == null) {
                    q0.d((byte) 3);
                    C5810f5 f5Var3 = this.e;
                    if (f5Var3 != null) {
                        ((C5825g5) f5Var3).d("GetSignalsWorker", "AdUnit " + this + " state - FAILED");
                    }
                    C5810f5 f5Var4 = this.e;
                    if (f5Var4 != null) {
                        ((C5825g5) f5Var4).b("GetSignalsWorker", "no request created - fail");
                    }
                    q0.a(13, this.d);
                    r.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                } else {
                    q0.b(this.d);
                    r.a(bArr);
                    C5810f5 f5Var5 = this.e;
                    if (f5Var5 != null) {
                        ((C5825g5) f5Var5).a("GetSignalsWorker", "callback - onRequestCreated");
                    }
                }
            }
        }
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.f.get();
        if (q0 != null) {
            E0 r = q0.r();
            C5810f5 f5Var = this.e;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("GetSignalsWorker", "onOOM");
            }
            if (r != null) {
                r.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
            }
        }
    }

    public final void a() {
        Q0 q0 = (Q0) this.f.get();
        if ((q0 != null ? q0.H() : null) == null) {
            C5810f5 f5Var = this.e;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("GetSignalsWorker", "OAManager is null");
            }
            b((Object) null);
        } else if (q0.r() == null) {
            C5810f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("GetSignalsWorker", "listener is null");
            }
            b((Object) null);
        } else {
            try {
                C6062w9 H = q0.H();
                b(H != null ? new C6076x9(H.a).a() : null);
            } catch (K e2) {
                this.g = e2;
                b((Object) null);
            }
        }
    }
}
