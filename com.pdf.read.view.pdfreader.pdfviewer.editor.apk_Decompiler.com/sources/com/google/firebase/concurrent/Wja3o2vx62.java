package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class Wja3o2vx62 implements DelegatingScheduledFuture.Resolver {
    public final /* synthetic */ Object BsUTWEAMAI;
    public final /* synthetic */ TimeUnit DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ DelegatingScheduledExecutorService Wja3o2vx62;
    public final /* synthetic */ long eyd3OXAZgV;

    public /* synthetic */ Wja3o2vx62(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Object obj, long j, TimeUnit timeUnit, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = delegatingScheduledExecutorService;
        this.BsUTWEAMAI = obj;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.lambda$schedule$2((Runnable) this.BsUTWEAMAI, this.eyd3OXAZgV, this.DxDJysLV5r, completer);
            default:
                return this.Wja3o2vx62.lambda$schedule$5((Callable) this.BsUTWEAMAI, this.eyd3OXAZgV, this.DxDJysLV5r, completer);
        }
    }
}
