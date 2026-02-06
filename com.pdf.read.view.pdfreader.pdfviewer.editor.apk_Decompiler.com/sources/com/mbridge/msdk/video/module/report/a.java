package com.mbridge.msdk.video.module.report;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.z0;

public final class a {
    public static void a(String str, CampaignEx campaignEx, e eVar) {
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str) && campaignEx != null && eVar != null) {
            try {
                String mof_template_url = campaignEx.getMof_template_url();
                String str4 = "";
                if (!TextUtils.isEmpty(mof_template_url)) {
                    str2 = z0.a(mof_template_url, "cltp");
                    str3 = z0.a(mof_template_url, "xt");
                } else {
                    str3 = str4;
                    str2 = str3;
                }
                if (!TextUtils.isEmpty(str2)) {
                    eVar.a("cltp", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    eVar.a("xt", str3);
                }
                CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                if (rewardTemplateMode != null) {
                    String e = rewardTemplateMode.e();
                    if (!TextUtils.isEmpty(e)) {
                        str4 = z0.a(e, "alecfc");
                    }
                }
                if (!TextUtils.isEmpty(str4)) {
                    eVar.a("alecfc", str4);
                }
                d.b().a(str, campaignEx, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
