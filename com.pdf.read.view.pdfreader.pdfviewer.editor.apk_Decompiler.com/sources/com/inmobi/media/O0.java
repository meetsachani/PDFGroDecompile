package com.inmobi.media;

import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0oo0OOO.C6532OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class O0 {
    public final /* synthetic */ Q0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WeakReference f4395b;

    public O0(Q0 q0, WeakReference weakReference) {
        this.a = q0;
        this.f4395b = weakReference;
    }

    public static final void b(Q0 q0, WeakReference weakReference) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(weakReference, "$listenerWeakReference");
        C5810f5 f5Var = q0.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).a(e, "callback- onAdDisplayed");
        }
        q0.b((E0) weakReference.get());
    }

    public final void a() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            StringBuilder a2 = C5871j6.a(e, "<get-TAG>(...)", "Ad interaction for placement id: ");
            a2.append(this.a.I());
            ((C5825g5) f5Var).a(e, a2.toString());
        }
        if (this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.f4395b.get();
        if (e0 != null) {
            C5810f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var3).a(e3, "callback - onAdInteraction");
            }
            e0.a((Map) new HashMap());
            return;
        }
        C5810f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String e4 = Q0.e();
            C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
            ((C5825g5) f5Var4).b(e4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void c() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).a(e, "onAdDisplayFailed native interaction callback");
        }
        if (this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "callback onAdDisplayFailed failed. already destroyed.");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.f4395b.get();
        if (e0 != null) {
            C5810f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var3).a(e3, "callback - onAdShowFailed");
            }
            this.a.a(e0, 91);
            return;
        }
        C5810f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String e4 = Q0.e();
            C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
            ((C5825g5) f5Var4).b(e4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void d() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "onAdDisplay ");
        }
        this.a.b((byte) 4);
        if (this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "onAdDisplay callback failed. adunit destroyed.");
                return;
            }
            return;
        }
        Handler D = this.a.D();
        if (D != null) {
            D.post(new C6532OooOOO0(this.a, this.f4395b, 0));
        }
    }

    public final void e() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "onAdFullScreenWillDisplay");
        }
        if (this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).a(e2, "onAdFullScreenWillDisplay callback failed. adunit destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.f4395b.get();
        if (e0 != null) {
            C5810f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var3).a(e3, "callback - onAdScreenWillDisplay");
            }
            e0.e();
            return;
        }
        C5810f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String e4 = Q0.e();
            C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
            ((C5825g5) f5Var4).b(e4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void f() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            StringBuilder a2 = C5871j6.a(e, "<get-TAG>(...)", "Successfully impressed ad for placement id: ");
            a2.append(this.a.I());
            ((C5825g5) f5Var).a(e, a2.toString());
        }
        if (this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.f4395b.get();
        if (e0 != null) {
            C5810f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var3).a(e3, "callback - onAdImpressed");
            }
            e0.c();
            return;
        }
        C5810f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String e4 = Q0.e();
            C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
            ((C5825g5) f5Var4).b(e4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void g() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).a(e, "onUserLeftApplication");
        }
        if (!this.a.Z()) {
            E0 e0 = (E0) this.f4395b.get();
            if (e0 != null) {
                e0.h();
                return;
            }
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
            }
        }
    }

    public final void h() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).a(e, "onUserSkippedMedia");
        }
        if (!this.a.Z()) {
            E0 e0 = (E0) this.f4395b.get();
            if (e0 != null) {
                e0.i();
                return;
            }
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
            }
        }
    }

    public final void b() {
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).a(e, "onAdDismissed");
        }
        if (!this.a.Z()) {
            C5810f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("InMobi", "Ad dismissed for placement id: " + this.a.I());
            }
            Handler D = this.a.D();
            if (D != null) {
                D.post(new C6532OooOOO0(this.a, this.f4395b, 1));
            }
        }
    }

    public static final void a(Q0 q0, WeakReference weakReference) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(weakReference, "$listenerWeakReference");
        q0.a((E0) weakReference.get());
    }
}
