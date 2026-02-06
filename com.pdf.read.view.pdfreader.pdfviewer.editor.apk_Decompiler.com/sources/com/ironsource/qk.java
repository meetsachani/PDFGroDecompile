package com.ironsource;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class qk implements ThreadFactory {
    @NotNull
    private final AtomicInteger a = new AtomicInteger();

    @NotNull
    public Thread newThread(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, CampaignEx.JSON_KEY_AD_R);
        return new Thread(runnable, String.format(Locale.ENGLISH, "%s-%d", Arrays.copyOf(new Object[]{"IronSourceThread", Integer.valueOf(this.a.incrementAndGet())}, 2)));
    }
}
