package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class BsUTWEAMAI implements DelegatingScheduledFuture.Resolver {
    public final /* synthetic */ long BsUTWEAMAI;
    public final /* synthetic */ long DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ TimeUnit R7N8DF4OVS;
    public final /* synthetic */ DelegatingScheduledExecutorService Wja3o2vx62;
    public final /* synthetic */ Runnable eyd3OXAZgV;

    public /* synthetic */ BsUTWEAMAI(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = delegatingScheduledExecutorService;
        this.eyd3OXAZgV = runnable;
        this.DxDJysLV5r = j;
        this.BsUTWEAMAI = j2;
        this.R7N8DF4OVS = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.lambda$scheduleAtFixedRate$8(this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, completer);
            default:
                return this.Wja3o2vx62.lambda$scheduleWithFixedDelay$11(this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, completer);
        }
    }
}
