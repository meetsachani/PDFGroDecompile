package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class R7N8DF4OVS implements Callable {
    public final /* synthetic */ Callable o0000OO;
    public final /* synthetic */ DelegatingScheduledExecutorService o0000OO0;
    public final /* synthetic */ DelegatingScheduledFuture.Completer o0000OOO;

    public /* synthetic */ R7N8DF4OVS(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Callable callable, DelegatingScheduledFuture.Completer completer) {
        this.o0000OO0 = delegatingScheduledExecutorService;
        this.o0000OO = callable;
        this.o0000OOO = completer;
    }

    public final Object call() {
        return this.o0000OO0.lambda$schedule$4(this.o0000OO, this.o0000OOO);
    }
}
