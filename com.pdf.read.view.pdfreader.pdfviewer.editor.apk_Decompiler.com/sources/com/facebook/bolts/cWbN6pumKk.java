package com.facebook.bolts;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements Continuation {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ AtomicBoolean Wja3o2vx62;
    public final /* synthetic */ TaskCompletionSource eyd3OXAZgV;

    public /* synthetic */ cWbN6pumKk(AtomicBoolean atomicBoolean, TaskCompletionSource taskCompletionSource, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = atomicBoolean;
        this.eyd3OXAZgV = taskCompletionSource;
    }

    public final Object then(Task task) {
        switch (this.HISPj7KHQ7) {
            case 0:
                AtomicBoolean atomicBoolean = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(atomicBoolean, "$isAnyTaskComplete");
                TaskCompletionSource taskCompletionSource = this.eyd3OXAZgV;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$firstCompleted");
                C8255OooO0o0.OooOOO0(task, "it");
                if (atomicBoolean.compareAndSet(false, true)) {
                    taskCompletionSource.setResult(task);
                    return null;
                }
                task.getError();
                return null;
            default:
                AtomicBoolean atomicBoolean2 = this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(atomicBoolean2, "$isAnyTaskComplete");
                TaskCompletionSource taskCompletionSource2 = this.eyd3OXAZgV;
                C8255OooO0o0.OooOOO0(taskCompletionSource2, "$firstCompleted");
                C8255OooO0o0.OooOOO0(task, "it");
                if (atomicBoolean2.compareAndSet(false, true)) {
                    taskCompletionSource2.setResult(task);
                    return null;
                }
                task.getError();
                return null;
        }
    }
}
