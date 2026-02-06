package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.qt;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.w1  reason: case insensitive filesystem */
public final class C6054w1 extends Ic {
    public final JSONObject d;
    public final C5810f5 e;
    public final WeakReference f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6054w1(Q0 q0, JSONObject jSONObject, C5810f5 f5Var) {
        super(q0, (byte) 4);
        C8255OooO0o0.OooOOO0(q0, "adUnit");
        C8255OooO0o0.OooOOO0(jSONObject, qt.n);
        this.d = jSONObject;
        this.e = f5Var;
        this.f = new WeakReference(q0);
    }

    public final void a(Object obj) {
        E0 r;
        InMobiAdRequestStatus inMobiAdRequestStatus = (InMobiAdRequestStatus) obj;
        Q0 q0 = (Q0) this.f.get();
        if (q0 != null && (r = q0.r()) != null) {
            if (inMobiAdRequestStatus == null) {
                q0.d((byte) 2);
                C5810f5 f5Var = this.e;
                if (f5Var != null) {
                    ((C5825g5) f5Var).d("AuctionCloseWorker", "AdUnit " + q0 + " state - AVAILABLE");
                }
                q0.e(r);
                return;
            }
            q0.b(inMobiAdRequestStatus, true, 2182);
        }
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.f.get();
        if (q0 != null) {
            q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, 2181);
        }
    }

    public final void a() {
        C6067x0 y;
        Q0 q0 = (Q0) this.f.get();
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if ((q0 != null ? q0.y() : null) == null) {
            b(inMobiAdRequestStatus);
            return;
        }
        try {
            AdConfig j = q0.j();
            if (!(j == null || (y = q0.y()) == null)) {
                y.a(this.d, j, this.e);
            }
            b((Object) null);
        } catch (Exception unused) {
            Q0.e();
            b(inMobiAdRequestStatus);
        }
    }
}
