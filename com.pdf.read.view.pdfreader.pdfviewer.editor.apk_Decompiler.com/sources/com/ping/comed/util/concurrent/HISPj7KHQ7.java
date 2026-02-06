package com.ping.comed.util.concurrent;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00OOoo.C7325OooO0OO;
import oOOO0O0O.oO00OOoo.C7334eyd3OXAZgV;

public abstract class HISPj7KHQ7 implements C7323OooO00o {
    private final C7334eyd3OXAZgV executionList = new Object();
    private final AbstractFuture$Sync<Object> sync = new AbstractFuture$Sync<>();

    public final boolean DxDJysLV5r() {
        return this.sync.wasInterrupted();
    }

    public final void HISPj7KHQ7(Runnable runnable, C7325OooO0OO oooO0OO) {
        this.executionList.HISPj7KHQ7(runnable, oooO0OO);
    }

    public boolean Wja3o2vx62(Object obj) {
        boolean z = this.sync.set(obj);
        if (z) {
            this.executionList.Wja3o2vx62();
        }
        return z;
    }

    public boolean cancel(boolean z) {
        if (!this.sync.cancel(z)) {
            return false;
        }
        this.executionList.Wja3o2vx62();
        return true;
    }

    public boolean eyd3OXAZgV(Throwable th) {
        AbstractFuture$Sync<Object> abstractFuture$Sync = this.sync;
        th.getClass();
        boolean exception = abstractFuture$Sync.setException(th);
        if (exception) {
            this.executionList.Wja3o2vx62();
        }
        return exception;
    }

    public final Object get() {
        return this.sync.get();
    }

    public final boolean isCancelled() {
        return this.sync.isCancelled();
    }

    public final boolean isDone() {
        return this.sync.isDone();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.sync.get(timeUnit.toNanos(j));
    }
}
