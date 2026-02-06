package oOOO0O0O.oO00OOoo;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: oOOO0O0O.oO00OOoo.OooO0O0  reason: case insensitive filesystem */
public final class C7324OooO0O0 extends FutureTask implements C7323OooO00o {
    private final C7334eyd3OXAZgV executionList = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oO00OOoo.eyd3OXAZgV] */
    public C7324OooO0O0(Runnable runnable, Object obj) {
        super(runnable, obj);
    }

    public final void HISPj7KHQ7(Runnable runnable, C7325OooO0OO oooO0OO) {
        this.executionList.HISPj7KHQ7(runnable, oooO0OO);
    }

    public final void done() {
        this.executionList.Wja3o2vx62();
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oO00OOoo.eyd3OXAZgV] */
    public C7324OooO0O0(Callable callable) {
        super(callable);
    }
}
