package com.inmobi.media;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Ja implements rd {
    public final /* synthetic */ Ya a;

    public Ja(Ya ya) {
        this.a = ya;
    }

    public final void a(View view, boolean z) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (view instanceof Ya) {
            if (this.a.hasWindowFocus()) {
                this.a.c(z);
            } else {
                this.a.c(false);
            }
        }
    }
}
