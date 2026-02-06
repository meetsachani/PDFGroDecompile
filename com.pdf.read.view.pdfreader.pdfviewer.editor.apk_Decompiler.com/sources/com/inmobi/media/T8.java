package com.inmobi.media;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class T8 extends R8 {
    public final /* synthetic */ C5784d9 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public T8(C5784d9 d9Var) {
        super(d9Var);
        this.e = d9Var;
    }

    public final View a(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new Button(context.getApplicationContext());
    }

    public final void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        super.a(view, d7, adConfig);
        if (view instanceof Button) {
            C5784d9.a(this.e, (Button) view, d7);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (view instanceof Button) {
            HashMap hashMap = C5784d9.c;
            TextView textView = (TextView) view;
            textView.setTypeface(Typeface.DEFAULT, 0);
            textView.setPaintFlags(textView.getPaintFlags() & -17);
            textView.setPaintFlags(textView.getPaintFlags() & -9);
            super.a(view);
        }
    }
}
