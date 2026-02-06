package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.z7  reason: case insensitive filesystem */
public final class C6102z7 {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4598b;
    public final String c = "z7";
    public final WeakHashMap d = new WeakHashMap();
    public final WeakHashMap e = new WeakHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final C6060w7 g = new C6060w7();
    public final C6088y7 h = new C6088y7(this);
    public final C6074x7 i = new C6074x7();

    public C6102z7(byte b2, C5810f5 f5Var) {
        this.a = b2;
        this.f4598b = f5Var;
    }

    public final void a(Context context, View view, C6018t7 t7Var, AdConfig.ViewabilityConfig viewabilityConfig) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(t7Var, "token");
        C8255OooO0o0.OooOOO0(viewabilityConfig, "viewabilityConfig");
        M4 m4 = (M4) this.d.get(context);
        if (m4 == null) {
            if (context instanceof Activity) {
                m4 = new M4(viewabilityConfig, new C6056w3(this.i, (Activity) context, this.f4598b), this.g);
            } else {
                m4 = new M4(viewabilityConfig, new T9(this.i, viewabilityConfig, (byte) 1, this.f4598b), this.g);
            }
            this.d.put(context, m4);
        }
        byte b2 = this.a;
        if (b2 == 0) {
            m4.a(view, t7Var, viewabilityConfig.getVideoImpressionMinPercentageViewed(), viewabilityConfig.getVideoImpressionMinTimeViewed());
        } else if (b2 == 1) {
            m4.a(view, t7Var, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        } else {
            m4.a(view, t7Var, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        }
    }

    public final void a(Context context, C6018t7 t7Var) {
        View view;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(t7Var, "token");
        M4 m4 = (M4) this.d.get(context);
        if (m4 != null) {
            Iterator it2 = m4.a.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    view = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (C8255OooO0o0.OooO0o(((K4) entry.getValue()).a, t7Var)) {
                    view = (View) entry.getKey();
                    break;
                }
            }
            if (view != null) {
                m4.a.remove(view);
                m4.f4383b.remove(view);
                m4.c.a(view);
            }
            if (m4.a.isEmpty()) {
                C5810f5 f5Var = this.f4598b;
                if (f5Var != null) {
                    String str = this.c;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).a(str, "Impression tracker is free, removing it");
                }
                M4 m42 = (M4) this.d.remove(context);
                if (m42 != null) {
                    m42.a.clear();
                    m42.f4383b.clear();
                    m42.c.a();
                    m42.e.removeMessages(0);
                    m42.c.b();
                }
                if (context instanceof Activity) {
                    this.d.isEmpty();
                }
            }
        }
    }

    public final void a(Context context, View view, C6018t7 t7Var) {
        View view2;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(t7Var, "token");
        yd ydVar = (yd) this.e.get(context);
        if (ydVar != null) {
            Iterator it2 = ydVar.a.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    view2 = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (C8255OooO0o0.OooO0o(((vd) entry.getValue()).d, t7Var)) {
                    view2 = (View) entry.getKey();
                    break;
                }
            }
            if (view2 != null) {
                ydVar.a(view2);
            }
            if (ydVar.a.isEmpty()) {
                C5810f5 f5Var = this.f4598b;
                if (f5Var != null) {
                    String str = this.c;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).a(str, "Impression tracker is free, removing it");
                }
                yd ydVar2 = (yd) this.e.remove(context);
                if (ydVar2 != null) {
                    ydVar2.b();
                }
                if (context instanceof Activity) {
                    this.e.isEmpty();
                }
            }
        }
        this.f.remove(view);
    }

    public final void a(Context context, View view, C6018t7 t7Var, rd rdVar, AdConfig.ViewabilityConfig viewabilityConfig) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(t7Var, "token");
        C8255OooO0o0.OooOOO0(rdVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(viewabilityConfig, "config");
        yd ydVar = (yd) this.e.get(context);
        if (ydVar == null) {
            if (context instanceof Activity) {
                ydVar = new C6056w3(this.i, (Activity) context, this.f4598b);
            } else {
                ydVar = new T9(this.i, viewabilityConfig, (byte) 1, this.f4598b);
            }
            C6088y7 y7Var = this.h;
            C5810f5 f5Var = ydVar.e;
            if (f5Var != null) {
                ((C5825g5) f5Var).c("VisibilityTracker", "setVisibilityTrackerListener logger");
            }
            ydVar.j = y7Var;
            this.e.put(context, ydVar);
        }
        this.f.put(view, rdVar);
        byte b2 = this.a;
        if (b2 == 0) {
            ydVar.a(view, t7Var, viewabilityConfig.getVideoMinPercentagePlay());
        } else if (b2 == 1) {
            ydVar.a(view, t7Var, viewabilityConfig.getDisplayMinPercentageAnimate());
        } else {
            ydVar.a(view, t7Var, viewabilityConfig.getDisplayMinPercentageAnimate());
        }
    }
}
