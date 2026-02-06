package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import com.inmobi.ads.InMobiBanner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N1 extends Handler {
    public final InMobiBanner a;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public N1(com.inmobi.ads.InMobiBanner r3) {
        /*
            r2 = this;
            java.lang.String r0 = "mInmobiBanner"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.String r1 = "getMainLooper(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r2.<init>(r0)
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.N1.<init>(com.inmobi.ads.InMobiBanner):void");
    }

    public final void handleMessage(Message message) {
        C8255OooO0o0.OooOOO0(message, "msg");
        if (message.what == 1) {
            this.a.refreshBanner$media_release();
        }
    }
}
