package com.mbridge.msdk.dycreator.viewdata;

import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class a implements com.mbridge.msdk.dycreator.viewdata.base.a {
    private DyOption a;

    /* renamed from: b  reason: collision with root package name */
    private CampaignEx f5512b;

    public a(DyOption dyOption) {
        this.a = dyOption;
        this.f5512b = dyOption.getCampaignEx();
    }

    public CampaignEx getBindData() {
        return this.f5512b;
    }

    public DyOption getEffectData() {
        return this.a;
    }
}
