package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class DxDJysLV5r implements Runnable {
    public final /* synthetic */ DelegatingScheduledExecutorService o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Runnable o0000OOO;
    public final /* synthetic */ DelegatingScheduledFuture.Completer o0000OOo;

    public /* synthetic */ DxDJysLV5r(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i) {
        this.o0000OO0 = i;
        this.o0000OO = delegatingScheduledExecutorService;
        this.o0000OOO = runnable;
        this.o0000OOo = completer;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$scheduleWithFixedDelay$10(this.o0000OOO, this.o0000OOo);
                return;
            case 1:
                this.o0000OO.lambda$scheduleAtFixedRate$7(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.lambda$schedule$1(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
