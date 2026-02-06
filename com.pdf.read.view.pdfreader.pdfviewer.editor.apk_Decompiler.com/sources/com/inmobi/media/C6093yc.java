package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import oOOO0O0O.o0oo0OOO.C6568OoooOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.yc  reason: case insensitive filesystem */
public final class C6093yc {
    public final Q0 a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f4595b = new HashMap();

    public C6093yc(Q0 q0) {
        C8255OooO0o0.OooOOO0(q0, "timeOutInformer");
        this.a = q0;
    }

    public final void a(byte b2) {
        new Handler(Looper.getMainLooper()).post(new C6568OoooOoO(this, b2, 0));
    }

    public static final void a(C6093yc ycVar, byte b2) {
        C8255OooO0o0.OooOOO0(ycVar, "this$0");
        ycVar.a.a(b2);
    }
}
