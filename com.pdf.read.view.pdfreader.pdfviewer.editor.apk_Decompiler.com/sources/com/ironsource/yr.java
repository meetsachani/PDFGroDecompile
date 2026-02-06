package com.ironsource;

import com.ironsource.m2;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

public class yr extends q7<zr> {
    public yr(List<NetworkSettings> list, bs bsVar, String str, boolean z, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(new wr(str, list, bsVar, z), xkVar, ironSourceSegment);
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getLoadWhileShowSupportedState(networkSettings);
    }

    /* renamed from: b */
    public zr a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i, String str, m5 m5Var) {
        return new zr(this, new k1(IronSource.AD_UNIT.REWARDED_VIDEO, this.o.o(), i, this.g, str, this.e, this.f, networkSettings, this.o.n()), baseAdAdapter, m5Var, this);
    }

    public j2 g() {
        return new es();
    }

    public String l() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    public String o() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    public boolean q() {
        return this.o.h().a() == m2.a.MANUAL;
    }

    public boolean t() {
        return this.o.h().a() == m2.a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    public void a(IronSourceError ironSourceError) {
        m2.a a = this.o.h().a();
        if (a == m2.a.AUTOMATIC_LOAD_AFTER_CLOSE || a == m2.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            this.t.a(false, (AdInfo) null);
        } else {
            super.a(ironSourceError);
        }
    }
}
