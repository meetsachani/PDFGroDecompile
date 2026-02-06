package com.applovin.impl.sdk;

import com.applovin.impl.l4;
import com.applovin.impl.o1;
import com.applovin.impl.sdk.a;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public class b {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference f3495b;
    private final WeakReference c;
    private t6 d;

    private b(o1 o1Var, a.C0016a aVar, k kVar) {
        this.f3495b = new WeakReference(o1Var);
        this.c = new WeakReference(aVar);
        this.a = kVar;
    }

    public static b a(o1 o1Var, a.C0016a aVar, k kVar) {
        b bVar = new b(o1Var, aVar, kVar);
        bVar.a(o1Var.getTimeToLiveMillis());
        return bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public o1 b() {
        return (o1) this.f3495b.get();
    }

    public void d() {
        a();
        o1 b2 = b();
        if (b2 != null) {
            b2.setExpired();
            a.C0016a aVar = (a.C0016a) this.c.get();
            if (aVar != null) {
                aVar.onAdExpired(b2);
            }
        }
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(l4.X0)).booleanValue() || !this.a.m0().isApplicationPaused()) {
            this.d = t6.a(j, this.a, new C3381OooO0Oo(this, 14));
        }
    }

    public void a() {
        t6 t6Var = this.d;
        if (t6Var != null) {
            t6Var.a();
            this.d = null;
        }
    }
}
