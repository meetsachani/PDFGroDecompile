package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.cd  reason: case insensitive filesystem */
public final class C5773cd implements ThreadFactory {
    public final AtomicInteger a = new AtomicInteger(1);

    public final Thread newThread(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, CampaignEx.JSON_KEY_AD_R);
        return new Thread(runnable, "VastNetworkTask #" + this.a.getAndIncrement());
    }
}
