package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.a7;
import com.applovin.impl.b;
import com.applovin.impl.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.t2;

public class a extends b {
    private final c a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3376b;
    private final String c;
    private C0011a d;
    private t2 e;
    private String f;

    /* renamed from: com.applovin.impl.mediation.a$a  reason: collision with other inner class name */
    public interface C0011a {
        void a(t2 t2Var);
    }

    public a(k kVar) {
        this.f3376b = kVar.O();
        this.a = kVar.e();
        this.c = a7.a(k.o(), "AdActivityObserver", kVar);
    }

    public void a(t2 t2Var, C0011a aVar) {
        if (o.a()) {
            o oVar = this.f3376b;
            oVar.a("AdActivityObserver", "Starting for ad " + t2Var.getAdUnitId() + "...");
        }
        a();
        this.d = aVar;
        this.e = t2Var;
        this.a.a(this);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.c) && this.e.p0()) {
            if (o.a()) {
                this.f3376b.a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.d != null) {
                if (o.a()) {
                    this.f3376b.a("AdActivityObserver", "Invoking callback...");
                }
                this.d.a(this.e);
            }
            a();
        } else if (this.f == null) {
            this.f = activity.getClass().getName();
            if (o.a()) {
                o oVar = this.f3376b;
                oVar.a("AdActivityObserver", "Started tracking ad Activity: " + this.f);
            }
        }
    }

    public void onActivityDestroyed(Activity activity) {
        if (activity.getClass().getName().equals(this.f)) {
            if (o.a()) {
                o oVar = this.f3376b;
                oVar.a("AdActivityObserver", "Ad Activity destroyed: " + this.f);
            }
            if (this.d != null) {
                if (o.a()) {
                    this.f3376b.a("AdActivityObserver", "Invoking callback...");
                }
                this.d.a(this.e);
            }
            a();
        }
    }

    public void a() {
        if (o.a()) {
            this.f3376b.a("AdActivityObserver", "Cancelling...");
        }
        this.a.b(this);
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
