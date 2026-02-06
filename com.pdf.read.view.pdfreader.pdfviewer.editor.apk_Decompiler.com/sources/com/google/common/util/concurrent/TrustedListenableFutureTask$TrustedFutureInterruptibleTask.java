package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.Oooo0;

final class TrustedListenableFutureTask$TrustedFutureInterruptibleTask extends InterruptibleTask<Object> {
    private final Callable<Object> callable;
    final /* synthetic */ Oooo0 this$0;

    public TrustedListenableFutureTask$TrustedFutureInterruptibleTask(Oooo0 oooo0, Callable<Object> callable2) {
        callable2.getClass();
        this.callable = callable2;
    }

    public void afterRanInterruptiblyFailure(Throwable th) {
        throw null;
    }

    public void afterRanInterruptiblySuccess(Object obj) {
        throw null;
    }

    public final boolean isDone() {
        throw null;
    }

    public Object runInterruptibly() throws Exception {
        return this.callable.call();
    }

    public String toPendingString() {
        return this.callable.toString();
    }
}
