package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class SJowARcXwM implements Callable {
    public final /* synthetic */ Runnable o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ SJowARcXwM(int i, Object obj, Runnable runnable) {
        this.o0000OO0 = i;
        this.o0000OO = runnable;
        this.o0000OOO = obj;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.run();
            default:
                return this.o0000OO.run();
        }
    }
}
