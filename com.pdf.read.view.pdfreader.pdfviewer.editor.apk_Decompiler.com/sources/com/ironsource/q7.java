package com.ironsource;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.r7;

public abstract class q7<Smash extends r7<?>> extends n7<Smash, AdapterAdRewardListener> implements t2 {
    public q7(t0 t0Var, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(t0Var, xkVar, ironSourceSegment);
    }

    public void a(r7<?> r7Var, Placement placement) {
        IronLog.INTERNAL.verbose(b(r7Var.k()));
        this.t.b(placement, r7Var.f());
    }
}
