package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

public class pj extends n7<rj, AdapterAdInteractionListener> {
    public pj(fg fgVar, eg egVar, List<NetworkSettings> list, uj ujVar, String str, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(fgVar, egVar, new qj(str, list, ujVar), xkVar, ironSourceSegment);
    }

    /* renamed from: b */
    public rj a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i, String str, m5 m5Var) {
        return new rj(this, new k1(IronSource.AD_UNIT.INTERSTITIAL, this.o.o(), i, this.g, str, this.e, this.f, networkSettings, this.o.n()), baseAdAdapter, m5Var, this);
    }

    public j2 g() {
        return new yj();
    }

    public String l() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    public String o() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }

    public pj(List<NetworkSettings> list, uj ujVar, String str, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(new qj(str, list, ujVar), xkVar, ironSourceSegment);
    }

    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }
}
