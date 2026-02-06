package oOOO0O0O.o00O0Oo0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0Oo0.OooO0oO  reason: case insensitive filesystem */
public final class C2155OooO0oO extends Handler implements Runnable {
    private static final int MSG_FATAL_ERROR = 4;
    private static final int MSG_FINISH = 2;
    private static final int MSG_IO_EXCEPTION = 3;
    private static final int MSG_START = 1;
    private static final String TAG = "LoadTask";
    private C2154OooO0o0 callback;
    private boolean canceled;
    private IOException currentError;
    private int errorCount;
    private Thread executorThread;
    private final C2156OooO0oo loadable;
    public final /* synthetic */ C2158OooOO0O o0000OO;
    public final int o0000OO0;
    private volatile boolean released;
    private final long startTimeMs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2155OooO0oO(C2158OooOO0O oooOO0O, Looper looper, C2156OooO0oo oooO0oo, C2154OooO0o0 oooO0o0, int i, long j) {
        super(looper);
        this.o0000OO = oooOO0O;
        this.loadable = oooO0oo;
        this.callback = oooO0o0;
        this.o0000OO0 = i;
        this.startTimeMs = j;
    }

    public final void HISPj7KHQ7(boolean z) {
        this.released = z;
        this.currentError = null;
        if (hasMessages(1)) {
            this.canceled = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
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
            C2154OooO0o0 oooO0o0 = this.callback;
            oooO0o0.getClass();
            oooO0o0.DxDJysLV5r(this.loadable, true);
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
        C2158OooOO0O oooOO0O = this.o0000OO;
        C8253OooO0Oo.OooOOO0(oooOO0O.currentTask == null);
        oooOO0O.currentTask = this;
        if (j > 0) {
            sendEmptyMessageDelayed(1, j);
            return;
        }
        this.currentError = null;
        ExecutorService DxDJysLV5r = oooOO0O.downloadExecutorService;
        C2155OooO0oO HISPj7KHQ7 = oooOO0O.currentTask;
        HISPj7KHQ7.getClass();
        DxDJysLV5r.execute(HISPj7KHQ7);
    }

    public final void handleMessage(Message message) {
        if (!this.released) {
            int i = message.what;
            if (i == 1) {
                this.currentError = null;
                C2158OooOO0O oooOO0O = this.o0000OO;
                ExecutorService DxDJysLV5r = oooOO0O.downloadExecutorService;
                C2155OooO0oO HISPj7KHQ7 = oooOO0O.currentTask;
                HISPj7KHQ7.getClass();
                DxDJysLV5r.execute(HISPj7KHQ7);
            } else if (i != 4) {
                this.o0000OO.currentTask = null;
                SystemClock.elapsedRealtime();
                C2154OooO0o0 oooO0o0 = this.callback;
                oooO0o0.getClass();
                if (this.canceled) {
                    oooO0o0.DxDJysLV5r(this.loadable, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 2) {
                    try {
                        oooO0o0.cWbN6pumKk(this.loadable);
                    } catch (RuntimeException e) {
                        OooO.DxDJysLV5r(TAG, "Unexpected exception handling load completed", e);
                        this.o0000OO.fatalError = new Loader$UnexpectedLoaderException(e);
                    }
                } else if (i2 == 3) {
                    IOException iOException = (IOException) message.obj;
                    this.currentError = iOException;
                    int i3 = this.errorCount + 1;
                    this.errorCount = i3;
                    C2153OooO0o eyd3OXAZgV = oooO0o0.eyd3OXAZgV(this.loadable, iOException, i3);
                    if (eyd3OXAZgV.type == 3) {
                        this.o0000OO.fatalError = this.currentError;
                    } else if (eyd3OXAZgV.type != 2) {
                        if (eyd3OXAZgV.type == 1) {
                            this.errorCount = 1;
                        }
                        eyd3OXAZgV(eyd3OXAZgV.retryDelayMillis != C.TIME_UNSET ? eyd3OXAZgV.retryDelayMillis : (long) Math.min((this.errorCount - 1) * 1000, 5000));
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
                Trace.beginSection("load:".concat(this.loadable.getClass().getSimpleName()));
                this.loadable.load();
                Trace.endSection();
            }
            synchronized (this) {
                this.executorThread = null;
                Thread.interrupted();
            }
            if (!this.released) {
                sendEmptyMessage(2);
            }
        } catch (IOException e) {
            if (!this.released) {
                obtainMessage(3, e).sendToTarget();
            }
        } catch (Exception e2) {
            if (!this.released) {
                OooO.DxDJysLV5r(TAG, "Unexpected exception loading stream", e2);
                obtainMessage(3, new Loader$UnexpectedLoaderException(e2)).sendToTarget();
            }
        } catch (OutOfMemoryError e3) {
            if (!this.released) {
                OooO.DxDJysLV5r(TAG, "OutOfMemory error loading stream", e3);
                obtainMessage(3, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
            }
        } catch (Error e4) {
            if (!this.released) {
                OooO.DxDJysLV5r(TAG, "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
