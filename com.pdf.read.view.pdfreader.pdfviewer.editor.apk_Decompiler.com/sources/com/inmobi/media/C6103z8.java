package com.inmobi.media;

import java.util.HashMap;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.z8  reason: case insensitive filesystem */
public final class C6103z8 implements C6052w {
    public final /* synthetic */ A8 a;

    public C6103z8(A8 a8) {
        this.a = a8;
    }

    public final void a() {
        C8255OooO0o0.OooOO0o(this.a.X, "access$getTAG$p(...)");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.c();
        }
    }

    public final void b(Object obj) {
        C5923md viewableAd;
        C8255OooO0o0.OooOO0o(this.a.X, "access$getTAG$p(...)");
        C8 c8 = obj instanceof C8 ? (C8) obj : null;
        if (c8 != null) {
            HashMap hashMap = c8.t;
            Boolean bool = Boolean.FALSE;
            hashMap.put("didRequestFullScreen", bool);
            hashMap.put("isFullScreen", bool);
            c8.w = null;
            HashMap hashMap2 = c8.t;
            hashMap2.put("didRequestFullScreen", bool);
            hashMap2.put("isFullScreen", bool);
            c8.w = null;
        }
        A8 a8 = this.a;
        if (a8.a == 0) {
            C5923md viewableAd2 = a8.getViewableAd();
            if (viewableAd2 != null) {
                viewableAd2.a((byte) 2);
            }
            C6018t7 t7Var = this.a.v;
            if (!(t7Var == null || (viewableAd = t7Var.getViewableAd()) == null)) {
                viewableAd.a((byte) 16);
            }
            if (c8 != null) {
                c8.a("exitFullscreen", this.a.j(c8), (C5902l7) null, this.a.W);
            }
        } else {
            C5923md viewableAd3 = a8.getViewableAd();
            if (viewableAd3 != null) {
                viewableAd3.a((byte) 3);
            }
        }
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.b();
        }
        C5810f5 f5Var = this.a.W;
        if (f5Var != null) {
            ((C5825g5) f5Var).a();
        }
    }

    public final void a(Object obj) {
        if (this.a.f() != null) {
            C8 c8 = obj instanceof C8 ? (C8) obj : null;
            C8255OooO0o0.OooOO0o(this.a.X, "access$getTAG$p(...)");
            if (c8 != null) {
                HashMap hashMap = c8.t;
                Boolean bool = Boolean.TRUE;
                hashMap.put("didRequestFullScreen", bool);
                hashMap.put("isFullScreen", bool);
                hashMap.put("shouldAutoPlay", bool);
                D7 d7 = c8.w;
                if (d7 != null) {
                    HashMap hashMap2 = d7.t;
                    hashMap2.put("didRequestFullScreen", bool);
                    hashMap2.put("isFullScreen", bool);
                    hashMap2.put("shouldAutoPlay", bool);
                }
            }
            A8 a8 = this.a;
            if (a8.a == 0) {
                C5923md viewableAd = a8.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a((byte) 1);
                }
                if (c8 != null) {
                    c8.a(C7804OooO0Oo.TEMPLATE_TYPE_FULLSCREEN, this.a.j(c8), (C5902l7) null, this.a.W);
                }
            }
            O0 o0 = this.a.w;
            if (o0 != null) {
                o0.d();
            }
        }
    }
}
