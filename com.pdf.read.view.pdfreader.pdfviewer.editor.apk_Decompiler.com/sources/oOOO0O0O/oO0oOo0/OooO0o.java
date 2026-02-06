package oOOO0O0O.oo0oOO0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.GlUtil$GlException;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OyIbF7L6XB;

public final class OooO0o extends HandlerThread implements Handler.Callback {
    private static final int MSG_INIT = 1;
    private static final int MSG_RELEASE = 2;
    private OyIbF7L6XB eglSurfaceTexture;
    private Handler handler;
    private Error initError;
    private RuntimeException initException;
    private PlaceholderSurface surface;

    public final PlaceholderSurface HISPj7KHQ7(int i) {
        boolean z;
        start();
        Handler handler2 = new Handler(getLooper(), this);
        this.handler = handler2;
        this.eglSurfaceTexture = new OyIbF7L6XB(handler2);
        synchronized (this) {
            z = false;
            this.handler.obtainMessage(1, i, 0).sendToTarget();
            while (this.surface == null && this.initException == null && this.initError == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.initException;
        if (runtimeException == null) {
            Error error = this.initError;
            if (error == null) {
                PlaceholderSurface placeholderSurface = this.surface;
                placeholderSurface.getClass();
                return placeholderSurface;
            }
            throw error;
        }
        throw runtimeException;
    }

    public final void Wja3o2vx62(int i) {
        this.eglSurfaceTexture.getClass();
        this.eglSurfaceTexture.Wja3o2vx62(i);
        this.surface = new PlaceholderSurface(this, this.eglSurfaceTexture.HISPj7KHQ7(), i != 0);
    }

    public final void eyd3OXAZgV() {
        this.handler.getClass();
        this.handler.sendEmptyMessage(2);
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            try {
                Wja3o2vx62(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e) {
                OooO.DxDJysLV5r("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                this.initException = e;
                synchronized (this) {
                    notify();
                }
            } catch (GlUtil$GlException e2) {
                OooO.DxDJysLV5r("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                this.initException = new IllegalStateException(e2);
                synchronized (this) {
                    notify();
                }
            } catch (Error e3) {
                try {
                    OooO.DxDJysLV5r("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.initError = e3;
                    synchronized (this) {
                        notify();
                    }
                } catch (Throwable th) {
                    synchronized (this) {
                        notify();
                        throw th;
                    }
                }
            }
            return true;
        } else if (i != 2) {
            return true;
        } else {
            try {
                this.eglSurfaceTexture.getClass();
                this.eglSurfaceTexture.eyd3OXAZgV();
            } catch (Throwable th2) {
                quit();
                throw th2;
            }
            quit();
            return true;
        }
    }
}
