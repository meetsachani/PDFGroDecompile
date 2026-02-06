package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdService;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.o5  reason: case insensitive filesystem */
public final class C5945o5 implements Runnable {
    public final /* synthetic */ JSONObject a;

    public C5945o5(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final void run() {
        Boolean c = Jc.a.c();
        boolean booleanValue = c != null ? c.booleanValue() : true;
        if (booleanValue) {
            InMobiUnifiedIdService.reset();
        }
        if (!booleanValue) {
            C6030u5.a(this.a);
        }
    }
}
