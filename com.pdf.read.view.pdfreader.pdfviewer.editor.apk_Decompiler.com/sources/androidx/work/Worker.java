package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2827OooO0o;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;
import oOOO0O0O.o00o0Oo0.C2845SJowARcXwM;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class Worker extends C2827OooO0o {
    Wja3o2vx62 mFuture;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract C2828OooO0o0 doWork();

    public C2845SJowARcXwM getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooooo0.OooOoOO, java.lang.Object] */
    public C5537OooOoOO getForegroundInfoAsync() {
        ? obj = new Object();
        getBackgroundExecutor().execute(new R7N8DF4OVS(this, 8, obj, false));
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public final C5537OooOoOO startWork() {
        this.mFuture = new Object();
        getBackgroundExecutor().execute(new Wja3o2vx62(this));
        return this.mFuture;
    }
}
