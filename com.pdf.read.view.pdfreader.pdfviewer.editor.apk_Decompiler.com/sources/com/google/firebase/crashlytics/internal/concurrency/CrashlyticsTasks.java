package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00o0000.OyIbF7L6XB;

public final class CrashlyticsTasks {
    private static final Executor DIRECT = new C0758HISPj7KHQ7(2);

    private CrashlyticsTasks() {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Task lambda$race$0(TaskCompletionSource taskCompletionSource, AtomicBoolean atomicBoolean, CancellationTokenSource cancellationTokenSource, Task task) throws Exception {
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }

    public static <T> Task<T> race(Task<T> task, Task<T> task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(taskCompletionSource, 12, new AtomicBoolean(false), cancellationTokenSource);
        Executor executor = DIRECT;
        task.continueWithTask(executor, oyIbF7L6XB);
        task2.continueWithTask(executor, oyIbF7L6XB);
        return taskCompletionSource.getTask();
    }
}
