package com.applovin.impl;

import com.applovin.impl.b7;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;
import java.util.Set;

class y5 extends w4 {
    private final f7 g;
    private final AppLovinAdLoadListener h;

    public y5(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        super("TaskRenderVastAd", kVar);
        this.h = appLovinAdLoadListener;
        this.g = f7Var;
    }

    public void run() {
        if (o.a()) {
            this.c.a(this.f3570b, "Rendering VAST ad...");
        }
        int size = this.g.a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String str = "";
        k7 k7Var = null;
        o7 o7Var = null;
        e7 e7Var = null;
        d7 d7Var = null;
        String str2 = str;
        for (c8 c8Var : this.g.a()) {
            c8 b2 = c8Var.b(n7.b(c8Var) ? "Wrapper" : "InLine");
            if (b2 != null) {
                c8 b3 = b2.b("AdSystem");
                if (b3 != null) {
                    k7Var = k7.a(b3, k7Var, this.a);
                }
                str = n7.a(b2, "AdTitle", str);
                str2 = n7.a(b2, "Description", str2);
                n7.a(b2.a("Impression"), (Set) hashSet, this.g, this.a);
                c8 c = b2.c("ViewableImpression");
                if (c != null) {
                    n7.a(c.a("Viewable"), (Set) hashSet, this.g, this.a);
                }
                c8 b4 = b2.b("AdVerifications");
                if (b4 != null) {
                    d7Var = d7.a(b4, d7Var, this.g, this.a);
                }
                n7.a(b2.a("Error"), (Set) hashSet2, this.g, this.a);
                c8 c2 = b2.c("Creatives");
                if (c2 != null) {
                    for (c8 c8Var2 : c2.b()) {
                        c8 c3 = c8Var2.c("Linear");
                        if (c3 != null) {
                            o7Var = o7.a(c3, o7Var, this.g, this.a);
                        } else {
                            c8 b5 = c8Var2.b("CompanionAds");
                            if (b5 != null) {
                                c8 b6 = b5.b("Companion");
                                if (b6 != null) {
                                    e7Var = e7.a(b6, e7Var, this.g, this.a);
                                }
                            } else if (o.a()) {
                                this.c.b(this.f3570b, "Received and will skip rendering for an unidentified creative: " + c8Var2);
                            }
                        }
                    }
                }
            } else if (o.a()) {
                this.c.b(this.f3570b, "Did not find wrapper or inline response for node: " + c8Var);
            }
        }
        b7 a = new b7.b().a(this.a).a(this.g.b()).b(this.g.e()).a(this.g.c()).b(str).a(str2).a(k7Var).a(o7Var).a(e7Var).a(d7Var).b((Set) hashSet).a(d7Var).a((Set) hashSet2).a();
        g7 c4 = n7.c(a);
        if (c4 == null) {
            if (o.a()) {
                this.c.a(this.f3570b, "Finished rendering VAST ad: " + a);
            }
            a.getAdEventTracker().e();
            this.a.q0().a((w4) new b5(a, this.a, this.h), r5.b.CACHING);
            return;
        }
        n7.a(this.g, this.h, c4, -6, this.a);
    }
}
