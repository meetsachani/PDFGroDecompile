package androidx.work;

public final class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ Worker o0000OO0;

    public Wja3o2vx62(Worker worker) {
        this.o0000OO0 = worker;
    }

    public final void run() {
        Worker worker = this.o0000OO0;
        try {
            worker.mFuture.OooO00o(worker.doWork());
        } catch (Throwable th) {
            worker.mFuture.OooO0O0(th);
        }
    }
}
