package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;
import oOOO0O0O.oo0oOO0.C3534OooO0Oo;

/* renamed from: oOOO0O0O.o00O0O00.OooOo0o  reason: case insensitive filesystem */
public final class C2077OooOo0o implements C2066OooO0Oo {
    private final MediaCodec codec;
    private ByteBuffer[] inputByteBuffers;
    private ByteBuffer[] outputByteBuffers;

    public C2077OooOo0o(MediaCodec mediaCodec) {
        this.codec = mediaCodec;
        if (C1919OooOo0o.HISPj7KHQ7 < 21) {
            this.inputByteBuffers = mediaCodec.getInputBuffers();
            this.outputByteBuffers = mediaCodec.getOutputBuffers();
        }
    }

    public final void BsUTWEAMAI(Surface surface) {
        this.codec.setOutputSurface(surface);
    }

    public final ByteBuffer DxDJysLV5r(int i) {
        return C1919OooOo0o.HISPj7KHQ7 >= 21 ? this.codec.getInputBuffer(i) : this.inputByteBuffers[i];
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        this.codec.setParameters(bundle);
    }

    public final void OooO00o(int i, boolean z) {
        this.codec.releaseOutputBuffer(i, z);
    }

    public final ByteBuffer OooO0O0(int i) {
        return C1919OooOo0o.HISPj7KHQ7 >= 21 ? this.codec.getOutputBuffer(i) : this.outputByteBuffers[i];
    }

    public final void OooO0OO(C3534OooO0Oo oooO0Oo, Handler handler) {
        this.codec.setOnFrameRenderedListener(new HISPj7KHQ7(this, oooO0Oo, 1), handler);
    }

    public final int OyIbF7L6XB(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer == -3 && C1919OooOo0o.HISPj7KHQ7 < 21) {
                this.outputByteBuffers = this.codec.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    public final void R7N8DF4OVS(int i, C1926DxDJysLV5r dxDJysLV5r, long j, int i2) {
        this.codec.queueSecureInputBuffer(i, 0, dxDJysLV5r.HISPj7KHQ7(), j, i2);
    }

    public final int SJowARcXwM() {
        return this.codec.dequeueInputBuffer(0);
    }

    public final void Wja3o2vx62(int i, int i2, int i3, long j) {
        this.codec.queueInputBuffer(i, 0, i2, j, i3);
    }

    public final void cWbN6pumKk(int i, long j) {
        this.codec.releaseOutputBuffer(i, j);
    }

    public final MediaFormat eyd3OXAZgV() {
        return this.codec.getOutputFormat();
    }

    public final void flush() {
        this.codec.flush();
    }

    public final void release() {
        this.inputByteBuffers = null;
        this.outputByteBuffers = null;
        try {
            int i = C1919OooOo0o.HISPj7KHQ7;
            if (i >= 30 && i < 33) {
                this.codec.stop();
            }
        } finally {
            this.codec.release();
        }
    }

    public final void setVideoScalingMode(int i) {
        this.codec.setVideoScalingMode(i);
    }
}
