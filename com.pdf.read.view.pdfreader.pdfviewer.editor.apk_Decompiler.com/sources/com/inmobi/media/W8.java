package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class W8 extends R8 {
    public W8(C5784d9 d9Var) {
        super(d9Var);
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
        return new C5873j8(applicationContext);
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        HashMap hashMap = C5784d9.c;
        N8.a(view, d7.d);
    }
}
