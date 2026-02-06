package com.inmobi.media;

import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class C4 {
    public static final C6099z4 k = new C6099z4();
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4337b;
    public final int c;
    public final int d;
    public final int e;
    public final C5810f5 f;
    public M4 g;
    public F4 h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final A4 j = new A4(this);

    public C4(byte b2, String str, int i2, int i3, int i4, C5810f5 f5Var) {
        this.a = b2;
        this.f4337b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f5Var;
    }

    public final void a(View view) {
        M4 m4;
        C8255OooO0o0.OooOOO0(view, "view");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("HtmlAdTracker", "stopTrackingForImpression");
        }
        if (!C8255OooO0o0.OooO0o(this.f4337b, "video") && !C8255OooO0o0.OooO0o(this.f4337b, MimeTypes.BASE_TYPE_AUDIO) && (m4 = this.g) != null) {
            m4.a.remove(view);
            m4.f4383b.remove(view);
            m4.c.a(view);
            if (m4.a.isEmpty()) {
                C5810f5 f5Var2 = this.f;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("HtmlAdTracker", "Impression tracker is free, removing it");
                }
                M4 m42 = this.g;
                if (m42 != null) {
                    m42.a.clear();
                    m42.f4383b.clear();
                    m42.c.a();
                    m42.e.removeMessages(0);
                    m42.c.b();
                }
                this.g = null;
            }
        }
    }

    public final void b(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("HtmlAdTracker", "stopTrackingForVisibility");
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.a(view);
            if (f4.a.isEmpty()) {
                C5810f5 f5Var2 = this.f;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("HtmlAdTracker", "Visibility tracker is free, removing it");
                }
                F4 f42 = this.h;
                if (f42 != null) {
                    f42.b();
                }
                this.h = null;
            }
        }
        this.i.remove(view);
    }

    public final void b() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("HtmlAdTracker", "onActivityStopped");
        }
        M4 m4 = this.g;
        if (m4 != null) {
            C8255OooO0o0.OooOO0o(m4.d, "TAG");
            m4.c.a();
            m4.e.removeCallbacksAndMessages((Object) null);
            m4.f4383b.clear();
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.e();
        }
    }

    public final void a() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("HtmlAdTracker", "onActivityStarted");
        }
        M4 m4 = this.g;
        if (m4 != null) {
            C8255OooO0o0.OooOO0o(m4.d, "TAG");
            for (Map.Entry entry : m4.a.entrySet()) {
                K4 k4 = (K4) entry.getValue();
                m4.c.a((View) entry.getKey(), k4.a, k4.f4372b);
            }
            if (!m4.e.hasMessages(0)) {
                m4.e.postDelayed(m4.f, m4.g);
            }
            m4.c.f();
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.f();
        }
    }
}
