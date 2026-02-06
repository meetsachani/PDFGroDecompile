package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.ironsource.ko;

class d6 extends w4 {
    /* access modifiers changed from: private */
    public final f7 g;
    /* access modifiers changed from: private */
    public final AppLovinAdLoadListener h;

    public d6(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        super("TaskResolveVastWrapper", kVar);
        this.h = appLovinAdLoadListener;
        this.g = f7Var;
    }

    public void run() {
        String a2 = n7.a(this.g);
        if (StringUtils.isValidString(a2)) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Resolving VAST ad with depth " + this.g.d() + " at " + a2);
            }
            try {
                this.a.q0().a((w4) new a(com.applovin.impl.sdk.network.a.a(this.a).b(a2).c(ko.a).a((Object) c8.f).a(((Integer) this.a.a(l4.v4)).intValue()).c(((Integer) this.a.a(l4.w4)).intValue()).a(false).a(), this.a));
            } catch (Throwable th) {
                if (o.a()) {
                    this.c.a(this.f3570b, "Unable to resolve VAST wrapper", th);
                }
                a(-1);
            }
        } else {
            if (o.a()) {
                this.c.b(this.f3570b, "Resolving VAST failed. Could not find resolution URL");
            }
            a(-1);
        }
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
        }

        public void a(String str, c8 c8Var, int i) {
            this.a.q0().a((w4) v5.a(c8Var, d6.this.g, d6.this.h, d6.this.a));
        }

        public void a(String str, int i, String str2, c8 c8Var) {
            if (o.a()) {
                o oVar = this.c;
                String str3 = this.f3570b;
                oVar.b(str3, "Unable to resolve VAST wrapper. Server returned " + i);
            }
            d6.this.a(i);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i) {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.b(str, "Failed to resolve VAST wrapper due to error code " + i);
        }
        if (i == -1009) {
            AppLovinAdLoadListener appLovinAdLoadListener = this.h;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(i);
                return;
            }
            return;
        }
        n7.a(this.g, this.h, i == -1001 ? g7.TIMED_OUT : g7.GENERAL_WRAPPER_ERROR, i, this.a);
    }
}
