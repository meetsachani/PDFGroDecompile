package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.WeakHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class M4 {
    public final WeakHashMap a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakHashMap f4383b;
    public final yd c;
    public final String d = "M4";
    public final Handler e;
    public final L4 f;
    public final long g;
    public final J4 h;

    public M4(AdConfig.ViewabilityConfig viewabilityConfig, yd ydVar, J4 j4) {
        C8255OooO0o0.OooOOO0(viewabilityConfig, "viewabilityConfig");
        C8255OooO0o0.OooOOO0(ydVar, "visibilityTracker");
        C8255OooO0o0.OooOOO0(j4, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.f4383b = weakHashMap2;
        this.c = ydVar;
        this.g = (long) viewabilityConfig.getImpressionPollIntervalMillis();
        I4 i4 = new I4(this);
        C5810f5 f5Var = ydVar.e;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        ydVar.j = i4;
        this.e = handler;
        this.f = new L4(this);
        this.h = j4;
    }

    public final void a(View view, Object obj, int i, int i2) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(obj, "token");
        K4 k4 = (K4) this.a.get(view);
        if (!C8255OooO0o0.OooO0o(k4 != null ? k4.a : null, obj)) {
            a(view);
            this.a.put(view, new K4(obj, i, i2));
            this.c.a(view, obj, i);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.a.remove(view);
        this.f4383b.remove(view);
        this.c.a(view);
    }
}
