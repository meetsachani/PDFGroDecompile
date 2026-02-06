package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Callable;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public ScheduledDirectTask(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public Void call() {
        this.runner = Thread.currentThread();
        try {
            this.runnable.run();
            lazySet(AbstractDirectTask.FINISHED);
            this.runner = null;
            return null;
        } catch (Throwable th) {
            C8252OooO0OO.OooOo00(th);
            throw th;
        }
    }
}
