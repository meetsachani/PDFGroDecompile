package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class cWbN6pumKk implements Callable {
    public final /* synthetic */ Runnable o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ cWbN6pumKk(Runnable runnable, int i) {
        this.o0000OO0 = i;
        this.o0000OO = runnable;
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
