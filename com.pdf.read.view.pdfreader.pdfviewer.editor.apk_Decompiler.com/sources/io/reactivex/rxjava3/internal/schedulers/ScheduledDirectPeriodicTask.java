package io.reactivex.rxjava3.internal.schedulers;

import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public ScheduledDirectPeriodicTask(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    public void run() {
        this.runner = Thread.currentThread();
        try {
            this.runnable.run();
            this.runner = null;
        } catch (Throwable th) {
            dispose();
            this.runner = null;
            C8252OooO0OO.OooOo00(th);
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
