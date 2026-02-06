package com.inmobi.media;

import android.app.Activity;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class F extends Lambda implements Function0 {
    public final /* synthetic */ I a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F(I i) {
        super(0);
        this.a = i;
    }

    public final void a() {
        I i = this.a;
        i.getClass();
        E3 e3 = E3.a;
        if (!e3.A()) {
            C5810f5 f5Var = i.d;
            if (f5Var != null) {
                ((C5825g5) f5Var).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        } else {
            Ya ya = i.a;
            H h = i.l;
            C5810f5 f5Var2 = i.d;
            C8255OooO0o0.OooOOO0(ya, "view");
            C8255OooO0o0.OooOOO0(h, "windowInsetListener");
            Pd pd = new Pd((Activity) null, h, f5Var2);
            if (e3.F()) {
                pd.c = ya;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("WindowInsetsHandler", "startListeningToInsets");
                }
                WeakHashMap weakHashMap = Pd.g;
                Object obj = weakHashMap.get(ya);
                if (obj == null) {
                    obj = new Ld(ya);
                    weakHashMap.put(ya, obj);
                }
                ((Ld) obj).a.add(pd);
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("WindowInsetsHandler_INSTANCE", pd + " created - " + weakHashMap.size());
                }
            } else if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
            }
            i.k = pd;
        }
        I i2 = this.a;
        i2.j = i2.h.scheduleWithFixedDelay(new C4299cWbN6pumKk(i2, 29), 0, i2.f4362b, TimeUnit.MILLISECONDS);
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }

    public static final void a(I i) {
        C5810f5 f5Var;
        C8255OooO0o0.OooOOO0(i, "this$0");
        Throwable r0 = Result.m4394exceptionOrNullimpl(C6097z2.a(new E(i)));
        if (r0 != null && (f5Var = i.d) != null) {
            ((C5825g5) f5Var).b("AdExposureTracker", OooOOO0.OooO0o0(r0, new StringBuilder("Error calculating exposure metrics - ")));
        }
    }
}
