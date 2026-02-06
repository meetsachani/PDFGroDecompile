package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.u7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class wj extends u7 {
    private static wj R;
    private String P;
    private final ii Q = on.U().k();

    private wj() {
        this.H = "ironbeast";
        this.G = 2;
        this.I = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.P = "";
    }

    public static synchronized wj i() {
        wj wjVar;
        synchronized (wj.class) {
            try {
                if (R == null) {
                    wj wjVar2 = new wj();
                    R = wjVar2;
                    wjVar2.e();
                }
                wjVar = R;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wjVar;
    }

    public int c(zb zbVar) {
        ii iiVar;
        IronSource.AD_UNIT ad_unit;
        int f = f(zbVar.c());
        if (f == u7.e.BANNER.a()) {
            iiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.BANNER;
        } else if (f == u7.e.NATIVE_AD.a()) {
            iiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        } else {
            iiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        }
        return iiVar.a(ad_unit);
    }

    public void d() {
        C5436HISPj7KHQ7.OooO0oO(ac.IS_LOAD_CALLED, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_CALLBACK_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_LOAD_FAILED, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_LOAD_NO_FILL, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_READY_TRUE, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.IS_INSTANCE_READY_FALSE, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_CALLBACK_LOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_RELOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_CALLBACK_RELOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_CALLBACK_RELOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_RELOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_LOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_RELOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_RELOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.BN_INSTANCE_SHOW, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_CALLBACK_LOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_INSTANCE_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_INSTANCE_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_INSTANCE_LOAD_ERROR, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.NT_INSTANCE_SHOW, this.J);
    }

    public String e(int i) {
        return this.P;
    }

    public void f(zb zbVar) {
        this.P = zbVar.b().optString("placement");
    }

    public boolean j(zb zbVar) {
        return false;
    }

    public boolean d(zb zbVar) {
        int c = zbVar.c();
        return c == ac.IS_CALLBACK_LOAD_SUCCESS.b() || c == ac.IS_INSTANCE_OPENED.b() || c == ac.IS_INSTANCE_CLOSED.b() || c == ac.IS_AUCTION_SUCCESS.b() || c == ac.IS_AUCTION_FAILED.b() || c == ac.BN_INSTANCE_SHOW.b() || c == ac.BN_AUCTION_SUCCESS.b() || c == ac.BN_AUCTION_FAILED.b() || c == ac.NT_INSTANCE_LOAD_SUCCESS.b() || c == ac.NT_INSTANCE_SHOW.b() || c == ac.NT_AUCTION_SUCCESS.b() || c == ac.NT_AUCTION_FAILED.b();
    }
}
