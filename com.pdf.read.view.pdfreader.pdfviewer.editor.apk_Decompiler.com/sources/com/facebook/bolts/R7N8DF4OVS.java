package com.facebook.bolts;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class R7N8DF4OVS implements Runnable {
    public final /* synthetic */ CancellationToken o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ TaskCompletionSource o0000OOO;
    public final /* synthetic */ Continuation o0000OOo;
    public final /* synthetic */ Task o0000Oo0;

    public /* synthetic */ R7N8DF4OVS(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Continuation continuation, Task task, int i) {
        this.o0000OO0 = i;
        this.o0000OO = cancellationToken;
        this.o0000OOO = taskCompletionSource;
        this.o0000OOo = continuation;
        this.o0000Oo0 = task;
    }

    public final void run() {
        CancellationToken cancellationToken = this.o0000OO;
        Task task = this.o0000Oo0;
        Continuation continuation = this.o0000OOo;
        TaskCompletionSource taskCompletionSource = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                C8255OooO0o0.OooOOO0(continuation, "$continuation");
                C8255OooO0o0.OooOOO0(task, "$task");
                if (cancellationToken == null || !cancellationToken.isCancellationRequested()) {
                    try {
                        Task task2 = (Task) continuation.then(task);
                        if (task2 != null) {
                            if (task2.continueWith(new eyd3OXAZgV(cancellationToken, taskCompletionSource, 2)) != null) {
                                return;
                            }
                        }
                        taskCompletionSource.setResult(null);
                        Unit unit = Unit.INSTANCE;
                        return;
                    } catch (CancellationException unused) {
                        taskCompletionSource.setCancelled();
                        return;
                    } catch (Exception e) {
                        taskCompletionSource.setError(e);
                        return;
                    }
                } else {
                    taskCompletionSource.setCancelled();
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                C8255OooO0o0.OooOOO0(continuation, "$continuation");
                C8255OooO0o0.OooOOO0(task, "$task");
                if (cancellationToken == null || !cancellationToken.isCancellationRequested()) {
                    try {
                        taskCompletionSource.setResult(continuation.then(task));
                        return;
                    } catch (CancellationException unused2) {
                        taskCompletionSource.setCancelled();
                        return;
                    } catch (Exception e2) {
                        taskCompletionSource.setError(e2);
                        return;
                    }
                } else {
                    taskCompletionSource.setCancelled();
                    return;
                }
        }
    }
}
