package com.inmobi.media;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y8  reason: case insensitive filesystem */
public final class C6089y8 implements rd {
    public final /* synthetic */ A8 a;

    public C6089y8(A8 a8) {
        this.a = a8;
    }

    public final void a(View view, boolean z) {
        Z0 z0;
        C8255OooO0o0.OooOOO0(view, "view");
        A8 a8 = this.a;
        if (z) {
            a8.p();
        } else {
            C5783d8 h = a8.h();
            if (!(h == null || (z0 = h.l) == null)) {
                z0.a();
            }
        }
        this.a.a(view, z);
    }
}
