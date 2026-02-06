package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.click.a;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.r;
import org.json.JSONException;
import org.json.JSONObject;

public class l extends d {
    public boolean s = true;

    private a q() {
        if (this.l == null) {
            this.l = new a(c.m().d(), this.j);
        }
        return this.l;
    }

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("device", new r(c.m().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void b(JSONObject jSONObject) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r4, android.content.Context r5) {
        /*
            r3 = this;
            java.lang.String r5 = r4.getNoticeUrl()
            r0 = 0
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.m     // Catch:{ all -> 0x001a }
            java.lang.String r5 = r5.getQueryParameter(r1)     // Catch:{ all -> 0x001a }
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x001a
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ all -> 0x001a }
            goto L_0x001b
        L_0x001a:
            r5 = r0
        L_0x001b:
            com.mbridge.msdk.video.signal.a$a r1 = r3.m
            r2 = 2
            if (r5 != r2) goto L_0x0021
            r0 = 1
        L_0x0021:
            r1.a(r0)
            com.mbridge.msdk.click.a r5 = r3.q()
            com.mbridge.msdk.video.signal.a$a r0 = r3.m
            r5.a((com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r0)
            com.mbridge.msdk.click.a r5 = r3.q()
            r5.a((com.mbridge.msdk.foundation.entity.CampaignEx) r4)
            com.mbridge.msdk.foundation.controller.c r5 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r5 = r5.d()
            com.mbridge.msdk.video.module.report.b.a((android.content.Context) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.impl.l.a(com.mbridge.msdk.foundation.entity.CampaignEx, android.content.Context):void");
    }
}
