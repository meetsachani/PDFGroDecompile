package com.mbridge.msdk.video.dynview.request;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.Campaign;
import org.json.JSONObject;

public class a {
    private static final String a = "com.mbridge.msdk.video.dynview.request.a";

    /* renamed from: com.mbridge.msdk.video.dynview.request.a$a  reason: collision with other inner class name */
    public class C0245a implements j {
        final /* synthetic */ ViewGroup a;

        public C0245a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, this.a);
            }
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, this.a);
            }
        }

        public void onStartRedirection(Campaign campaign, String str) {
            if (campaign != null) {
                s0.b(campaign, this.a);
            }
        }
    }

    public static void a(CampaignEx campaignEx, Context context, String str, String str2, String str3) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000091");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V)) {
                        jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                        jSONObject.put(com.mbridge.msdk.foundation.controller.a.q, com.mbridge.msdk.foundation.same.a.g);
                    }
                    jSONObject.put(CampaignEx.JSON_KEY_HB, 0);
                    jSONObject.put("rid_n", str3);
                    jSONObject.put("reason", str);
                    if (!(campaignEx == null || campaignEx.getRewardTemplateMode() == null)) {
                        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, t0.b(campaignEx.getRewardTemplateMode().e()));
                    }
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(a, th.getMessage());
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.mbridge.msdk.foundation.entity.CampaignUnit r9, int r10, int r11, java.lang.String r12) {
        /*
            if (r9 == 0) goto L_0x00b1
            java.util.ArrayList r0 = r9.getAds()
            if (r0 == 0) goto L_0x00b1
            java.util.ArrayList r0 = r9.getAds()
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x00b1
            java.util.ArrayList r0 = r9.getAds()
            java.lang.Object r0 = r0.get(r10)
            if (r0 == 0) goto L_0x00b1
            if (r11 != 0) goto L_0x002d
            java.util.ArrayList r0 = r9.getAds()
            java.lang.Object r0 = r0.get(r10)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            boolean r0 = r0.mMoreOfferImpShow
            if (r0 == 0) goto L_0x002d
            return
        L_0x002d:
            java.util.ArrayList r0 = r9.getAds()
            java.lang.Object r0 = r0.get(r10)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            java.lang.String r0 = r0.getendcard_url()
            java.lang.String r1 = "mof_testuid"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x005b
            java.util.ArrayList r0 = r9.getAds()
            java.lang.Object r0 = r0.get(r10)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            java.lang.String r0 = r0.getendcard_url()
            java.lang.String r1 = "mof_uid"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r0, r1)
        L_0x005b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x0063
            r4 = r12
            goto L_0x0064
        L_0x0063:
            r4 = r0
        L_0x0064:
            if (r11 == 0) goto L_0x0082
            r12 = 1
            if (r11 == r12) goto L_0x006f
            java.lang.String r11 = ""
            r12 = 0
            r5 = r11
            r8 = r12
            goto L_0x0093
        L_0x006f:
            int r11 = com.mbridge.msdk.click.retry.a.n
            java.util.ArrayList r12 = r9.getAds()
            java.lang.Object r12 = r12.get(r10)
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = (com.mbridge.msdk.foundation.entity.CampaignEx) r12
            java.lang.String r12 = r12.getOnlyImpressionURL()
        L_0x007f:
            r8 = r11
            r5 = r12
            goto L_0x0093
        L_0x0082:
            int r11 = com.mbridge.msdk.click.retry.a.m
            java.util.ArrayList r12 = r9.getAds()
            java.lang.Object r12 = r12.get(r10)
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = (com.mbridge.msdk.foundation.entity.CampaignEx) r12
            java.lang.String r12 = r12.getImpressionURL()
            goto L_0x007f
        L_0x0093:
            boolean r11 = android.text.TextUtils.isEmpty(r5)
            if (r11 != 0) goto L_0x00b1
            com.mbridge.msdk.foundation.controller.c r11 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r2 = r11.d()
            java.util.ArrayList r9 = r9.getAds()
            java.lang.Object r9 = r9.get(r10)
            r3 = r9
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = (com.mbridge.msdk.foundation.entity.CampaignEx) r3
            r6 = 0
            r7 = 1
            com.mbridge.msdk.click.a.a((android.content.Context) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r3, (java.lang.String) r4, (java.lang.String) r5, (boolean) r6, (boolean) r7, (int) r8)
        L_0x00b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.request.a.a(com.mbridge.msdk.foundation.entity.CampaignUnit, int, int, java.lang.String):void");
    }

    public static void a(Context context, CampaignEx campaignEx, String str, View view) {
        if (context != null && campaignEx != null) {
            a(context, campaignEx);
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(context, str);
            if (view instanceof ViewGroup) {
                aVar.a((j) new C0245a((ViewGroup) view));
            }
            aVar.a(campaignEx);
        }
    }

    private static void a(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().d() != null) {
            com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
        }
    }
}
