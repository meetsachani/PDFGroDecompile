package com.applovin.impl;

import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.lang.ref.WeakReference;

public class w5 extends w4 {
    private final WeakReference g;
    private final Object h;

    public w5(g4 g4Var, Object obj, String str, k kVar) {
        super(str, kVar);
        this.g = new WeakReference(g4Var);
        this.h = obj;
    }

    public static void a(long j, g4 g4Var, Object obj, String str, k kVar) {
        if (j > 0) {
            kVar.q0().a((w4) new w5(g4Var, obj, str, kVar), r5.b.TIMEOUT, j);
        }
    }

    public void run() {
        g4 g4Var = (g4) this.g.get();
        if (g4Var != null && !g4Var.c()) {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                String str = this.f3570b;
                O.d(str, "Attempting to timeout pending task " + g4Var.b() + " with " + this.h);
            }
            g4Var.a(this.h);
        }
    }
}
