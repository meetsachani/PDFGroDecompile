package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class ds extends u7 {
    private static ds R;
    private String P;
    private final ii Q = on.U().k();

    private ds() {
        this.H = "outcome";
        this.G = 3;
        this.I = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.P = "";
    }

    public static synchronized ds i() {
        ds dsVar;
        synchronized (ds.class) {
            try {
                if (R == null) {
                    ds dsVar2 = new ds();
                    R = dsVar2;
                    dsVar2.e();
                }
                dsVar = R;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dsVar;
    }

    public int c(zb zbVar) {
        return this.Q.a(IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    public void d() {
        C5436HISPj7KHQ7.OooO0oO(ac.RV_BUSINESS_MEDIATION_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_BUSINESS_INSTANCE_LOAD, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_BUSINESS_INSTANCE_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_BUSINESS_MEDIATION_LOAD_SUCCESS, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_LOAD_FAILED, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_SHOW_CHANCE, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_READY_TRUE, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_READY_FALSE, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_LOAD_FAILED_REASON, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_INSTANCE_LOAD_NO_FILL, this.J);
        C5436HISPj7KHQ7.OooO0oO(ac.RV_MEDIATION_LOAD_ERROR, this.J);
    }

    public String e(int i) {
        return (i == 15 || (i >= 300 && i < 400)) ? this.P : "";
    }

    public void f(zb zbVar) {
        if (zbVar.c() == 15 || (zbVar.c() >= 300 && zbVar.c() < 400)) {
            this.P = zbVar.b().optString("placement");
        }
    }

    public boolean j(zb zbVar) {
        return false;
    }

    public boolean d(zb zbVar) {
        int c = zbVar.c();
        return c == ac.FIRST_INSTANCE.b() || c == ac.INIT_COMPLETE.b() || c == ac.SDK_INIT_FAILED.b() || c == ac.SDK_INIT_SUCCESS.b() || c == ac.RV_BUSINESS_MEDIATION_LOAD_SUCCESS.b() || c == ac.RV_BUSINESS_INSTANCE_OPENED.b() || c == ac.RV_INSTANCE_CLOSED.b() || c == ac.RV_BUSINESS_INSTANCE_REWARDED.b() || c == ac.RV_AUCTION_FAILED.b() || c == ac.RV_AUCTION_SUCCESS.b();
    }
}
