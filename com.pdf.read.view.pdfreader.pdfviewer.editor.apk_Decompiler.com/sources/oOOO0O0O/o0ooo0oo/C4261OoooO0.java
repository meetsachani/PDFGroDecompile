package oOOO0O0O.o0OOo0Oo;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OoooO0  reason: case insensitive filesystem */
public final class C4261OoooO0 extends C4240OooOOo0 {
    private static final int OUTPUT_ENCODING = 2;
    private byte[] endBuffer = C4650Oooo0o0.R7N8DF4OVS;
    private int endBufferSize;
    private int pendingTrimStartBytes;
    private boolean reconfigurationPending;
    private int trimEndFrames;
    private int trimStartFrames;
    private long trimmedFrameCount;

    public final void BsUTWEAMAI() {
        if (this.reconfigurationPending) {
            int i = this.endBufferSize;
            if (i > 0) {
                this.trimmedFrameCount += (long) (i / this.Wja3o2vx62.DxDJysLV5r);
            }
            this.endBufferSize = 0;
        }
    }

    public final void DxDJysLV5r() {
        if (this.reconfigurationPending) {
            this.reconfigurationPending = false;
            int i = this.trimEndFrames;
            int i2 = this.Wja3o2vx62.DxDJysLV5r;
            this.endBuffer = new byte[(i * i2)];
            this.pendingTrimStartBytes = this.trimStartFrames * i2;
        }
        this.endBufferSize = 0;
    }

    public final void OooO00o(int i, int i2) {
        this.trimStartFrames = i;
        this.trimEndFrames = i2;
    }

    public final void OyIbF7L6XB() {
        this.trimmedFrameCount = 0;
    }

    public final void R7N8DF4OVS() {
        this.endBuffer = C4650Oooo0o0.R7N8DF4OVS;
    }

    public final long SJowARcXwM() {
        return this.trimmedFrameCount;
    }

    public final C4231OooO0OO eyd3OXAZgV(C4231OooO0OO oooO0OO) {
        if (oooO0OO.eyd3OXAZgV == 2) {
            this.reconfigurationPending = true;
            return (this.trimStartFrames == 0 && this.trimEndFrames == 0) ? C4231OooO0OO.BsUTWEAMAI : oooO0OO;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
    }

    public final ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.endBufferSize) > 0) {
            cWbN6pumKk(i).put(this.endBuffer, 0, this.endBufferSize).flip();
            this.endBufferSize = 0;
        }
        return super.getOutput();
    }

    public final boolean isEnded() {
        return super.isEnded() && this.endBufferSize == 0;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.pendingTrimStartBytes);
            this.trimmedFrameCount += (long) (min / this.Wja3o2vx62.DxDJysLV5r);
            this.pendingTrimStartBytes -= min;
            byteBuffer.position(position + min);
            if (this.pendingTrimStartBytes <= 0) {
                int i2 = i - min;
                int length = (this.endBufferSize + i2) - this.endBuffer.length;
                ByteBuffer cWbN6pumKk = cWbN6pumKk(length);
                int OyIbF7L6XB = C4650Oooo0o0.OyIbF7L6XB(length, 0, this.endBufferSize);
                cWbN6pumKk.put(this.endBuffer, 0, OyIbF7L6XB);
                int OyIbF7L6XB2 = C4650Oooo0o0.OyIbF7L6XB(length - OyIbF7L6XB, 0, i2);
                byteBuffer.limit(byteBuffer.position() + OyIbF7L6XB2);
                cWbN6pumKk.put(byteBuffer);
                byteBuffer.limit(limit);
                int i3 = i2 - OyIbF7L6XB2;
                int i4 = this.endBufferSize - OyIbF7L6XB;
                this.endBufferSize = i4;
                byte[] bArr = this.endBuffer;
                System.arraycopy(bArr, OyIbF7L6XB, bArr, 0, i4);
                byteBuffer.get(this.endBuffer, this.endBufferSize, i3);
                this.endBufferSize += i3;
                cWbN6pumKk.flip();
            }
        }
    }
}
