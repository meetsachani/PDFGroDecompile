package com.facebook.internal;

import com.facebook.FacebookSdk;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LockOnGetVariable<T> {
    @Nullable
    private CountDownLatch initLatch;
    @Nullable
    private T storedValue;

    public LockOnGetVariable(T t) {
        this.storedValue = t;
    }

    public static void HISPj7KHQ7(LockOnGetVariable lockOnGetVariable, Callable callable) {
        C8255OooO0o0.OooOOO0(lockOnGetVariable, "this$0");
        C8255OooO0o0.OooOOO0(callable, "$callable");
        try {
            lockOnGetVariable.storedValue = callable.call();
        } finally {
            CountDownLatch countDownLatch = lockOnGetVariable.initLatch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    @Nullable
    public final T getValue() {
        CountDownLatch countDownLatch = this.initLatch;
        if (countDownLatch != null) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        return this.storedValue;
    }

    public LockOnGetVariable(@NotNull Callable<T> callable) {
        C8255OooO0o0.OooOOO0(callable, "callable");
        this.initLatch = new CountDownLatch(1);
        FacebookSdk.getExecutor().execute(new FutureTask(new OooOO0(0, this, callable)));
    }
}
