package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import androidx.core.app.NotificationCompat;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.HashMap;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class I0 extends E1 {
    public final /* synthetic */ Q0 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I0(Q0 q0) {
        super(q0);
        this.d = q0;
    }

    public final void a() {
        HashMap hashMap;
        Q0 q0 = (Q0) this.f4343b.get();
        if (q0 != null) {
            try {
                byte J = q0.J();
                JSONObject jSONObject = new JSONObject(q0.L());
                AdConfig j = q0.j();
                C8255OooO0o0.OooOO0(j);
                JSONObject jSONObject2 = null;
                if (q0.y() == null) {
                    hashMap = null;
                } else {
                    boolean z = C5964p9.a;
                    C6067x0 y = q0.y();
                    if (y != null) {
                        jSONObject2 = y.h();
                    }
                    hashMap = C5964p9.a(jSONObject2);
                }
                P7 p7 = new P7(J, jSONObject, (P7) null, false, j, hashMap, (C5878jd) null, this.d.j);
                Handler D = this.d.D();
                if (D != null) {
                    D.post(new C4504eyd3OXAZgV(21, p7, this.d));
                }
            } catch (Exception e) {
                C5810f5 f5Var = this.d.j;
                if (f5Var != null) {
                    String e2 = Q0.e();
                    C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                    ((C5825g5) f5Var).a(e2, "Exception for handleInterActive ", e);
                }
                q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 76);
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.f4343b.get();
        if (q0 != null) {
            q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, 40);
        }
    }

    public static final void a(P7 p7, Q0 q0) {
        P7 p72 = p7;
        Q0 q02 = q0;
        C8255OooO0o0.OooOOO0(p72, "$dataModel");
        C8255OooO0o0.OooOOO0(q02, "this$0");
        try {
            C5814f9 f9Var = p72.r;
            C5834h m = q0.m();
            if (f9Var != null && q0.t() != null && m != null) {
                Context t = q0.t();
                C8255OooO0o0.OooOO0(t);
                q02.n = new Ya(t, q0.J(), q02.d(0), q0.n(), false, (String) null, 0, (C5756bb) null, (C5810f5) null, PsExtractor.VIDEO_STREAM_MASK);
                Ya x = q0.x();
                if (x != null) {
                    x.setAdType(q0.I().b());
                }
                Ya x2 = q0.x();
                if (x2 != null) {
                    C5741ab a = q0.K;
                    AdConfig j = q0.j();
                    C8255OooO0o0.OooOO0(j);
                    x2.a(a, j);
                }
                Ya x3 = q0.x();
                if (x3 != null) {
                    C5810f5 f5Var = x3.i;
                    if (f5Var != null) {
                        String str = Ya.P0;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        ((C5825g5) f5Var).a(str, "disableUrlsToOpenInExternalApp " + x3);
                    }
                    x3.s = true;
                }
                Ya x4 = q0.x();
                if (x4 != null) {
                    x4.setBlobProvider(q02);
                }
                Ya x5 = q0.x();
                if (x5 != null) {
                    x5.setPreloadView(true);
                }
                Ya x6 = q0.x();
                if (x6 != null) {
                    x6.setPlacementId(q0.I().l());
                }
                Ya x7 = q0.x();
                if (x7 != null) {
                    x7.setCreativeId(m.o());
                }
                Ya x8 = q0.x();
                if (x8 != null) {
                    x8.setAllowAutoRedirection(q02.b(0));
                }
                Q0.a(q02, m, q0.x());
                if (q0.T() == 0) {
                    q02.a(true, q0.x());
                }
                if ("URL".equals(f9Var.y)) {
                    Ya x9 = q0.x();
                    if (x9 != null) {
                        Object obj = f9Var.e;
                        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                        x9.d((String) obj);
                        return;
                    }
                    return;
                }
                Ya x10 = q0.x();
                if (x10 != null) {
                    Object obj2 = f9Var.e;
                    C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.String");
                    x10.c((String) obj2);
                }
            }
        } catch (Exception e) {
            C5810f5 f5Var2 = q02.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).a(e2, "Exception for handleInterActive ", e);
            }
            q02.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 76);
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
