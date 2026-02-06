package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class Ic extends E1 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Ic(Q0 q0, byte b2) {
        super(q0);
        C8255OooO0o0.OooOOO0(q0, "obj");
    }

    public static final void a(Ic ic, Object obj) {
        C8255OooO0o0.OooOOO0(ic, "this$0");
        ic.a(obj);
    }

    public abstract void a(Object obj);

    public final void b(Object obj) {
        new Handler(Looper.getMainLooper()).post(new C4504eyd3OXAZgV(22, this, obj));
    }
}
