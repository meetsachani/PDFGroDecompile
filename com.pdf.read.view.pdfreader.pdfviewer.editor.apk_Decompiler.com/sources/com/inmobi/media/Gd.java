package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Gd extends WebView {
    public boolean a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Gd(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void destroy() {
        this.a = true;
        super.destroy();
    }
}
