package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

public class w extends e {
    public static void a(List<CampaignEx> list) {
    }

    public static void a(Context context, CampaignEx campaignEx) {
        if (context != null) {
            j a = j.a((f) g.a(context));
            if (campaignEx != null && a != null && !a.a(campaignEx.getId())) {
                com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                gVar.a(campaignEx.getId());
                gVar.b(campaignEx.getFca());
                gVar.c(campaignEx.getFcb());
                gVar.a(0);
                gVar.d(0);
                gVar.a(System.currentTimeMillis());
                a.b(gVar);
            }
        }
    }
}
