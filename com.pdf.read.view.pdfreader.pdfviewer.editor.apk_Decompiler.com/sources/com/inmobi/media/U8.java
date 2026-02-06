package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class U8 extends R8 {
    public final /* synthetic */ C5784d9 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U8(C5784d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new C6071x4(context.getApplicationContext());
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof C6071x4) {
            C6071x4 x4Var = (C6071x4) view;
            this.e.getClass();
            HashMap hashMap = C5784d9.c;
            x4Var.setLayoutParams(new ViewGroup.LayoutParams(N8.a(d7.d.a.x), N8.a(d7.d.a.y)));
            x4Var.setContentMode(d7.d.g);
            x4Var.setGifImpl((C6043v4) ((S7) d7).y.getValue());
            N8.a((View) x4Var, d7.d);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (view instanceof C6071x4) {
            ((C6071x4) view).setGifImpl((C6043v4) null);
            super.a(view);
        }
    }
}
