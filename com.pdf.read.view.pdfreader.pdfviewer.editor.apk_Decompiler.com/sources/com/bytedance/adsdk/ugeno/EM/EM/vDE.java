package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EM.PLq;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class vDE extends Eq implements com.bytedance.adsdk.ugeno.Is.vDE {
    private String PLq;

    public vDE(Context context) {
        super(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0029, code lost:
        r1 = r3.vDE;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(java.lang.Object... r4) {
        /*
            r3 = this;
            java.util.Map<java.lang.String, java.lang.String> r4 = r3.eV
            r0 = 0
            if (r4 == 0) goto L_0x003f
            int r4 = r4.size()
            if (r4 > 0) goto L_0x000c
            goto L_0x003f
        L_0x000c:
            java.util.Map<java.lang.String, java.lang.String> r4 = r3.eV
            java.lang.String r1 = "name"
            java.lang.Object r4 = r4.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.eV
            java.lang.String r2 = "state"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            r3.PLq = r1
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto L_0x0029
            return r0
        L_0x0029:
            com.bytedance.adsdk.ugeno.vDE.Eq r1 = r3.vDE
            com.bytedance.adsdk.ugeno.vDE.Eq r1 = r1.vDE((com.bytedance.adsdk.ugeno.vDE.Eq) r1)
            if (r1 != 0) goto L_0x0032
            return r0
        L_0x0032:
            com.bytedance.adsdk.ugeno.vDE.Eq r1 = r1.rJU((java.lang.String) r4)
            com.bytedance.adsdk.ugeno.Is.Is r4 = r1.nO(r4)
            if (r4 == 0) goto L_0x003f
            r4.Is((com.bytedance.adsdk.ugeno.Is.vDE) r3)
        L_0x003f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.EM.EM.vDE.Is(java.lang.Object[]):boolean");
    }

    public void vDE() {
        PLq pLq;
        if ((TextUtils.equals(this.PLq, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || TextUtils.isEmpty(this.PLq)) && (pLq = this.Is) != null) {
            pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
        }
    }

    public void Is() {
        PLq pLq;
        if ((TextUtils.equals(this.PLq, "start") || TextUtils.isEmpty(this.PLq)) && (pLq = this.Is) != null) {
            pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
        }
    }
}
