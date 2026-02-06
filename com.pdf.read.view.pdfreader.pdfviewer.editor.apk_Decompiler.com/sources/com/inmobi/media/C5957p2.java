package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.p2  reason: case insensitive filesystem */
public final class C5957p2 {
    public final C5972q2 a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4551b;

    public C5957p2(C5972q2 q2Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(q2Var, "mEventHandler");
        this.a = q2Var;
        this.f4551b = f5Var;
    }

    public final void a(C5852i2 i2Var) {
        HashMap hashMap;
        C8255OooO0o0.OooOOO0(i2Var, "click");
        try {
            C5810f5 f5Var = this.f4551b;
            if (f5Var != null) {
                String f = C6027u2.f();
                C8255OooO0o0.OooOO0o(f, "access$getTAG$p(...)");
                ((C5825g5) f5Var).c(f, "ping - " + i2Var.a);
            }
            C5904l9 l9Var = new C5904l9(i2Var.f4511b, this.f4551b);
            HashMap a2 = C6027u2.a(C6027u2.a, i2Var);
            if (!a2.isEmpty()) {
                l9Var.i.putAll(a2);
            }
            l9Var.x = false;
            l9Var.t = false;
            l9Var.u = false;
            Map map = i2Var.c;
            if (!(map == null || (hashMap = l9Var.j) == null)) {
                hashMap.putAll(map);
            }
            l9Var.r = i2Var.d;
            AdConfig.ImaiConfig c = C6027u2.g;
            if (c != null) {
                l9Var.p = c.getPingTimeout() * 1000;
                l9Var.q = c.getPingTimeout() * 1000;
            }
            C5919m9 b2 = l9Var.b();
            if (b2.b()) {
                C5859i9 i9Var = b2.c;
                C5764c4 c4Var = i9Var != null ? i9Var.a : C5764c4.e;
                if (C5764c4.k == c4Var) {
                    this.a.a(i2Var);
                } else if (i2Var.d || !(C5764c4.u == c4Var || C5764c4.w == c4Var)) {
                    if (C5964p9.a) {
                        if (c4Var != C5764c4.q && c4Var != C5764c4.p && c4Var != C5764c4.o && c4Var != C5764c4.n) {
                            if (c4Var == C5764c4.r) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    this.a.a(i2Var, c4Var);
                } else {
                    this.a.a(i2Var);
                }
            } else {
                this.a.a(i2Var);
            }
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
            C5972q2 q2Var = this.a;
            C5764c4 c4Var2 = C5764c4.e;
            C8255OooO0o0.OooOOO0(c4Var2, IronSourceConstants.EVENTS_ERROR_CODE);
            q2Var.a(i2Var, c4Var2);
        }
    }
}
