package com.facebook.bolts;

import com.facebook.bolts.Task;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class eyd3OXAZgV implements Continuation {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ CancellationToken Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ eyd3OXAZgV(CancellationToken cancellationToken, Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = cancellationToken;
        this.eyd3OXAZgV = obj;
    }

    public final Object then(Task task) {
        CancellationToken cancellationToken = this.Wja3o2vx62;
        Object obj = this.eyd3OXAZgV;
        switch (this.HISPj7KHQ7) {
            case 0:
                Task.Companion companion = Task.Companion;
                Continuation continuation = (Continuation) obj;
                C8255OooO0o0.OooOOO0(continuation, "$continuation");
                C8255OooO0o0.OooOOO0(task, "task");
                return (cancellationToken == null || !cancellationToken.isCancellationRequested()) ? task.isFaulted() ? Task.Companion.forError(task.getError()) : task.isCancelled() ? Task.Companion.cancelled() : task.continueWithTask(continuation) : Task.Companion.cancelled();
            case 1:
                Task.Companion companion2 = Task.Companion;
                Continuation continuation2 = (Continuation) obj;
                C8255OooO0o0.OooOOO0(continuation2, "$continuation");
                C8255OooO0o0.OooOOO0(task, "task");
                return (cancellationToken == null || !cancellationToken.isCancellationRequested()) ? task.isFaulted() ? Task.Companion.forError(task.getError()) : task.isCancelled() ? Task.Companion.cancelled() : task.continueWith(continuation2) : Task.Companion.cancelled();
            default:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                C8255OooO0o0.OooOOO0(task, "task");
                if (cancellationToken != null && cancellationToken.isCancellationRequested()) {
                    taskCompletionSource.setCancelled();
                    return null;
                } else if (task.isCancelled()) {
                    taskCompletionSource.setCancelled();
                    return null;
                } else if (task.isFaulted()) {
                    taskCompletionSource.setError(task.getError());
                    return null;
                } else {
                    taskCompletionSource.setResult(task.getResult());
                    return null;
                }
        }
    }
}
