package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.adview.g;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3391OooOo0;

public class s1 extends r1 {
    private final t1 N = new t1(this.a, this.d, this.f3454b);
    private c0 O;
    private long P;
    private final AtomicBoolean Q = new AtomicBoolean();

    public s1(b bVar, Activity activity, Map map, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
    }

    private long D() {
        b bVar = this.a;
        if (!(bVar instanceof a)) {
            return 0;
        }
        float p1 = ((a) bVar).p1();
        if (p1 <= 0.0f) {
            p1 = (float) this.a.s();
        }
        return (long) ((((double) this.a.I()) / 100.0d) * ((double) a7.c(p1)));
    }

    private int E() {
        c0 c0Var;
        int i = 100;
        if (i()) {
            if (!F() && (c0Var = this.O) != null) {
                i = (int) Math.min(100.0d, (((double) (this.P - c0Var.b())) / ((double) this.P)) * 100.0d);
            }
            if (o.a()) {
                o oVar = this.c;
                oVar.a("AppLovinFullscreenActivity", "Ad engaged at " + i + "%");
            }
        }
        return i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.Q.set(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() {
        this.q = SystemClock.elapsedRealtime();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        ArrayList arrayList = new ArrayList();
        g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.a.getAdEventTracker().b((View) this.i, (List) arrayList);
    }

    public void B() {
        this.N.a(this.l);
        this.q = SystemClock.elapsedRealtime();
        this.Q.set(true);
    }

    public boolean F() {
        if ((!this.K || !this.a.j1()) && i()) {
            return this.Q.get();
        }
        return true;
    }

    public void J() {
        long j;
        long j2 = 0;
        if (this.a.Y() >= 0 || this.a.Z() >= 0) {
            if (this.a.Y() >= 0) {
                j = this.a.Y();
            } else {
                if (this.a.f1()) {
                    int p1 = (int) ((a) this.a).p1();
                    if (p1 > 0) {
                        j2 = TimeUnit.SECONDS.toMillis((long) p1);
                    } else {
                        int s = (int) this.a.s();
                        if (s > 0) {
                            j2 = TimeUnit.SECONDS.toMillis((long) s);
                        }
                    }
                }
                j = (long) ((((double) this.a.Z()) / 100.0d) * ((double) j2));
            }
            c(j);
        }
    }

    public void a() {
    }

    public void b() {
    }

    public void f() {
        super.f();
        B();
    }

    public void g() {
        super.g();
        B();
    }

    public void n() {
        super.a(E(), false, F(), -2);
    }

    public void w() {
    }

    public void x() {
        a((ViewGroup) null);
    }

    public void y() {
        super.y();
        this.Q.set(true);
    }

    public void a(ViewGroup viewGroup) {
        this.N.a(this.k, this.j, this.i, viewGroup);
        if (!a(false)) {
            com.applovin.impl.adview.k kVar = this.j;
            if (kVar != null) {
                kVar.b();
            }
            this.i.renderAd(this.a);
            a("javascript:al_onPoststitialShow();", (long) this.a.H());
            if (i()) {
                long D = D();
                this.P = D;
                if (D > 0) {
                    if (o.a()) {
                        this.c.a("AppLovinFullscreenActivity", C2371HISPj7KHQ7.OooO0o(new StringBuilder("Scheduling timer for ad fully watched in "), this.P, "ms..."));
                    }
                    this.O = c0.a(this.P, this.f3454b, new C3391OooOo0(this, 0));
                }
            }
            if (this.k != null) {
                if (this.a.s() >= 0) {
                    a(this.k, this.a.s(), (Runnable) new C3391OooOo0(this, 1));
                } else {
                    this.k.setVisibility(0);
                }
            }
            J();
            this.f3454b.q0().a((w4) new f6(this.f3454b, "updateMainViewOM", new C3391OooOo0(this, 2)), r5.b.OTHER, TimeUnit.SECONDS.toMillis(1));
            q();
            super.c(a7.e(this.f3454b));
        }
    }

    public void b(long j) {
    }

    public void a(String str) {
        if (!((Boolean) this.f3454b.a(l4.l6)).booleanValue()) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        c0 c0Var = this.O;
        if (c0Var != null) {
            c0Var.a();
            this.O = null;
        }
        super.a(str);
    }
}
