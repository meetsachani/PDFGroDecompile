package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class V1 extends WebView {
    public final C8218SJowARcXwM a = HISPj7KHQ7.Wja3o2vx62(new U1(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public V1(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public abstract C5946o6 f();

    @NotNull
    public final C5946o6 getLandingPageHandler() {
        return (C5946o6) this.a.getValue();
    }
}
