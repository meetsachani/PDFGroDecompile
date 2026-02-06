package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class a5 extends z4 {
    private final a l;
    private boolean m;
    private boolean n;

    public a5(a aVar, k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", aVar, kVar, appLovinAdLoadListener);
        this.l = aVar;
    }

    private String d(String str) {
        if (a7.h(k.o())) {
            str = a7.c(str);
        }
        if (!this.l.isOpenMeasurementEnabled()) {
            return str;
        }
        return this.a.d0().a(str, a2.a((AppLovinAdImpl) this.g));
    }

    private void l() {
        if (o.a()) {
            this.c.a(this.f3570b, "Caching non-optional HTML resources...");
        }
        this.l.d(d(a(this.l.o1(), this.l.c0(), (b) this.l)));
        this.l.b(true);
        a((b) this.l);
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Finish caching non-optional HTML resources for ad #" + this.l.getAdIdNumber());
        }
        o oVar2 = this.c;
        String str2 = this.f3570b;
        oVar2.f(str2, "Ad HTML updated to reference locally cached non-optional resources = " + this.l.o1());
    }

    private void m() {
        Uri c;
        if (!k() && (c = c(this.l.s1())) != null) {
            this.l.u1();
            this.l.d(c);
        }
    }

    private void n() {
        List<String> R = this.l.R();
        if (!CollectionUtils.isEmpty(R)) {
            if (o.a()) {
                this.c.a(this.f3570b, "Caching optional HTML resources...");
            }
            String o1 = this.l.o1();
            for (String str : R) {
                if (o.a()) {
                    C3038OoooO.OooOOO0("Caching optional resource: ", str, this.c, this.f3570b);
                }
                int a = this.a.H().a(str, this.g);
                Map a2 = a2.a((AppLovinAdImpl) this.g);
                String a3 = this.a.H().a(k.o(), str, this.l.getCachePrefix(), this.l.c0(), true, true, a, this.l.i0(), a2);
                if (StringUtils.isValidString(a3)) {
                    if (o.a()) {
                        C3038OoooO.OooOOO0("Updating HTML with cached optional resource: ", a3, this.c, this.f3570b);
                    }
                    this.l.a(Uri.parse(a3));
                    o1 = o1.replace(str, a3);
                    this.l.d(o1);
                } else {
                    if (o.a()) {
                        o oVar = this.c;
                        String str2 = this.f3570b;
                        oVar.b(str2, "Failed to cache optional resource: " + str);
                    }
                    this.a.E().a(y1.r0, "cacheOptionalHtmlResource", (Map) CollectionUtils.hashMap("url", str));
                }
            }
            if (o.a()) {
                o oVar2 = this.c;
                String str3 = this.f3570b;
                oVar2.a(str3, "Finish caching optional HTML resources for ad #" + this.l.getAdIdNumber());
            }
        }
    }

    public void b(boolean z) {
        this.n = z;
    }

    public void c(boolean z) {
        this.m = z;
    }

    public void run() {
        super.run();
        boolean Q0 = this.l.Q0();
        boolean z = this.n;
        if (Q0 || z) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Begin caching for streaming ad #" + this.l.getAdIdNumber() + "...");
            }
            i();
            if (Q0) {
                if (this.m) {
                    e();
                }
                l();
                if (!this.m) {
                    e();
                }
                m();
            } else {
                e();
                l();
            }
        } else {
            if (o.a()) {
                o oVar2 = this.c;
                String str2 = this.f3570b;
                oVar2.a(str2, "Begin processing for non-streaming ad #" + this.l.getAdIdNumber() + "...");
            }
            i();
            l();
            m();
            e();
            n();
        }
        j();
    }
}
