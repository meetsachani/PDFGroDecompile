package com.facebook.bolts;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Task$continueWhile$predicateContinuation$1 implements Continuation<Void, Task<Void>> {
    public final /* synthetic */ Executor DxDJysLV5r;
    public final /* synthetic */ CancellationToken HISPj7KHQ7;
    public final /* synthetic */ Callable Wja3o2vx62;
    public final /* synthetic */ Continuation eyd3OXAZgV;

    public Task$continueWhile$predicateContinuation$1(Callable callable, Continuation continuation, Executor executor, CancellationToken cancellationToken) {
        this.HISPj7KHQ7 = cancellationToken;
        this.Wja3o2vx62 = callable;
        this.eyd3OXAZgV = continuation;
        this.DxDJysLV5r = executor;
    }

    @NotNull
    public Task<Void> then(@NotNull Task<Void> task) throws Exception {
        C8255OooO0o0.OooOOO0(task, "task");
        CancellationToken cancellationToken = this.HISPj7KHQ7;
        if (cancellationToken != null && cancellationToken.isCancellationRequested()) {
            return Task.Companion.cancelled();
        }
        Object call = this.Wja3o2vx62.call();
        C8255OooO0o0.OooOO0o(call, "predicate.call()");
        if (!((Boolean) call).booleanValue()) {
            return Task.Companion.forResult(null);
        }
        Task forResult = Task.Companion.forResult(null);
        Continuation continuation = this.eyd3OXAZgV;
        Executor executor = this.DxDJysLV5r;
        return forResult.onSuccessTask(continuation, executor).onSuccessTask(this, executor);
    }
}
