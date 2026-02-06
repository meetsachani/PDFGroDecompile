package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b9  reason: case insensitive filesystem */
public final class C5754b9 extends R8 {
    public C5754b9(C5784d9 d9Var) {
        super(d9Var);
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
        return new Ib(applicationContext);
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        HashMap hashMap = C5784d9.c;
        N8.a(view, d7.d);
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        ((Ib) view).g = null;
        super.a(view);
    }
}
