package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.error.b;
import com.mbridge.msdk.foundation.same.report.metrics.c;
import java.util.List;

public interface a {
    void a(String str, c cVar);

    void a(List<CampaignEx> list, b bVar, c cVar);

    void a(List<CampaignEx> list, c cVar);
}
