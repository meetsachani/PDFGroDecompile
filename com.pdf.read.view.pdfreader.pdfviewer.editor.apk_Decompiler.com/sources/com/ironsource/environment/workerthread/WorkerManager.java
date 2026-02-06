package com.ironsource.environment.workerthread;

import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class WorkerManager<T> {
    List<Callable<T>> a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f4740b;

    public interface WorkEndedListener<T> {
        void onWorkCompleted(List<WorkerResult<T>> list, long j);

        void onWorkFailed(String str);
    }

    public WorkerManager(@NotNull ExecutorService executorService) {
        this.f4740b = executorService;
    }

    public void addCallable(@NotNull Callable<T> callable) {
        this.a.add(callable);
    }

    public void startWork(@NotNull WorkEndedListener<T> workEndedListener, long j, @NotNull TimeUnit timeUnit) {
        WorkerResult.Canceled canceled;
        if (this.f4740b.isShutdown()) {
            workEndedListener.onWorkFailed("can not start work, executor has been shut down");
        } else if (this.a.isEmpty()) {
            workEndedListener.onWorkFailed("can not start work, callable list is empty");
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            try {
                List<Future<T>> invokeAll = this.f4740b.invokeAll(this.a, j, timeUnit);
                for (int i = 0; i < invokeAll.size(); i++) {
                    Future future = invokeAll.get(i);
                    if (!future.isDone() || future.isCancelled()) {
                        canceled = new WorkerResult.Canceled(this.a.get(i));
                    } else {
                        try {
                            arrayList.add(new WorkerResult.Completed(future.get()));
                        } catch (CancellationException e) {
                            q9.d().a((Throwable) e);
                            canceled = new WorkerResult.Canceled(this.a.get(i));
                        } catch (InterruptedException | ExecutionException e2) {
                            q9.d().a((Throwable) e2);
                            arrayList.add(new WorkerResult.Failed(this.a.get(i), e2));
                        }
                    }
                    arrayList.add(canceled);
                }
                workEndedListener.onWorkCompleted(arrayList, System.currentTimeMillis() - currentTimeMillis);
                this.f4740b.shutdownNow();
            } catch (Exception e3) {
                q9.d().a((Throwable) e3);
                IronLog.INTERNAL.error(e3.toString());
                workEndedListener.onWorkFailed("failed to invoke callables, error= " + e3.getMessage());
                this.f4740b.shutdownNow();
            }
        }
    }
}
