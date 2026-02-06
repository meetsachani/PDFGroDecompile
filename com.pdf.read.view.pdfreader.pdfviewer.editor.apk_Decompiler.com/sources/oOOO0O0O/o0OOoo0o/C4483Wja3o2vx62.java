package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O0O00.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOo0o0.C4302DxDJysLV5r;
import oOOO0O0O.o0Oo0OoO.C4700SJowARcXwM;

/* renamed from: oOOO0O0O.o0OOoo0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4483Wja3o2vx62 implements OooO0OO {
    private static final int STATE_CREATED = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final int STATE_SHUT_DOWN = 2;
    private final C4473BsUTWEAMAI asynchronousMediaCodecCallback;
    private final C4474DxDJysLV5r bufferEnqueuer;
    private final MediaCodec codec;
    private boolean codecReleased;
    private int state = 0;
    private final boolean synchronizeCodecInteractionsWithQueueing;

    public C4483Wja3o2vx62(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z) {
        this.codec = mediaCodec;
        this.asynchronousMediaCodecCallback = new C4473BsUTWEAMAI(handlerThread);
        this.bufferEnqueuer = new C4474DxDJysLV5r(mediaCodec, handlerThread2);
        this.synchronizeCodecInteractionsWithQueueing = z;
    }

    public static void OooO0Oo(C4483Wja3o2vx62 wja3o2vx62, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        wja3o2vx62.asynchronousMediaCodecCallback.cWbN6pumKk(wja3o2vx62.codec);
        C3595DxDJysLV5r.OooOO0("configureCodec");
        wja3o2vx62.codec.configure(mediaFormat, surface, mediaCrypto, 0);
        C3595DxDJysLV5r.OooOo00();
        wja3o2vx62.bufferEnqueuer.SJowARcXwM();
        C3595DxDJysLV5r.OooOO0("startCodec");
        wja3o2vx62.codec.start();
        C3595DxDJysLV5r.OooOo00();
        wja3o2vx62.state = 1;
    }

    public static String OooO0o0(int i, String str) {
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

    public final void BsUTWEAMAI(Surface surface) {
        OooO0o();
        this.codec.setOutputSurface(surface);
    }

    public final ByteBuffer DxDJysLV5r(int i) {
        return this.codec.getInputBuffer(i);
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        OooO0o();
        this.codec.setParameters(bundle);
    }

    public final void OooO00o(int i, boolean z) {
        this.codec.releaseOutputBuffer(i, z);
    }

    public final ByteBuffer OooO0O0(int i) {
        return this.codec.getOutputBuffer(i);
    }

    public final void OooO0OO(int i, C4302DxDJysLV5r dxDJysLV5r, long j) {
        this.bufferEnqueuer.R7N8DF4OVS(i, dxDJysLV5r, j);
    }

    public final void OooO0o() {
        if (this.synchronizeCodecInteractionsWithQueueing) {
            try {
                this.bufferEnqueuer.Wja3o2vx62();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    public final int OyIbF7L6XB(MediaCodec.BufferInfo bufferInfo) {
        return this.asynchronousMediaCodecCallback.eyd3OXAZgV(bufferInfo);
    }

    public final void R7N8DF4OVS(C4700SJowARcXwM sJowARcXwM, Handler handler) {
        OooO0o();
        this.codec.setOnFrameRenderedListener(new HISPj7KHQ7(this, sJowARcXwM, 2), handler);
    }

    public final int SJowARcXwM() {
        return this.asynchronousMediaCodecCallback.Wja3o2vx62();
    }

    public final void Wja3o2vx62(int i, int i2, int i3, long j) {
        this.bufferEnqueuer.BsUTWEAMAI(i, i2, i3, j);
    }

    public final void cWbN6pumKk(int i, long j) {
        this.codec.releaseOutputBuffer(i, j);
    }

    public final MediaFormat eyd3OXAZgV() {
        return this.asynchronousMediaCodecCallback.R7N8DF4OVS();
    }

    public final void flush() {
        this.bufferEnqueuer.eyd3OXAZgV();
        this.codec.flush();
        this.asynchronousMediaCodecCallback.DxDJysLV5r();
        this.codec.start();
    }

    public final void release() {
        try {
            if (this.state == 1) {
                this.bufferEnqueuer.cWbN6pumKk();
                this.asynchronousMediaCodecCallback.SJowARcXwM();
            }
            this.state = 2;
            if (!this.codecReleased) {
                this.codec.release();
                this.codecReleased = true;
            }
        } catch (Throwable th) {
            if (!this.codecReleased) {
                this.codec.release();
                this.codecReleased = true;
            }
            throw th;
        }
    }

    public final void setVideoScalingMode(int i) {
        OooO0o();
        this.codec.setVideoScalingMode(i);
    }
}
