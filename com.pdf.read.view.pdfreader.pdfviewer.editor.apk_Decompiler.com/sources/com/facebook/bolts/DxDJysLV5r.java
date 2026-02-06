package com.facebook.bolts;

import com.facebook.bolts.Task;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class DxDJysLV5r implements Continuation {
    public final /* synthetic */ CancellationToken BsUTWEAMAI;
    public final /* synthetic */ Executor DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ TaskCompletionSource Wja3o2vx62;
    public final /* synthetic */ Continuation eyd3OXAZgV;

    public /* synthetic */ DxDJysLV5r(TaskCompletionSource taskCompletionSource, Continuation continuation, Executor executor, CancellationToken cancellationToken, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = taskCompletionSource;
        this.eyd3OXAZgV = continuation;
        this.DxDJysLV5r = executor;
        this.BsUTWEAMAI = cancellationToken;
    }

    public final Object then(Task task) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Task.Companion companion = Task.Companion;
                TaskCompletionSource taskCompletionSource = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                Continuation continuation = this.eyd3OXAZgV;
                C8255OooO0o0.OooOOO0(continuation, "$continuation");
                Executor executor = this.DxDJysLV5r;
                C8255OooO0o0.OooOOO0(executor, "$executor");
                C8255OooO0o0.OooOOO0(task, "task");
                Task.Companion.access$completeImmediately(Task.Companion, taskCompletionSource, continuation, task, executor, this.BsUTWEAMAI);
                return null;
            default:
                Task.Companion companion2 = Task.Companion;
                TaskCompletionSource taskCompletionSource2 = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(taskCompletionSource2, "$tcs");
                Continuation continuation2 = this.eyd3OXAZgV;
                C8255OooO0o0.OooOOO0(continuation2, "$continuation");
                Executor executor2 = this.DxDJysLV5r;
                C8255OooO0o0.OooOOO0(executor2, "$executor");
                C8255OooO0o0.OooOOO0(task, "task");
                Task.Companion.access$completeAfterTask(Task.Companion, taskCompletionSource2, continuation2, task, executor2, this.BsUTWEAMAI);
                return null;
        }
    }
}
