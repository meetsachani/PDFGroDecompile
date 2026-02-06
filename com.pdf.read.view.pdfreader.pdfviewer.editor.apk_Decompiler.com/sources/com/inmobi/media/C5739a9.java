package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a9  reason: case insensitive filesystem */
public final class C5739a9 extends R8 {
    public final /* synthetic */ C5784d9 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5739a9(C5784d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
        return new M8(applicationContext);
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof M8) {
            M8 m8 = (M8) view;
            this.e.getClass();
            HashMap hashMap = C5784d9.c;
            N8.a((View) m8, d7.d);
            Object obj = d7.u;
            if (obj instanceof Bitmap) {
                m8.setPosterImage((Bitmap) obj);
            }
            m8.getProgressBar().setVisibility(0);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (view instanceof M8) {
            M8 m8 = (M8) view;
            m8.getProgressBar().setVisibility(8);
            m8.setPosterImage((Bitmap) null);
            m8.getVideoView().f();
            super.a(view);
        }
    }
}
