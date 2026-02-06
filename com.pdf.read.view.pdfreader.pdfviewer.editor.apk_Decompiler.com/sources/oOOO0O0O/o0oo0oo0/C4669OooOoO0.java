package oOOO0O0O.o0Oo0Oo0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOoO0  reason: case insensitive filesystem */
public final class C4669OooOoO0 extends Handler implements Runnable {
    private static final int MSG_FATAL_ERROR = 3;
    private static final int MSG_FINISH = 1;
    private static final int MSG_IO_EXCEPTION = 2;
    private static final int MSG_START = 0;
    private static final String TAG = "LoadTask";
    @Nullable
    private C4667OooOo0o callback;
    private boolean canceled;
    @Nullable
    private IOException currentError;
    private int errorCount;
    @Nullable
    private Thread executorThread;
    private final C4668OooOoO loadable;
    public final /* synthetic */ C4671OooOoo o0000OO;
    public final int o0000OO0;
    private volatile boolean released;
    private final long startTimeMs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4669OooOoO0(C4671OooOoo oooOoo, Looper looper, C4668OooOoO oooOoO, C4667OooOo0o oooOo0o, int i, long j) {
        super(looper);
        this.o0000OO = oooOoo;
        this.loadable = oooOoO;
        this.callback = oooOo0o;
        this.o0000OO0 = i;
        this.startTimeMs = j;
    }

    public final void HISPj7KHQ7(boolean z) {
        this.released = z;
        this.currentError = null;
        if (hasMessages(0)) {
            this.canceled = true;
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.canceled = true;
                    this.loadable.cancelLoad();
                    Thread thread = this.executorThread;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
        if (z) {
            this.o0000OO.currentTask = null;
            SystemClock.elapsedRealtime();
            C4667OooOo0o oooOo0o = this.callback;
            oooOo0o.getClass();
            oooOo0o.Wja3o2vx62(this.loadable, true);
            this.callback = null;
        }
    }

    public final void Wja3o2vx62(int i) {
        IOException iOException = this.currentError;
        if (iOException != null && this.errorCount > i) {
            throw iOException;
        }
    }

    public final void eyd3OXAZgV(long j) {
        C4671OooOoo oooOoo = this.o0000OO;
        C3607eyd3OXAZgV.OooO0Oo(oooOoo.currentTask == null);
        oooOoo.currentTask = this;
        if (j > 0) {
            sendEmptyMessageDelayed(0, j);
            return;
        }
        this.currentError = null;
        ExecutorService DxDJysLV5r = oooOoo.downloadExecutorService;
        C4669OooOoO0 HISPj7KHQ7 = oooOoo.currentTask;
        HISPj7KHQ7.getClass();
        DxDJysLV5r.execute(HISPj7KHQ7);
    }

    public final void handleMessage(Message message) {
        if (!this.released) {
            int i = message.what;
            if (i == 0) {
                this.currentError = null;
                C4671OooOoo oooOoo = this.o0000OO;
                ExecutorService DxDJysLV5r = oooOoo.downloadExecutorService;
                C4669OooOoO0 HISPj7KHQ7 = oooOoo.currentTask;
                HISPj7KHQ7.getClass();
                DxDJysLV5r.execute(HISPj7KHQ7);
            } else if (i != 3) {
                this.o0000OO.currentTask = null;
                SystemClock.elapsedRealtime();
                C4667OooOo0o oooOo0o = this.callback;
                oooOo0o.getClass();
                if (this.canceled) {
                    oooOo0o.Wja3o2vx62(this.loadable, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    try {
                        oooOo0o.R7N8DF4OVS(this.loadable);
                    } catch (RuntimeException e) {
                        C4632OooOOOo.DxDJysLV5r(TAG, "Unexpected exception handling load completed", e);
                        this.o0000OO.fatalError = new Loader$UnexpectedLoaderException(e);
                    }
                } else if (i2 == 2) {
                    IOException iOException = (IOException) message.obj;
                    this.currentError = iOException;
                    int i3 = this.errorCount + 1;
                    this.errorCount = i3;
                    OooOo HISPj7KHQ72 = oooOo0o.HISPj7KHQ7(this.loadable, iOException, i3);
                    if (HISPj7KHQ72.type == 3) {
                        this.o0000OO.fatalError = this.currentError;
                    } else if (HISPj7KHQ72.type != 2) {
                        if (HISPj7KHQ72.type == 1) {
                            this.errorCount = 1;
                        }
                        eyd3OXAZgV(HISPj7KHQ72.retryDelayMillis != C.TIME_UNSET ? HISPj7KHQ72.retryDelayMillis : (long) Math.min((this.errorCount - 1) * 1000, 5000));
                    }
                }
            } else {
                throw ((Error) message.obj);
            }
        }
    }

    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = !this.canceled;
                this.executorThread = Thread.currentThread();
            }
            if (z) {
                C3595DxDJysLV5r.OooOO0("load:".concat(this.loadable.getClass().getSimpleName()));
                this.loadable.load();
                C3595DxDJysLV5r.OooOo00();
            }
            synchronized (this) {
                this.executorThread = null;
                Thread.interrupted();
            }
            if (!this.released) {
                sendEmptyMessage(1);
            }
        } catch (IOException e) {
            if (!this.released) {
                obtainMessage(2, e).sendToTarget();
            }
        } catch (Exception e2) {
            if (!this.released) {
                C4632OooOOOo.DxDJysLV5r(TAG, "Unexpected exception loading stream", e2);
                obtainMessage(2, new Loader$UnexpectedLoaderException(e2)).sendToTarget();
            }
        } catch (OutOfMemoryError e3) {
            if (!this.released) {
                C4632OooOOOo.DxDJysLV5r(TAG, "OutOfMemory error loading stream", e3);
                obtainMessage(2, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
            }
        } catch (Error e4) {
            if (!this.released) {
                C4632OooOOOo.DxDJysLV5r(TAG, "Unexpected error loading stream", e4);
                obtainMessage(3, e4).sendToTarget();
            }
            throw e4;
        } catch (Throwable th) {
            C3595DxDJysLV5r.OooOo00();
            throw th;
        }
    }
}
