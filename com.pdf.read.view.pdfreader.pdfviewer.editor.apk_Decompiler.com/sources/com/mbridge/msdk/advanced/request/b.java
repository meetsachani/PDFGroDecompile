package com.mbridge.msdk.advanced.request;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;

public abstract class b extends d {
    private int d;

    public b(int i) {
        this.d = i;
    }

    public abstract void a(CampaignUnit campaignUnit, int i);

    public void a(List<Frame> list) {
    }

    public abstract void b(int i, String str);

    public void a(List<g> list, CampaignUnit campaignUnit) {
        a(campaignUnit, this.d);
    }

    public void a(int i, String str) {
        b(i, str);
    }
}
