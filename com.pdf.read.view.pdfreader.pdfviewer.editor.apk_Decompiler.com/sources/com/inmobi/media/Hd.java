package com.inmobi.media;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Hd {
    public final C5904l9 a;

    /* renamed from: b  reason: collision with root package name */
    public final C5927n2 f4361b;
    public Gd c;

    public Hd(C5904l9 l9Var, C5927n2 n2Var) {
        C8255OooO0o0.OooOOO0(l9Var, "mNetworkRequest");
        C8255OooO0o0.OooOOO0(n2Var, "mWebViewClient");
        this.a = l9Var;
        this.f4361b = n2Var;
    }

    public final void a() {
        try {
            Context d = Kb.d();
            if (d != null) {
                Gd gd = new Gd(d);
                gd.setWebViewClient(this.f4361b);
                gd.getSettings().setJavaScriptEnabled(true);
                gd.getSettings().setCacheMode(2);
                this.c = gd;
            }
            Gd gd2 = this.c;
            if (gd2 != null) {
                String d2 = this.a.d();
                C5904l9 l9Var = this.a;
                boolean z = C5964p9.a;
                C5964p9.a(l9Var.i);
                gd2.loadUrl(d2, l9Var.i);
            }
        } catch (Exception unused) {
        }
    }
}
