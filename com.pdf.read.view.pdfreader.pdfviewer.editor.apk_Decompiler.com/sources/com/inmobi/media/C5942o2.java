package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.o2  reason: case insensitive filesystem */
public final class C5942o2 {
    public final C5972q2 a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4547b;

    public C5942o2(C5972q2 q2Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(q2Var, "mEventHandler");
        this.a = q2Var;
        this.f4547b = f5Var;
    }

    public final void a(C5852i2 i2Var) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        i2Var.i.set(false);
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new C3429HISPj7KHQ7(i2Var, 26, this, handler));
    }

    public static final void a(C5852i2 i2Var, C5942o2 o2Var, Handler handler) {
        C8255OooO0o0.OooOOO0(i2Var, "$click");
        C8255OooO0o0.OooOOO0(o2Var, "this$0");
        C8255OooO0o0.OooOOO0(handler, "$handler");
        C5904l9 l9Var = new C5904l9(i2Var.f4511b, o2Var.f4547b);
        l9Var.x = false;
        l9Var.t = false;
        l9Var.u = false;
        HashMap a2 = C6027u2.a(C6027u2.a, i2Var);
        if (!a2.isEmpty()) {
            l9Var.i.putAll(a2);
        }
        new Hd(l9Var, new C5927n2(i2Var, o2Var, handler)).a();
    }
}
