package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.cb  reason: case insensitive filesystem */
public final class C5771cb {
    public Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4475b;

    public C5771cb(Ya ya, long j) {
        C8255OooO0o0.OooOOO0(ya, "view");
        this.a = ya;
        this.f4475b = j;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new C6573cWbN6pumKk(this, 9), this.f4475b);
    }

    public static final void a(C5771cb cbVar) {
        C8255OooO0o0.OooOOO0(cbVar, "this$0");
        Ya ya = cbVar.a;
        if (ya != null) {
            C5810f5 f5Var = ya.i;
            if (f5Var != null) {
                String str = Ya.P0;
                ((C5825g5) f5Var).a(str, Wa.a(ya, str, "TAG", "deferredDestroy "));
            }
            ya.destroy();
        }
        cbVar.a = null;
    }
}
