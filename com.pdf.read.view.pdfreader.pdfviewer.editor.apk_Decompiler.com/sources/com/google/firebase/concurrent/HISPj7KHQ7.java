package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((CustomThreadFactory) this.o0000OO).lambda$newThread$0((Runnable) this.o0000OOO);
                return;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$3((Callable) this.o0000OO, (DelegatingScheduledFuture.Completer) this.o0000OOO);
                return;
            default:
                ((LimitedConcurrencyExecutor) this.o0000OO).lambda$decorate$0((Runnable) this.o0000OOO);
                return;
        }
    }
}
