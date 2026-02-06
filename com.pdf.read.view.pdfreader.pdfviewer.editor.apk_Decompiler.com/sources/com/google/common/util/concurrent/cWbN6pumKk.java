package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import oOOO0O0O.o00OO0O.C2245OooO0Oo;
import oOOO0O0O.o0Ooooo0.C5521OooO0OO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.C5538OooOoo;

public abstract class cWbN6pumKk {
    public static Executor HISPj7KHQ7() {
        return DirectExecutor.INSTANCE;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0Ooooo0.OooO0OO, java.lang.Runnable] */
    public static C5521OooO0OO Wja3o2vx62(C5537OooOoOO oooOoOO, C2245OooO0Oo oooO0Oo, Executor executor) {
        ? obj = new Object();
        obj.o0000OOO = oooOoOO;
        obj.o0000OOo = oooO0Oo;
        executor.getClass();
        if (executor != DirectExecutor.INSTANCE) {
            executor = new C5538OooOoo(executor, obj);
        }
        oooOoOO.addListener(obj, executor);
        return obj;
    }
}
