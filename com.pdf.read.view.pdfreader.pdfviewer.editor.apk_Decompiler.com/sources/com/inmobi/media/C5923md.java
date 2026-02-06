package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.md  reason: case insensitive filesystem */
public abstract class C5923md {
    public final C6066x a;

    /* renamed from: b  reason: collision with root package name */
    public X7 f4537b;
    public WeakReference c;
    public final AdConfig d;

    public C5923md(C6066x xVar) {
        C8255OooO0o0.OooOOO0(xVar, "container");
        this.a = xVar;
        this.d = xVar.getAdConfig();
    }

    public abstract View a(View view, ViewGroup viewGroup, boolean z);

    public void a() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public abstract void a(byte b2);

    public abstract void a(Context context, byte b2);

    public abstract void a(View view);

    public abstract void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose);

    public abstract void a(HashMap hashMap);

    public View b() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public X7 c() {
        return this.f4537b;
    }

    public View d() {
        return null;
    }

    public abstract void e();
}
