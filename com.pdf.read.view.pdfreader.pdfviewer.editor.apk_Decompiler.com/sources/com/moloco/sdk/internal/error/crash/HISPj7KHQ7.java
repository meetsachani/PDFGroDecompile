package com.moloco.sdk.internal.error.crash;

import java.lang.Thread;
import oOOO0O0O.o00oO00O.C2956Wja3o2vx62;

public final /* synthetic */ class HISPj7KHQ7 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ HISPj7KHQ7(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.HISPj7KHQ7) {
            case 0:
                b$a.a((Wja3o2vx62) this.Wja3o2vx62, thread, th);
                return;
            default:
                C2956Wja3o2vx62.HISPj7KHQ7((Thread.UncaughtExceptionHandler) this.Wja3o2vx62, thread, th);
                return;
        }
    }
}
