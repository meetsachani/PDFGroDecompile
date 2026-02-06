package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.t2;
import java.util.HashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class r7<Listener extends t2> extends o7<Listener> implements AdapterAdRewardListener {
    private ib r;

    public class a extends ks {
        public a() {
        }

        public void a() {
            r7.this.U();
        }
    }

    public r7(vq vqVar, k1 k1Var, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, a3 a3Var, m5 m5Var, Listener listener) {
        super(vqVar, k1Var, baseAdAdapter, a3Var, m5Var, listener);
    }

    /* access modifiers changed from: private */
    public void U() {
        if (this.g != null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose(a("placement name = " + j()));
            if (this.d != null) {
                HashMap hashMap = new HashMap();
                if (p.j().p() != null) {
                    for (String next : p.j().p().keySet()) {
                        hashMap.put(C0810OooO0o.OooO0o("custom_", next), p.j().p().get(next));
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                this.d.i.a(j(), this.g.getRewardName(), this.g.getRewardAmount(), currentTimeMillis, IronSourceUtils.getTransId(currentTimeMillis, c()), ib.a(this.r), hashMap, p.j().i());
            }
            ((t2) this.f5119b).a(this, this.g);
            return;
        }
        IronLog.INTERNAL.verbose(a("placement is null "));
        c2 c2Var = this.d;
        if (c2Var != null) {
            lw lwVar = c2Var.j;
            lwVar.g("mCurrentPlacement is null state = " + this.e);
        }
    }

    public void onAdClosed() {
        this.r = new ib();
        super.onAdClosed();
    }

    public void onAdOpened() {
        this.r = null;
        super.onAdOpened();
    }

    public void onAdRewarded() {
        if (!u().c()) {
            U();
        } else {
            u().a(new a());
        }
    }
}
