package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.LinkedList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class R8 {
    public final LinkedList a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public int f4417b;
    public int c;
    public final /* synthetic */ C5784d9 d;

    public R8(C5784d9 d9Var) {
        this.d = d9Var;
    }

    public abstract View a(Context context);

    public void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        HashMap hashMap = C5784d9.c;
        N8.a(view);
        view.setOnClickListener((View.OnClickListener) null);
        this.a.add(view);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        this.d.a++;
    }

    public final String toString() {
        return "Size:" + this.a.size() + " Miss Count:" + this.f4417b + " Hit Count:" + this.c;
    }

    public void a(View view, D7 d7, AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        view.setVisibility(d7.v);
        view.setOnClickListener((View.OnClickListener) null);
    }
}
