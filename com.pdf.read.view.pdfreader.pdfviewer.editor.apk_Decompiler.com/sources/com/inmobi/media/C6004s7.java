package com.inmobi.media;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.s7  reason: case insensitive filesystem */
public final class C6004s7 extends C5741ab {
    public final /* synthetic */ C6018t7 a;

    public C6004s7(C6018t7 t7Var) {
        this.a = t7Var;
    }

    public final void a(HashMap hashMap) {
        C8255OooO0o0.OooOOO0(hashMap, "params");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.a();
        }
    }

    public final void c() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.c();
        }
    }

    public final void d(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.b();
        }
    }

    public final void e(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.d();
        }
    }

    public final void a() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.g();
        }
    }

    public final void d() {
        O0 o0;
        C6018t7 t7Var = this.a;
        if (t7Var.a == 0 && (o0 = t7Var.w) != null) {
            o0.e();
        }
    }

    public final void a(C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(rcVar, "telemetryOnAdImpression");
        O0 o0 = this.a.w;
        if (o0 != null) {
            rcVar.e = "nativeBeacon";
            if (o0.a.Z()) {
                rcVar.b();
            } else {
                o0.a.D.a(rcVar);
            }
        }
    }

    public final void a(String str) {
        C8255OooO0o0.OooOOO0(str, "log");
        O0 o0 = this.a.w;
        if (o0 != null) {
            C5810f5 f5Var = o0.a.j;
            if (f5Var != null) {
                String e = Q0.e();
                C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
                ((C5825g5) f5Var).a(e, "onImraidLog");
            }
            if (!o0.a.Z()) {
                E0 e0 = (E0) o0.f4395b.get();
                if (e0 != null) {
                    e0.a(str);
                    return;
                }
                C5810f5 f5Var2 = o0.a.j;
                if (f5Var2 != null) {
                    String e2 = Q0.e();
                    C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                    ((C5825g5) f5Var2).b(e2, "listener is null");
                }
            }
        }
    }
}
