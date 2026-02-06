package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;
import oOOO0O0O.oo0oOO0.C3534OooO0Oo;

public final class DxDJysLV5r implements C2066OooO0Oo {
    private static final int STATE_CREATED = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final int STATE_SHUT_DOWN = 2;
    private final cWbN6pumKk asynchronousMediaCodecCallback;
    private final C2067OooO0o0 bufferEnqueuer;
    private final MediaCodec codec;
    private boolean codecReleased;
    private int state = 0;

    public DxDJysLV5r(MediaCodec mediaCodec, HandlerThread handlerThread, C2067OooO0o0 oooO0o0) {
        this.codec = mediaCodec;
        this.asynchronousMediaCodecCallback = new cWbN6pumKk(handlerThread);
        this.bufferEnqueuer = oooO0o0;
    }

    public static String OooO0o(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public static void OooO0o0(DxDJysLV5r dxDJysLV5r, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        dxDJysLV5r.asynchronousMediaCodecCallback.cWbN6pumKk(dxDJysLV5r.codec);
        Trace.beginSection("configureCodec");
        dxDJysLV5r.codec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        dxDJysLV5r.bufferEnqueuer.start();
        Trace.beginSection("startCodec");
        dxDJysLV5r.codec.start();
        Trace.endSection();
        dxDJysLV5r.state = 1;
    }

    public final void BsUTWEAMAI(Surface surface) {
        this.codec.setOutputSurface(surface);
    }

    public final ByteBuffer DxDJysLV5r(int i) {
        return this.codec.getInputBuffer(i);
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        this.bufferEnqueuer.HISPj7KHQ7(bundle);
    }

    public final void OooO00o(int i, boolean z) {
        this.codec.releaseOutputBuffer(i, z);
    }

    public final ByteBuffer OooO0O0(int i) {
        return this.codec.getOutputBuffer(i);
    }

    public final void OooO0OO(C3534OooO0Oo oooO0Oo, Handler handler) {
        this.codec.setOnFrameRenderedListener(new HISPj7KHQ7(this, oooO0Oo, 0), handler);
    }

    public final boolean OooO0Oo(OooO0OO oooO0OO) {
        this.asynchronousMediaCodecCallback.SJowARcXwM(oooO0OO);
        return true;
    }

    public final int OyIbF7L6XB(MediaCodec.BufferInfo bufferInfo) {
        this.bufferEnqueuer.eyd3OXAZgV();
        return this.asynchronousMediaCodecCallback.eyd3OXAZgV(bufferInfo);
    }

    public final void R7N8DF4OVS(int i, C1926DxDJysLV5r dxDJysLV5r, long j, int i2) {
        this.bufferEnqueuer.R7N8DF4OVS(i, dxDJysLV5r, j, i2);
    }

    public final int SJowARcXwM() {
        this.bufferEnqueuer.eyd3OXAZgV();
        return this.asynchronousMediaCodecCallback.Wja3o2vx62();
    }

    public final void Wja3o2vx62(int i, int i2, int i3, long j) {
        this.bufferEnqueuer.Wja3o2vx62(i, i2, i3, j);
    }

    public final void cWbN6pumKk(int i, long j) {
        this.codec.releaseOutputBuffer(i, j);
    }

    public final MediaFormat eyd3OXAZgV() {
        return this.asynchronousMediaCodecCallback.R7N8DF4OVS();
    }

    public final void flush() {
        this.bufferEnqueuer.flush();
        this.codec.flush();
        this.asynchronousMediaCodecCallback.DxDJysLV5r();
        this.codec.start();
    }

    public final void release() {
        try {
            if (this.state == 1) {
                this.bufferEnqueuer.shutdown();
                this.asynchronousMediaCodecCallback.OyIbF7L6XB();
            }
            this.state = 2;
            if (!this.codecReleased) {
                try {
                    int i = C1919OooOo0o.HISPj7KHQ7;
                    if (i >= 30 && i < 33) {
                        this.codec.stop();
                    }
                } finally {
                    this.codec.release();
                    this.codecReleased = true;
                }
            }
        } catch (Throwable th) {
            if (!this.codecReleased) {
                int i2 = C1919OooOo0o.HISPj7KHQ7;
                if (i2 >= 30 && i2 < 33) {
                    this.codec.stop();
                }
            }
            throw th;
        } finally {
            this.codec.release();
            this.codecReleased = true;
        }
    }

    public final void setVideoScalingMode(int i) {
        this.codec.setVideoScalingMode(i);
    }
}
