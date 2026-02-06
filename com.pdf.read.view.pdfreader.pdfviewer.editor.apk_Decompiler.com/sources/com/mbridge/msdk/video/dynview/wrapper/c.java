package com.mbridge.msdk.video.dynview.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.ArrayList;
import java.util.List;

public class c {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.video.dynview.c a(android.content.Context r14, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r15) {
        /*
            r13 = this;
            java.lang.String r0 = "template_"
            r1 = 0
            if (r15 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x005e }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x005e }
            int r2 = com.mbridge.msdk.foundation.tools.t0.g((android.content.Context) r2)     // Catch:{ Exception -> 0x005e }
            float r2 = (float) r2     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x005e }
            android.content.Context r3 = r3.d()     // Catch:{ Exception -> 0x005e }
            int r3 = com.mbridge.msdk.foundation.tools.t0.f((android.content.Context) r3)     // Catch:{ Exception -> 0x005e }
            float r3 = (float) r3     // Catch:{ Exception -> 0x005e }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x005e }
            r4.<init>()     // Catch:{ Exception -> 0x005e }
            int r5 = r15.size()     // Catch:{ Exception -> 0x005e }
            java.lang.String r6 = ""
            r7 = 1
            r8 = 0
            if (r5 <= 0) goto L_0x0061
            java.lang.Object r5 = r15.get(r8)     // Catch:{ Exception -> 0x005e }
            if (r5 == 0) goto L_0x0061
            java.lang.Object r5 = r15.get(r8)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.foundation.entity.CampaignEx r5 = (com.mbridge.msdk.foundation.entity.CampaignEx) r5     // Catch:{ Exception -> 0x005e }
            int r5 = com.mbridge.msdk.video.dynview.util.a.a((com.mbridge.msdk.foundation.entity.CampaignEx) r5)     // Catch:{ Exception -> 0x005e }
            java.lang.Object r9 = r15.get(r8)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = (com.mbridge.msdk.foundation.entity.CampaignEx) r9     // Catch:{ Exception -> 0x005e }
            int r9 = r9.getMof_tplid()     // Catch:{ Exception -> 0x005e }
            java.lang.Object r10 = r15.get(r8)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10     // Catch:{ Exception -> 0x005e }
            java.lang.String r10 = r10.getMof_template_url()     // Catch:{ Exception -> 0x005e }
            java.lang.Object r11 = r15.get(r8)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = (com.mbridge.msdk.foundation.entity.CampaignEx) r11     // Catch:{ Exception -> 0x005e }
            int r11 = r11.getDynamicTempCode()     // Catch:{ Exception -> 0x005e }
            goto L_0x0065
        L_0x005e:
            r14 = move-exception
            goto L_0x00de
        L_0x0061:
            r10 = r6
            r5 = r7
            r9 = r8
            r11 = r9
        L_0x0065:
            if (r9 == 0) goto L_0x0098
            boolean r12 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x005e }
            if (r12 != 0) goto L_0x0098
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005e }
            r4.<init>()     // Catch:{ Exception -> 0x005e }
            r4.append(r9)     // Catch:{ Exception -> 0x005e }
            r4.append(r6)     // Catch:{ Exception -> 0x005e }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x005e }
            java.lang.String r4 = com.mbridge.msdk.foundation.tools.x.a(r8, r4, r10)     // Catch:{ Exception -> 0x005e }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005e }
            r6.<init>(r0)     // Catch:{ Exception -> 0x005e }
            r6.append(r9)     // Catch:{ Exception -> 0x005e }
            java.lang.String r0 = "_"
            r6.append(r0)     // Catch:{ Exception -> 0x005e }
            r6.append(r5)     // Catch:{ Exception -> 0x005e }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x005e }
            java.util.List r4 = com.mbridge.msdk.foundation.tools.m0.a((java.lang.String) r4, (java.lang.String) r0)     // Catch:{ Exception -> 0x005e }
        L_0x0098:
            java.lang.String r0 = "mbridge_same_choice_one_layout_portrait"
            if (r5 == r7) goto L_0x00ad
            java.lang.String r6 = "mbridge_same_choice_one_layout_landscape"
            r8 = 2
            if (r5 == r8) goto L_0x00ac
            boolean r5 = com.mbridge.msdk.video.dynview.util.a.a((android.content.Context) r14)     // Catch:{ Exception -> 0x005e }
            if (r5 == 0) goto L_0x00aa
            r0 = r6
            r5 = r8
            goto L_0x00ad
        L_0x00aa:
            r5 = r7
            goto L_0x00ad
        L_0x00ac:
            r0 = r6
        L_0x00ad:
            com.mbridge.msdk.video.dynview.c$b r6 = com.mbridge.msdk.video.dynview.c.a()     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r6.a((android.content.Context) r14)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.c((java.lang.String) r0)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.b((int) r7)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.b((float) r3)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.a((float) r2)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r15)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.orientation(r5)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.fileDirs(r4)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.d(r11)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c$c r14 = r14.a((int) r9)     // Catch:{ Exception -> 0x005e }
            com.mbridge.msdk.video.dynview.c r14 = r14.build()     // Catch:{ Exception -> 0x005e }
            return r14
        L_0x00de:
            java.lang.String r14 = r14.getMessage()
            java.lang.String r15 = "ViewOptionWrapper"
            com.mbridge.msdk.foundation.tools.o0.b(r15, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.wrapper.c.a(android.content.Context, java.util.List):com.mbridge.msdk.video.dynview.c");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0057 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0097 A[Catch:{ Exception -> 0x002b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.video.dynview.c b(android.view.View r12, com.mbridge.msdk.foundation.entity.CampaignEx r13) {
        /*
            r11 = this;
            java.lang.String r0 = "template_"
            java.lang.String r1 = "mbridge_reward_layer_floor_"
            r2 = 0
            if (r13 != 0) goto L_0x0008
            return r2
        L_0x0008:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ Exception -> 0x002b }
            r3.<init>()     // Catch:{ Exception -> 0x002b }
            java.lang.String r4 = r13.getCampaignUnitId()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r5 = r13.getRewardTemplateMode()     // Catch:{ Exception -> 0x002b }
            java.lang.String r6 = ""
            r7 = 0
            if (r5 == 0) goto L_0x002e
            com.mbridge.msdk.foundation.entity.CampaignEx$c r5 = r13.getRewardTemplateMode()     // Catch:{ Exception -> 0x002b }
            int r5 = r5.f()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r8 = r13.getRewardTemplateMode()     // Catch:{ Exception -> 0x002b }
            java.lang.String r8 = r8.e()     // Catch:{ Exception -> 0x002b }
            goto L_0x0030
        L_0x002b:
            r12 = move-exception
            goto L_0x00f1
        L_0x002e:
            r8 = r6
            r5 = r7
        L_0x0030:
            java.lang.String r9 = "ia_tp"
            r10 = -5
            int r9 = com.mbridge.msdk.foundation.tools.t0.a((java.lang.String) r8, (java.lang.String) r9, (int) r10)     // Catch:{ Exception -> 0x002b }
            if (r5 == 0) goto L_0x004f
            r10 = 102(0x66, float:1.43E-43)
            if (r5 == r10) goto L_0x004f
            r10 = 202(0xca, float:2.83E-43)
            if (r5 != r10) goto L_0x0042
            goto L_0x004f
        L_0x0042:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r10.<init>(r1)     // Catch:{ Exception -> 0x002b }
            r10.append(r5)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = r10.toString()     // Catch:{ Exception -> 0x002b }
            goto L_0x0051
        L_0x004f:
            java.lang.String r1 = "mbridge_reward_layer_floor"
        L_0x0051:
            boolean r10 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x002b }
            if (r10 != 0) goto L_0x007b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r3.<init>()     // Catch:{ Exception -> 0x002b }
            r3.append(r5)     // Catch:{ Exception -> 0x002b }
            r3.append(r6)     // Catch:{ Exception -> 0x002b }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x002b }
            r6 = 1
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.x.a(r6, r3, r8)     // Catch:{ Exception -> 0x002b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r6.<init>(r0)     // Catch:{ Exception -> 0x002b }
            r6.append(r5)     // Catch:{ Exception -> 0x002b }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x002b }
            java.util.List r3 = com.mbridge.msdk.foundation.tools.m0.a((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ Exception -> 0x002b }
        L_0x007b:
            boolean r0 = com.mbridge.msdk.video.dynview.util.a.a((java.lang.String) r8)     // Catch:{ Exception -> 0x002b }
            java.lang.String r6 = "whs_chn"
            java.lang.String r6 = com.mbridge.msdk.video.dynview.util.a.a((java.lang.String) r8, (java.lang.String) r6)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.videocommon.setting.b r8 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.controller.c r10 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002b }
            java.lang.String r10 = r10.b()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.videocommon.setting.c r4 = r8.a((java.lang.String) r10, (java.lang.String) r4, (boolean) r7)     // Catch:{ Exception -> 0x002b }
            if (r4 == 0) goto L_0x009b
            int r7 = r4.D()     // Catch:{ Exception -> 0x002b }
        L_0x009b:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x002b }
            r4.<init>()     // Catch:{ Exception -> 0x002b }
            r4.add(r13)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$b r8 = com.mbridge.msdk.video.dynview.c.a()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r8.c((java.lang.String) r1)     // Catch:{ Exception -> 0x002b }
            r8 = 2
            com.mbridge.msdk.video.dynview.c$c r1 = r1.b((int) r8)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r1.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r4)     // Catch:{ Exception -> 0x002b }
            android.content.Context r4 = r12.getContext()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r1.a((android.content.Context) r4)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r1.a((android.view.View) r12)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r1.c((int) r7)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r1 = r1.f(r9)     // Catch:{ Exception -> 0x002b }
            android.content.Context r12 = r12.getContext()     // Catch:{ Exception -> 0x002b }
            int r12 = com.mbridge.msdk.foundation.tools.k0.F(r12)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r1.orientation(r12)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r12.a((int) r5)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r12.a((boolean) r0)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r12.b((java.lang.String) r6)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r12.fileDirs(r3)     // Catch:{ Exception -> 0x002b }
            int r13 = r13.getDynamicTempCode()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c$c r12 = r12.d(r13)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.video.dynview.c r12 = r12.build()     // Catch:{ Exception -> 0x002b }
            return r12
        L_0x00f1:
            java.lang.String r12 = r12.getMessage()
            java.lang.String r13 = "ViewOptionWrapper"
            com.mbridge.msdk.foundation.tools.o0.b(r13, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.wrapper.c.b(android.view.View, com.mbridge.msdk.foundation.entity.CampaignEx):com.mbridge.msdk.video.dynview.c");
    }

    public com.mbridge.msdk.video.dynview.c a(View view, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            int i = 0;
            com.mbridge.msdk.videocommon.setting.c a = b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId(), false);
            if (a != null) {
                i = a.D();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            return com.mbridge.msdk.video.dynview.c.a().c("mbridge_reward_layer_floor_bottom").b(3).a((List<CampaignEx>) arrayList).a(view.getContext()).a(view).c(i).orientation(k0.F(view.getContext())).build();
        } catch (Exception e) {
            o0.b("ViewOptionWrapper", e.getMessage());
            return null;
        }
    }

    public com.mbridge.msdk.video.dynview.c b(Context context, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float g = (float) t0.g(com.mbridge.msdk.foundation.controller.c.m().d());
                    float f = (float) t0.f(com.mbridge.msdk.foundation.controller.c.m().d());
                    List arrayList = new ArrayList();
                    int dynamicTempCode = list.get(0).getDynamicTempCode();
                    int mof_tplid = list.get(0).getMof_tplid();
                    String mof_template_url = list.get(0).getMof_template_url();
                    int F = k0.F(context);
                    if (mof_tplid != 0 && !TextUtils.isEmpty(mof_template_url)) {
                        String a = x.a(0, mof_tplid + "", mof_template_url);
                        arrayList = m0.a(a, "template_" + mof_tplid + "_" + F);
                    }
                    return com.mbridge.msdk.video.dynview.c.a().c(F == 1 ? "mbridge_order_layout_list_portrait" : "mbridge_order_layout_list_landscape").b(5).a(context).b(f).a(g).a(list).orientation(F).fileDirs(arrayList).d(dynamicTempCode).a(mof_tplid).build();
                }
            } catch (Exception e) {
                o0.b("ViewOptionWrapper", e.getMessage());
            }
        }
        return null;
    }

    public com.mbridge.msdk.video.dynview.c a(Context context, CampaignEx campaignEx, int i, String str) {
        String str2;
        String str3;
        StringBuilder sb;
        if (campaignEx == null) {
            return null;
        }
        try {
            long ecTemplateId = campaignEx.getEcTemplateId();
            int F = k0.F(context);
            int a = t0.a(campaignEx.getendcard_url(), "n_logo", 1);
            if (ecTemplateId == 1302) {
                if (F == 1) {
                    sb = new StringBuilder();
                    sb.append("mbridge_reward_end_card_layout_portrait_");
                } else {
                    sb = new StringBuilder();
                    sb.append("mbridge_reward_end_card_layout_landscape_");
                }
                sb.append(ecTemplateId);
                str2 = sb.toString();
                str3 = "template_" + str + F + "_" + ecTemplateId;
            } else {
                str2 = F == 1 ? "mbridge_reward_end_card_layout_portrait" : "mbridge_reward_end_card_layout_landscape";
                str3 = "template_" + str + F;
            }
            List arrayList = new ArrayList();
            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                arrayList = m0.a(x.a(2, i + "", campaignEx.getendcard_url()), str3);
            }
            return com.mbridge.msdk.video.dynview.c.a().c(str2).b(4).a(context).orientation(k0.F(context)).fileDirs(arrayList).d(campaignEx.getDynamicTempCode()).a(i).a(str).e(a).build();
        } catch (Exception e) {
            o0.b("ViewOptionWrapper", e.getMessage());
            return null;
        }
    }
}
