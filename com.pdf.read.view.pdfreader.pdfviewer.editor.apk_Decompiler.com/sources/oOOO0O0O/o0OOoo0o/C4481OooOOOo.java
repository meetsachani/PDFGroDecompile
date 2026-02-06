package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O0O00.HISPj7KHQ7;
import oOOO0O0O.o0OOo0o0.C4302DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0OoO.C4700SJowARcXwM;

/* renamed from: oOOO0O0O.o0OOoo0O.OooOOOo  reason: case insensitive filesystem */
public final class C4481OooOOOo implements OooO0OO {
    private final MediaCodec codec;
    @Nullable
    private ByteBuffer[] inputByteBuffers;
    @Nullable
    private ByteBuffer[] outputByteBuffers;

    public C4481OooOOOo(MediaCodec mediaCodec) {
        this.codec = mediaCodec;
        if (C4650Oooo0o0.HISPj7KHQ7 < 21) {
            this.inputByteBuffers = mediaCodec.getInputBuffers();
            this.outputByteBuffers = mediaCodec.getOutputBuffers();
        }
    }

    public final void BsUTWEAMAI(Surface surface) {
        this.codec.setOutputSurface(surface);
    }

    public final ByteBuffer DxDJysLV5r(int i) {
        return C4650Oooo0o0.HISPj7KHQ7 >= 21 ? this.codec.getInputBuffer(i) : this.inputByteBuffers[i];
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        this.codec.setParameters(bundle);
    }

    public final void OooO00o(int i, boolean z) {
        this.codec.releaseOutputBuffer(i, z);
    }

    public final ByteBuffer OooO0O0(int i) {
        return C4650Oooo0o0.HISPj7KHQ7 >= 21 ? this.codec.getOutputBuffer(i) : this.outputByteBuffers[i];
    }

    public final void OooO0OO(int i, C4302DxDJysLV5r dxDJysLV5r, long j) {
        this.codec.queueSecureInputBuffer(i, 0, dxDJysLV5r.HISPj7KHQ7(), j, 0);
    }

    public final int OyIbF7L6XB(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer == -3 && C4650Oooo0o0.HISPj7KHQ7 < 21) {
                this.outputByteBuffers = this.codec.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    public final void R7N8DF4OVS(C4700SJowARcXwM sJowARcXwM, Handler handler) {
        this.codec.setOnFrameRenderedListener(new HISPj7KHQ7(this, sJowARcXwM, 3), handler);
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
        this.codec.release();
    }

    public final void setVideoScalingMode(int i) {
        this.codec.setVideoScalingMode(i);
    }
}
