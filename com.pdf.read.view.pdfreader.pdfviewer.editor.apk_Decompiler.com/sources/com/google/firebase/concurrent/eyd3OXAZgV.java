package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ Runnable o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ DelegatingScheduledFuture.Completer o0000OOO;

    public /* synthetic */ eyd3OXAZgV(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i) {
        this.o0000OO0 = i;
        this.o0000OO = runnable;
        this.o0000OOO = completer;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(this.o0000OO, this.o0000OOO);
                return;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$0(this.o0000OO, this.o0000OOO);
                return;
            default:
                DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
