package com.inmobi.media;

import android.os.Message;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.l2  reason: case insensitive filesystem */
public final class C5897l2 implements C5972q2 {
    public final /* synthetic */ C5912m2 a;

    public C5897l2(C5912m2 m2Var) {
        this.a = m2Var;
    }

    public final void a(C5852i2 i2Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C5912m2 m2Var = this.a;
        m2Var.getClass();
        Message obtain = Message.obtain();
        obtain.what = 4;
        obtain.obj = i2Var;
        m2Var.sendMessage(obtain);
    }

    public final void a(C5852i2 i2Var, C5764c4 c4Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOOO0(c4Var, IronSourceConstants.EVENTS_ERROR_CODE);
        C5810f5 f5Var = this.a.a;
        if (f5Var != null) {
            String f = C6027u2.f();
            ((C5825g5) f5Var).b(f, C2371HISPj7KHQ7.OooO0oO(C5871j6.a(f, "access$getTAG$p(...)", "Pinging click ("), i2Var.f4511b, ") via WebView failed ..."));
        }
        C6027u2.c(C6027u2.a, i2Var);
        this.a.b(i2Var);
    }
}
