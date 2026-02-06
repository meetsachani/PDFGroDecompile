package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.o0oo0OOO.C6568OoooOoO;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.z0  reason: case insensitive filesystem */
public final class C6095z0 implements C5998s1 {
    public final /* synthetic */ A0 a;

    public C6095z0(A0 a0) {
        this.a = a0;
    }

    public static final void a(A0 a0, byte b2) {
        C8255OooO0o0.OooOOO0(a0, "this$0");
        a0.a.a(a0.c, false, b2 == 1 ? 78 : b2 == 2 ? 79 : b2 == 3 ? 80 : b2 == 4 ? 81 : b2 == 5 ? 5 : b2 == 6 ? 77 : b2 == 7 ? 31 : b2 == 8 ? (short) 27 : 82);
    }

    public static final void a(A0 a0) {
        C8255OooO0o0.OooOOO0(a0, "this$0");
        a0.a.a(a0.c, true, 0);
    }

    public final void a(C5879k kVar, byte b2) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        this.a.h.a(kVar, b2);
        A0 a0 = this.a;
        C5810f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            StringBuilder a2 = C5871j6.a(str, "access$getTAG$p(...)", "Notifying failure  to ad unit with placement ID (");
            a2.append(this.a.c);
            a2.append(')');
            ((C5825g5) f5Var).b(str, a2.toString());
        }
        new Handler(Looper.getMainLooper()).post(new C6568OoooOoO(this.a, b2, 1));
    }

    public final void a(C5879k kVar) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        this.a.h.a(kVar);
        A0 a0 = this.a;
        C5810f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            StringBuilder a2 = C5871j6.a(str, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            a2.append(this.a.c);
            a2.append(')');
            ((C5825g5) f5Var).a(str, a2.toString());
        }
        new Handler(Looper.getMainLooper()).post(new C6573cWbN6pumKk(this.a, 16));
    }
}
