package oOOO0O0O.o0O0ooO;

import android.os.Handler;
import android.os.Looper;
import androidx.loader.content.ModernAsyncTask$Status;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: oOOO0O0O.o0O0ooO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C3454OooO0Oo {
    private static final int CORE_POOL_SIZE = 5;
    private static final int KEEP_ALIVE = 1;
    private static final String LOG_TAG = "AsyncTask";
    private static final int MAXIMUM_POOL_SIZE = 128;
    private static final int MESSAGE_POST_PROGRESS = 2;
    private static final int MESSAGE_POST_RESULT = 1;
    public static final ThreadPoolExecutor o0000OOO;
    private static volatile Executor sDefaultExecutor;
    private static OooO0O0 sHandler;
    private static final BlockingQueue<Runnable> sPoolWorkQueue;
    private static final ThreadFactory sThreadFactory;
    private final FutureTask<Object> mFuture;
    private volatile ModernAsyncTask$Status mStatus = ModernAsyncTask$Status.PENDING;
    private final OooO0OO mWorker;
    public final AtomicBoolean o0000OO = new AtomicBoolean();
    public final AtomicBoolean o0000OO0 = new AtomicBoolean();

    static {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS();
        sThreadFactory = r7n8df4ovs;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        sPoolWorkQueue = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, linkedBlockingQueue, r7n8df4ovs);
        o0000OOO = threadPoolExecutor;
        sDefaultExecutor = threadPoolExecutor;
    }

    public C3454OooO0Oo() {
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this);
        this.mWorker = cwbn6pumkk;
        this.mFuture = new SJowARcXwM(this, cwbn6pumkk);
    }

    public abstract void BsUTWEAMAI(Object obj);

    public abstract void DxDJysLV5r(Object obj);

    public final boolean HISPj7KHQ7() {
        this.o0000OO0.set(true);
        return this.mFuture.cancel(false);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [android.os.Handler, oOOO0O0O.o0O0ooO.OooO0O0] */
    public final void R7N8DF4OVS(Object obj) {
        OooO0O0 oooO0O0;
        synchronized (C3454OooO0Oo.class) {
            try {
                if (sHandler == null) {
                    sHandler = new Handler(Looper.getMainLooper());
                }
                oooO0O0 = sHandler;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        oooO0O0.obtainMessage(1, new OooO00o(this, obj)).sendToTarget();
    }

    public final void Wja3o2vx62(Executor executor) {
        if (this.mStatus != ModernAsyncTask$Status.PENDING) {
            int i = OyIbF7L6XB.HISPj7KHQ7[this.mStatus.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i != 2) {
                throw new IllegalStateException("We should never reach this state");
            } else {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        } else {
            this.mStatus = ModernAsyncTask$Status.RUNNING;
            this.mWorker.o0000OO0 = null;
            executor.execute(this.mFuture);
        }
    }

    public final void eyd3OXAZgV(Object obj) {
        if (this.o0000OO0.get()) {
            DxDJysLV5r(obj);
        } else {
            BsUTWEAMAI(obj);
        }
        this.mStatus = ModernAsyncTask$Status.FINISHED;
    }
}
