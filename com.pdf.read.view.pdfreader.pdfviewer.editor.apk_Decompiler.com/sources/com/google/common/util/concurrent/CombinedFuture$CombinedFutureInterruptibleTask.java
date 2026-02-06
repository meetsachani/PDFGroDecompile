package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import oOOO0O0O.o0Ooooo0.OooOO0;

abstract class CombinedFuture$CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
    private final Executor listenerExecutor;
    final /* synthetic */ OooOO0 this$0;

    public CombinedFuture$CombinedFutureInterruptibleTask(OooOO0 oooOO0, Executor executor) {
        executor.getClass();
        this.listenerExecutor = executor;
    }

    public final void afterRanInterruptiblyFailure(Throwable th) {
        int i = OooOO0.o0000OOO;
        throw null;
    }

    public final void afterRanInterruptiblySuccess(T t) {
        int i = OooOO0.o0000OOO;
        throw null;
    }

    public final void execute() {
        try {
            this.listenerExecutor.execute(this);
        } catch (RejectedExecutionException unused) {
            throw null;
        }
    }

    public final boolean isDone() {
        throw null;
    }

    public abstract void setValue(T t);
}
