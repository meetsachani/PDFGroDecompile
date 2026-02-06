package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a8  reason: case insensitive filesystem */
public final class C5738a8 implements G8 {
    public final /* synthetic */ C5783d8 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8 f4458b;

    public C5738a8(C5783d8 d8Var, C8 c8) {
        this.a = d8Var;
        this.f4458b = c8;
    }

    public final void a(byte b2) {
        C6018t7 t7Var = this.a.f4481b;
        if (!t7Var.t && (t7Var instanceof A8) && b2 != 4) {
            if (b2 == 0) {
                try {
                    C5908ld ldVar = ((A8) t7Var).p;
                    if (ldVar != null) {
                        ldVar.a((byte) 5);
                    }
                } catch (Exception e) {
                    C5783d8 d8Var = this.a;
                    C5810f5 f5Var = d8Var.f;
                    if (f5Var != null) {
                        String str = d8Var.g;
                        C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                        StringBuilder sb = new StringBuilder("SDK encountered unexpected error in handling (");
                        sb.append(b2);
                        sb.append(") event; ");
                        ((C5825g5) f5Var).b(str, Ed.a(e, sb));
                    }
                    C6058w5 w5Var = C6058w5.a;
                    C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
                }
            } else if (b2 == 1) {
                ((A8) t7Var).g(this.f4458b);
            } else if (b2 == 2) {
                ((A8) t7Var).f(this.f4458b);
            } else if (b2 == 3) {
                ((A8) t7Var).h(this.f4458b);
            } else if (b2 == 5) {
                ((A8) t7Var).d(this.f4458b);
            }
        }
    }
}
