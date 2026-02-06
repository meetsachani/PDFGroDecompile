package com.mbridge.msdk.video.bt.module.orglistener;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.videocommon.setting.c;

public class d extends b {
    private h c;
    private c d;
    private String e;
    private String f;
    private boolean g;
    private Context h;
    private boolean i = false;
    private boolean j = false;
    private boolean k = false;

    public d(Context context, boolean z, c cVar, CampaignEx campaignEx, h hVar, String str, String str2) {
        this.c = hVar;
        this.d = cVar;
        this.e = str2;
        this.f = str;
        this.g = z;
        this.h = context;
        a(cVar, campaignEx);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0037 A[Catch:{ Exception -> 0x005c }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003d A[Catch:{ Exception -> 0x005c }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.mbridge.msdk.videocommon.setting.c r7, com.mbridge.msdk.foundation.entity.CampaignEx r8) {
        /*
            r6 = this;
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x005c }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x005c }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x005c }
            r2 = 0
            if (r1 != 0) goto L_0x002c
            com.mbridge.msdk.setting.h r1 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x005c }
            com.mbridge.msdk.setting.g r0 = r1.d(r0)     // Catch:{ Exception -> 0x005c }
            if (r0 != 0) goto L_0x0022
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x005c }
            com.mbridge.msdk.setting.g r0 = r0.a()     // Catch:{ Exception -> 0x005c }
        L_0x0022:
            if (r0 == 0) goto L_0x002c
            long r0 = r0.a0()     // Catch:{ Exception -> 0x005c }
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            goto L_0x002d
        L_0x002c:
            r0 = r2
        L_0x002d:
            com.mbridge.msdk.videocommon.setting.b r4 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ Exception -> 0x005c }
            com.mbridge.msdk.videocommon.setting.a r4 = r4.c()     // Catch:{ Exception -> 0x005c }
            if (r4 == 0) goto L_0x003b
            long r2 = r4.e()     // Catch:{ Exception -> 0x005c }
        L_0x003b:
            if (r8 == 0) goto L_0x005c
            boolean r0 = r8.isSpareOffer(r2, r0)     // Catch:{ Exception -> 0x005c }
            r1 = 0
            if (r0 == 0) goto L_0x0056
            r0 = 1
            r8.setSpareOfferFlag(r0)     // Catch:{ Exception -> 0x005c }
            int r7 = r7.A()     // Catch:{ Exception -> 0x005c }
            if (r7 != r0) goto L_0x0052
            r8.setCbt(r0)     // Catch:{ Exception -> 0x005c }
            goto L_0x005c
        L_0x0052:
            r8.setCbt(r1)     // Catch:{ Exception -> 0x005c }
            goto L_0x005c
        L_0x0056:
            r8.setSpareOfferFlag(r1)     // Catch:{ Exception -> 0x005c }
            r8.setCbt(r1)     // Catch:{ Exception -> 0x005c }
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.orglistener.d.a(com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    public void b(String str, String str2) {
        super.b(str, str2);
        h hVar = this.c;
        if (hVar != null) {
            hVar.b(str, str2);
            this.c.a(5, str, str2);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        super.a(cVar);
        if (this.c != null && !this.i) {
            this.i = true;
            b();
            this.c.a(cVar);
            this.c.a(2, this.f, this.e);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z, com.mbridge.msdk.videocommon.entity.c cVar2) {
        super.a(cVar, z, cVar2);
        h hVar = this.c;
        if (hVar != null && !this.k) {
            this.k = true;
            hVar.a(7, this.f, this.e);
            this.c.a(cVar, z, cVar2);
        }
    }

    public void a(boolean z, int i2) {
        super.a(z, i2);
        h hVar = this.c;
        if (hVar != null && !this.k) {
            hVar.a(z, i2);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
        super.a(cVar, str);
        if (this.c != null && !this.j) {
            this.j = true;
            a();
            this.c.a(cVar, str);
            this.c.a(4, this.f, this.e);
        }
    }

    public void a(boolean z, String str, String str2) {
        super.a(z, str, str2);
        h hVar = this.c;
        if (hVar != null) {
            hVar.a(z, str, str2);
        }
    }

    public void a(String str, String str2) {
        super.a(str, str2);
        h hVar = this.c;
        if (hVar != null) {
            hVar.a(str, str2);
            this.c.a(6, str, str2);
        }
    }
}
