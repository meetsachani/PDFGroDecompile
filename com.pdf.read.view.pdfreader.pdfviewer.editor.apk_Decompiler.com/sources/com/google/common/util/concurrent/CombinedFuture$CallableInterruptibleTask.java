package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.OooOO0;

final class CombinedFuture$CallableInterruptibleTask extends CombinedFuture$CombinedFutureInterruptibleTask<Object> {
    private final Callable<Object> callable;
    final /* synthetic */ OooOO0 this$0;

    public CombinedFuture$CallableInterruptibleTask(OooOO0 oooOO0, Callable<Object> callable2, Executor executor) {
        super(oooOO0, executor);
        callable2.getClass();
        this.callable = callable2;
    }

    public Object runInterruptibly() throws Exception {
        return this.callable.call();
    }

    public void setValue(Object obj) {
        throw null;
    }

    public String toPendingString() {
        return this.callable.toString();
    }
}
