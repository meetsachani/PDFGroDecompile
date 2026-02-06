package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.InMobiAdRequestStatus;
import oOOO0O0O.o0oo0OOO.C6571SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class J0 extends C5741ab {
    public final /* synthetic */ Q0 a;

    public J0(Q0 q0) {
        this.a = q0;
    }

    public static final void a(Q0 q0) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 43);
    }

    public static final void b(Q0 q0) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        q0.q = true;
        q0.f();
    }

    public final void f(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (2 == this.a.Q()) {
            this.a.q0();
        }
    }

    public final void g(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        new Handler(Looper.getMainLooper()).post(new C6571SJowARcXwM(this.a, 0));
    }

    public final void h(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        if (2 == this.a.Q()) {
            new Handler(Looper.getMainLooper()).post(new C6571SJowARcXwM(this.a, 1));
        }
    }

    public final void a(C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(rcVar, "telemetryOnAdImpression");
        this.a.a(rcVar);
    }
}
