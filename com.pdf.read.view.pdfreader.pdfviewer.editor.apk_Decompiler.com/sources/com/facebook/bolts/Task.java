package com.facebook.bolts;

import com.facebook.HISPj7KHQ7;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.bolts.BoltsExecutors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Task<TResult> {
    @NotNull
    public static final ExecutorService BACKGROUND_EXECUTOR;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Executor IMMEDIATE_EXECUTOR;
    /* access modifiers changed from: private */
    @NotNull
    public static final Task<?> TASK_CANCELLED = new Task<>(0);
    /* access modifiers changed from: private */
    @NotNull
    public static final Task<Boolean> TASK_FALSE = new Task<>(Boolean.FALSE);
    /* access modifiers changed from: private */
    @NotNull
    public static final Task<?> TASK_NULL = new Task<>((Boolean) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Task<Boolean> TASK_TRUE = new Task<>(Boolean.TRUE);
    @NotNull
    public static final Executor UI_THREAD_EXECUTOR = AndroidExecutors.Companion.uiThread();
    /* access modifiers changed from: private */
    @Nullable
    public static volatile UnobservedExceptionHandler unobservedExceptionHandler;
    private boolean cancelledField;
    private boolean completeField;
    private final Condition condition;
    @Nullable
    private List<Continuation<TResult, Void>> continuations = new ArrayList();
    @Nullable
    private Exception errorField;
    private boolean errorHasBeenObserved;
    @NotNull
    private final ReentrantLock lock;
    @Nullable
    private TResult resultField;
    @Nullable
    private UnobservedErrorNotifier unobservedErrorNotifier;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final void access$completeAfterTask(Companion companion, TaskCompletionSource taskCompletionSource, Continuation continuation, Task task, Executor executor, CancellationToken cancellationToken) {
            companion.getClass();
            try {
                executor.execute(new R7N8DF4OVS(cancellationToken, taskCompletionSource, continuation, task, 0));
            } catch (Exception e) {
                taskCompletionSource.setError(new ExecutorException(e));
            }
        }

        public static final void access$completeImmediately(Companion companion, TaskCompletionSource taskCompletionSource, Continuation continuation, Task task, Executor executor, CancellationToken cancellationToken) {
            companion.getClass();
            try {
                executor.execute(new R7N8DF4OVS(cancellationToken, taskCompletionSource, continuation, task, 1));
            } catch (Exception e) {
                taskCompletionSource.setError(new ExecutorException(e));
            }
        }

        @NotNull
        public final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @NotNull Executor executor) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            C8255OooO0o0.OooOOO0(executor, "executor");
            return call(callable, executor, (CancellationToken) null);
        }

        @NotNull
        public final <TResult> Task<TResult> callInBackground(@NotNull Callable<TResult> callable) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            return call(callable, Task.BACKGROUND_EXECUTOR, (CancellationToken) null);
        }

        @NotNull
        public final <TResult> Task<TResult> cancelled() {
            Task<TResult> access$getTASK_CANCELLED$cp = Task.TASK_CANCELLED;
            C8255OooO0o0.OooOO0O(access$getTASK_CANCELLED$cp, "null cannot be cast to non-null type com.facebook.bolts.Task<TResult of com.facebook.bolts.Task.Companion.cancelled>");
            return access$getTASK_CANCELLED$cp;
        }

        @NotNull
        public final Task<Void> delay(long j) {
            return delay$facebook_bolts_release(j, BoltsExecutors.Companion.scheduled$facebook_bolts_release(), (CancellationToken) null);
        }

        @NotNull
        public final Task<Void> delay$facebook_bolts_release(long j, @NotNull ScheduledExecutorService scheduledExecutorService, @Nullable CancellationToken cancellationToken) {
            C8255OooO0o0.OooOOO0(scheduledExecutorService, "executor");
            if (cancellationToken != null && cancellationToken.isCancellationRequested()) {
                return cancelled();
            }
            if (j <= 0) {
                return forResult((Object) null);
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new DxDJysLV5r(taskCompletionSource, 3), j, TimeUnit.MILLISECONDS);
            if (cancellationToken != null) {
                cancellationToken.register(new HISPj7KHQ7(6, schedule, taskCompletionSource));
            }
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<TResult> forError(@Nullable Exception exc) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setError(exc);
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<TResult> forResult(@Nullable TResult tresult) {
            if (tresult == null) {
                Task<TResult> access$getTASK_NULL$cp = Task.TASK_NULL;
                C8255OooO0o0.OooOO0O(access$getTASK_NULL$cp, "null cannot be cast to non-null type com.facebook.bolts.Task<TResult of com.facebook.bolts.Task.Companion.forResult>");
                return access$getTASK_NULL$cp;
            } else if (tresult instanceof Boolean) {
                Task<TResult> access$getTASK_TRUE$cp = ((Boolean) tresult).booleanValue() ? Task.TASK_TRUE : Task.TASK_FALSE;
                C8255OooO0o0.OooOO0O(access$getTASK_TRUE$cp, "null cannot be cast to non-null type com.facebook.bolts.Task<TResult of com.facebook.bolts.Task.Companion.forResult>");
                return access$getTASK_TRUE$cp;
            } else {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                taskCompletionSource.setResult(tresult);
                return taskCompletionSource.getTask();
            }
        }

        @Nullable
        public final UnobservedExceptionHandler getUnobservedExceptionHandler() {
            return Task.unobservedExceptionHandler;
        }

        public final void setUnobservedExceptionHandler(@Nullable UnobservedExceptionHandler unobservedExceptionHandler) {
            Task.unobservedExceptionHandler = unobservedExceptionHandler;
        }

        @NotNull
        public final Task<Void> whenAll(@NotNull Collection<? extends Task<?>> collection) {
            C8255OooO0o0.OooOOO0(collection, "tasks");
            if (collection.isEmpty()) {
                return forResult((Object) null);
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = new ReentrantLock();
            AtomicInteger atomicInteger = new AtomicInteger(collection.size());
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            for (Task task : collection) {
                C8255OooO0o0.OooOO0O(task, "null cannot be cast to non-null type com.facebook.bolts.Task<kotlin.Any>");
                task.continueWith(new OyIbF7L6XB(reentrantLock, atomicBoolean, atomicInteger, arrayList, taskCompletionSource));
            }
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<List<TResult>> whenAllResult(@NotNull Collection<Task<TResult>> collection) {
            C8255OooO0o0.OooOOO0(collection, "tasks");
            return whenAll(collection).onSuccess(new Task$Companion$whenAllResult$1(collection));
        }

        @NotNull
        public final Task<Task<?>> whenAny(@NotNull Collection<? extends Task<?>> collection) {
            C8255OooO0o0.OooOOO0(collection, "tasks");
            if (collection.isEmpty()) {
                return forResult((Object) null);
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            for (Task task : collection) {
                C8255OooO0o0.OooOO0O(task, "null cannot be cast to non-null type com.facebook.bolts.Task<kotlin.Any>");
                task.continueWith(new cWbN6pumKk(atomicBoolean, taskCompletionSource, 1));
            }
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<Task<TResult>> whenAnyResult(@NotNull Collection<Task<TResult>> collection) {
            C8255OooO0o0.OooOOO0(collection, "tasks");
            if (collection.isEmpty()) {
                return forResult((Object) null);
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            for (Task<TResult> continueWith : collection) {
                continueWith.continueWith(new cWbN6pumKk(atomicBoolean, taskCompletionSource, 0));
            }
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            C8255OooO0o0.OooOOO0(executor, "executor");
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                executor.execute(new SJowARcXwM(cancellationToken, 0, taskCompletionSource, callable));
            } catch (Exception e) {
                taskCompletionSource.setError(new ExecutorException(e));
            }
            return taskCompletionSource.getTask();
        }

        @NotNull
        public final <TResult> Task<TResult> callInBackground(@NotNull Callable<TResult> callable, @Nullable CancellationToken cancellationToken) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            return call(callable, Task.BACKGROUND_EXECUTOR, cancellationToken);
        }

        @NotNull
        public final Task<Void> delay(long j, @Nullable CancellationToken cancellationToken) {
            return delay$facebook_bolts_release(j, BoltsExecutors.Companion.scheduled$facebook_bolts_release(), cancellationToken);
        }

        @NotNull
        public final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            return call(callable, Task.IMMEDIATE_EXECUTOR, (CancellationToken) null);
        }

        @NotNull
        public final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @Nullable CancellationToken cancellationToken) {
            C8255OooO0o0.OooOOO0(callable, "callable");
            return call(callable, Task.IMMEDIATE_EXECUTOR, cancellationToken);
        }
    }

    @C8197BsUTWEAMAI
    public final class TaskCompletionSource extends TaskCompletionSource<TResult> {
        public TaskCompletionSource(Task task) {
        }
    }

    public interface UnobservedExceptionHandler {
        void unobservedException(@NotNull Task<?> task, @NotNull UnobservedTaskException unobservedTaskException);
    }

    static {
        BoltsExecutors.Companion companion = BoltsExecutors.Companion;
        BACKGROUND_EXECUTOR = companion.background();
        IMMEDIATE_EXECUTOR = companion.immediate$facebook_bolts_release();
    }

    public Task() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    @NotNull
    public static final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable) {
        return Companion.call(callable);
    }

    @NotNull
    public static final <TResult> Task<TResult> callInBackground(@NotNull Callable<TResult> callable) {
        return Companion.callInBackground(callable);
    }

    @NotNull
    public static final <TResult> Task<TResult> cancelled() {
        return Companion.cancelled();
    }

    public static /* synthetic */ Task continueWhile$default(Task task, Callable callable, Continuation continuation, Executor executor, CancellationToken cancellationToken, int i, Object obj) {
        if ((i & 4) != 0) {
            executor = IMMEDIATE_EXECUTOR;
        }
        if ((i & 8) != 0) {
            cancellationToken = null;
        }
        return task.continueWhile(callable, continuation, executor, cancellationToken);
    }

    @NotNull
    public static final Task<Void> delay(long j) {
        return Companion.delay(j);
    }

    @NotNull
    public static final Task<Void> delay$facebook_bolts_release(long j, @NotNull ScheduledExecutorService scheduledExecutorService, @Nullable CancellationToken cancellationToken) {
        return Companion.delay$facebook_bolts_release(j, scheduledExecutorService, cancellationToken);
    }

    @NotNull
    public static final <TResult> Task<TResult> forError(@Nullable Exception exc) {
        return Companion.forError(exc);
    }

    @NotNull
    public static final <TResult> Task<TResult> forResult(@Nullable TResult tresult) {
        return Companion.forResult(tresult);
    }

    @Nullable
    public static final UnobservedExceptionHandler getUnobservedExceptionHandler() {
        return Companion.getUnobservedExceptionHandler();
    }

    public static final void setUnobservedExceptionHandler(@Nullable UnobservedExceptionHandler unobservedExceptionHandler2) {
        Companion.setUnobservedExceptionHandler(unobservedExceptionHandler2);
    }

    @NotNull
    public static final Task<Void> whenAll(@NotNull Collection<? extends Task<?>> collection) {
        return Companion.whenAll(collection);
    }

    @NotNull
    public static final <TResult> Task<List<TResult>> whenAllResult(@NotNull Collection<Task<TResult>> collection) {
        return Companion.whenAllResult(collection);
    }

    @NotNull
    public static final Task<Task<?>> whenAny(@NotNull Collection<? extends Task<?>> collection) {
        return Companion.whenAny(collection);
    }

    @NotNull
    public static final <TResult> Task<Task<TResult>> whenAnyResult(@NotNull Collection<Task<TResult>> collection) {
        return Companion.whenAnyResult(collection);
    }

    public final void HISPj7KHQ7() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            List<Continuation<TResult, Void>> list = this.continuations;
            if (list != null) {
                for (Continuation then : list) {
                    then.then(this);
                }
            }
            this.continuations = null;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (RuntimeException e) {
            throw e;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final <TOut> Task<TOut> cast() {
        return this;
    }

    @NotNull
    public final Task<Void> continueWhile(@NotNull Callable<Boolean> callable, @NotNull Continuation<Void, Task<Void>> continuation) {
        C8255OooO0o0.OooOOO0(callable, "predicate");
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWhile(callable, continuation, IMMEDIATE_EXECUTOR, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NotNull Continuation<TResult, TContinuationResult> continuation, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return continueWith(continuation, executor, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return continueWithTask(continuation, executor, (CancellationToken) null);
    }

    @Nullable
    public final Exception getError() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.errorField != null) {
                this.errorHasBeenObserved = true;
                UnobservedErrorNotifier unobservedErrorNotifier2 = this.unobservedErrorNotifier;
                if (unobservedErrorNotifier2 != null) {
                    unobservedErrorNotifier2.setObserved();
                    this.unobservedErrorNotifier = null;
                }
            }
            Exception exc = this.errorField;
            reentrantLock.unlock();
            return exc;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Nullable
    public final TResult getResult() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.resultField;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean isCancelled() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.cancelledField;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean isCompleted() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.completeField;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean isFaulted() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.errorField != null;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.facebook.bolts.Continuation] */
    @NotNull
    public final Task<Void> makeVoid() {
        return continueWithTask(new Object());
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccess(@NotNull Continuation<TResult, TContinuationResult> continuation, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return onSuccess(continuation, executor, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return onSuccessTask(continuation, executor, (CancellationToken) null);
    }

    /* JADX INFO: finally extract failed */
    public final boolean trySetCancelled() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.completeField) {
                reentrantLock.unlock();
                return false;
            }
            this.completeField = true;
            this.cancelledField = true;
            this.condition.signalAll();
            HISPj7KHQ7();
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean trySetError(@Nullable Exception exc) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.completeField) {
                return false;
            }
            this.completeField = true;
            this.errorField = exc;
            this.errorHasBeenObserved = false;
            this.condition.signalAll();
            HISPj7KHQ7();
            if (!this.errorHasBeenObserved && unobservedExceptionHandler != null) {
                this.unobservedErrorNotifier = new UnobservedErrorNotifier(this);
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean trySetResult(@Nullable TResult tresult) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.completeField) {
                reentrantLock.unlock();
                return false;
            }
            this.completeField = true;
            this.resultField = tresult;
            this.condition.signalAll();
            HISPj7KHQ7();
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void waitForCompletion() throws InterruptedException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!isCompleted()) {
                this.condition.await();
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public static final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @Nullable CancellationToken cancellationToken) {
        return Companion.call(callable, cancellationToken);
    }

    @NotNull
    public static final <TResult> Task<TResult> callInBackground(@NotNull Callable<TResult> callable, @Nullable CancellationToken cancellationToken) {
        return Companion.callInBackground(callable, cancellationToken);
    }

    @NotNull
    public static final Task<Void> delay(long j, @Nullable CancellationToken cancellationToken) {
        return Companion.delay(j, cancellationToken);
    }

    @NotNull
    public final Task<Void> continueWhile(@NotNull Callable<Boolean> callable, @NotNull Continuation<Void, Task<Void>> continuation, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(callable, "predicate");
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWhile(callable, continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NotNull Continuation<TResult, TContinuationResult> continuation, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        List<Continuation<TResult, Void>> list;
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean isCompleted = isCompleted();
            if (!isCompleted && (list = this.continuations) != null) {
                list.add(new DxDJysLV5r(taskCompletionSource, continuation, executor, cancellationToken, 0));
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (isCompleted) {
                Companion.access$completeImmediately(Companion, taskCompletionSource, continuation, this, executor, cancellationToken);
            }
            return taskCompletionSource.getTask();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        List<Continuation<TResult, Void>> list;
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean isCompleted = isCompleted();
            if (!isCompleted && (list = this.continuations) != null) {
                list.add(new DxDJysLV5r(taskCompletionSource, continuation, executor, cancellationToken, 1));
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (isCompleted) {
                Companion.access$completeAfterTask(Companion, taskCompletionSource, continuation, this, executor, cancellationToken);
            }
            return taskCompletionSource.getTask();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccess(@NotNull Continuation<TResult, TContinuationResult> continuation, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return continueWithTask(new eyd3OXAZgV(cancellationToken, continuation, 1), executor);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return continueWithTask(new eyd3OXAZgV(cancellationToken, continuation, 0), executor);
    }

    @NotNull
    public static final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @NotNull Executor executor) {
        return Companion.call(callable, executor);
    }

    @NotNull
    public final Task<Void> continueWhile(@NotNull Callable<Boolean> callable, @NotNull Continuation<Void, Task<Void>> continuation, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(callable, "predicate");
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        C8255OooO0o0.OooOOO0(executor, "executor");
        return makeVoid().continueWithTask(new Task$continueWhile$predicateContinuation$1(callable, continuation, executor, cancellationToken), executor);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccess(@NotNull Continuation<TResult, TContinuationResult> continuation) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return onSuccess(continuation, IMMEDIATE_EXECUTOR, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return onSuccessTask(continuation, IMMEDIATE_EXECUTOR);
    }

    @NotNull
    public static final <TResult> Task<TResult> call(@NotNull Callable<TResult> callable, @NotNull Executor executor, @Nullable CancellationToken cancellationToken) {
        return Companion.call(callable, executor, cancellationToken);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccess(@NotNull Continuation<TResult, TContinuationResult> continuation, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return onSuccess(continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return onSuccessTask(continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    public Task(Boolean bool) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        trySetResult(bool);
    }

    public final boolean waitForCompletion(long j, @NotNull TimeUnit timeUnit) throws InterruptedException {
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!isCompleted()) {
                this.condition.await(j, timeUnit);
            }
            boolean isCompleted = isCompleted();
            reentrantLock.unlock();
            return isCompleted;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public Task(int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        trySetCancelled();
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NotNull Continuation<TResult, TContinuationResult> continuation) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWith(continuation, IMMEDIATE_EXECUTOR, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWithTask(continuation, IMMEDIATE_EXECUTOR, (CancellationToken) null);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NotNull Continuation<TResult, TContinuationResult> continuation, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWith(continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    @NotNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NotNull Continuation<TResult, Task<TContinuationResult>> continuation, @Nullable CancellationToken cancellationToken) {
        C8255OooO0o0.OooOOO0(continuation, "continuation");
        return continueWithTask(continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }
}
