package oOOO0O0O.o0oO0Ooo;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.o0oO0Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4819cWbN6pumKk implements ExecutorService {
    private static final String DEFAULT_SOURCE_UNLIMITED_EXECUTOR_NAME = "source-unlimited";
    private static final long KEEP_ALIVE_TIME_MS = TimeUnit.SECONDS.toMillis(10);
    private static final int MAXIMUM_AUTOMATIC_THREAD_COUNT = 4;
    private static final String TAG = "GlideExecutor";
    private static volatile int bestThreadCount;
    public static final /* synthetic */ int o0000OO0 = 0;
    private final ExecutorService delegate;

    public C4819cWbN6pumKk(ThreadPoolExecutor threadPoolExecutor) {
        this.delegate = threadPoolExecutor;
    }

    public static int HISPj7KHQ7() {
        if (bestThreadCount == 0) {
            bestThreadCount = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return bestThreadCount;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public static C4819cWbN6pumKk Wja3o2vx62() {
        return new C4819cWbN6pumKk(new ThreadPoolExecutor(0, Integer.MAX_VALUE, KEEP_ALIVE_TIME_MS, TimeUnit.MILLISECONDS, new SynchronousQueue(), new C4814BsUTWEAMAI(new Object(), DEFAULT_SOURCE_UNLIMITED_EXECUTOR_NAME, C4817R7N8DF4OVS.OooOOoo, false)));
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.delegate.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.delegate.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.delegate.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.delegate.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.delegate.isShutdown();
    }

    public final boolean isTerminated() {
        return this.delegate.isTerminated();
    }

    public final void shutdown() {
        this.delegate.shutdown();
    }

    public final List shutdownNow() {
        return this.delegate.shutdownNow();
    }

    public final Future submit(Runnable runnable) {
        return this.delegate.submit(runnable);
    }

    public final String toString() {
        return this.delegate.toString();
    }

    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.delegate.invokeAll(collection, j, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.delegate.invokeAny(collection, j, timeUnit);
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.delegate.submit(runnable, obj);
    }

    public final Future submit(Callable callable) {
        return this.delegate.submit(callable);
    }
}
