package oOOO0O0O.o0OOo0Oo;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo0oo  reason: case insensitive filesystem */
public final class C4260Oooo0oo extends C4240OooOOo0 {
    private static final int STATE_MAYBE_SILENT = 1;
    private static final int STATE_NOISY = 0;
    private static final int STATE_SILENT = 2;
    private int bytesPerFrame;
    private boolean enabled;
    private boolean hasOutputNoise;
    private byte[] maybeSilenceBuffer;
    private int maybeSilenceBufferSize;
    private final long minimumSilenceDurationUs = 150000;
    private byte[] paddingBuffer;
    private final long paddingSilenceUs = 20000;
    private int paddingSize;
    private final short silenceThresholdLevel = 1024;
    private long skippedFrames;
    private int state;

    public C4260Oooo0oo() {
        byte[] bArr = C4650Oooo0o0.R7N8DF4OVS;
        this.maybeSilenceBuffer = bArr;
        this.paddingBuffer = bArr;
    }

    public final void BsUTWEAMAI() {
        int i = this.maybeSilenceBufferSize;
        if (i > 0) {
            OooO00o(this.maybeSilenceBuffer, i);
        }
        if (!this.hasOutputNoise) {
            this.skippedFrames += (long) (this.paddingSize / this.bytesPerFrame);
        }
    }

    public final void DxDJysLV5r() {
        if (this.enabled) {
            C4231OooO0OO oooO0OO = this.Wja3o2vx62;
            int i = oooO0OO.DxDJysLV5r;
            this.bytesPerFrame = i;
            long j = this.minimumSilenceDurationUs;
            int i2 = oooO0OO.HISPj7KHQ7;
            int i3 = ((int) ((j * ((long) i2)) / 1000000)) * i;
            if (this.maybeSilenceBuffer.length != i3) {
                this.maybeSilenceBuffer = new byte[i3];
            }
            int i4 = ((int) ((this.paddingSilenceUs * ((long) i2)) / 1000000)) * i;
            this.paddingSize = i4;
            if (this.paddingBuffer.length != i4) {
                this.paddingBuffer = new byte[i4];
            }
        }
        this.state = 0;
        this.skippedFrames = 0;
        this.maybeSilenceBufferSize = 0;
        this.hasOutputNoise = false;
    }

    public final void OooO00o(byte[] bArr, int i) {
        cWbN6pumKk(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.hasOutputNoise = true;
        }
    }

    public final void OooO0O0(boolean z) {
        this.enabled = z;
    }

    public final void OooO0OO(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.paddingSize);
        int i2 = this.paddingSize - min;
        System.arraycopy(bArr, i - i2, this.paddingBuffer, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.paddingBuffer, i2, min);
    }

    public final long OyIbF7L6XB() {
        return this.skippedFrames;
    }

    public final void R7N8DF4OVS() {
        this.enabled = false;
        this.paddingSize = 0;
        byte[] bArr = C4650Oooo0o0.R7N8DF4OVS;
        this.maybeSilenceBuffer = bArr;
        this.paddingBuffer = bArr;
    }

    public final int SJowARcXwM(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs(byteBuffer.getShort(position)) > this.silenceThresholdLevel) {
                int i = this.bytesPerFrame;
                return (position / i) * i;
            }
        }
        return byteBuffer.limit();
    }

    public final C4231OooO0OO eyd3OXAZgV(C4231OooO0OO oooO0OO) {
        if (oooO0OO.eyd3OXAZgV == 2) {
            return this.enabled ? oooO0OO : C4231OooO0OO.BsUTWEAMAI;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
    }

    public final boolean isActive() {
        return this.enabled;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        int position;
        while (byteBuffer.hasRemaining() && !Wja3o2vx62()) {
            int i = this.state;
            if (i == 0) {
                int limit = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.maybeSilenceBuffer.length));
                int limit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (limit2 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    } else if (Math.abs(byteBuffer.getShort(limit2)) > this.silenceThresholdLevel) {
                        int i2 = this.bytesPerFrame;
                        position = ((limit2 / i2) * i2) + i2;
                        break;
                    } else {
                        limit2 -= 2;
                    }
                }
                if (position == byteBuffer.position()) {
                    this.state = 1;
                } else {
                    byteBuffer.limit(position);
                    int remaining = byteBuffer.remaining();
                    cWbN6pumKk(remaining).put(byteBuffer).flip();
                    if (remaining > 0) {
                        this.hasOutputNoise = true;
                    }
                }
                byteBuffer.limit(limit);
            } else if (i == 1) {
                int limit3 = byteBuffer.limit();
                int SJowARcXwM = SJowARcXwM(byteBuffer);
                int position2 = SJowARcXwM - byteBuffer.position();
                byte[] bArr = this.maybeSilenceBuffer;
                int length = bArr.length;
                int i3 = this.maybeSilenceBufferSize;
                int i4 = length - i3;
                if (SJowARcXwM >= limit3 || position2 >= i4) {
                    int min = Math.min(position2, i4);
                    byteBuffer.limit(byteBuffer.position() + min);
                    byteBuffer.get(this.maybeSilenceBuffer, this.maybeSilenceBufferSize, min);
                    int i5 = this.maybeSilenceBufferSize + min;
                    this.maybeSilenceBufferSize = i5;
                    byte[] bArr2 = this.maybeSilenceBuffer;
                    if (i5 == bArr2.length) {
                        if (this.hasOutputNoise) {
                            OooO00o(bArr2, this.paddingSize);
                            this.skippedFrames += (long) ((this.maybeSilenceBufferSize - (this.paddingSize * 2)) / this.bytesPerFrame);
                        } else {
                            this.skippedFrames += (long) ((i5 - this.paddingSize) / this.bytesPerFrame);
                        }
                        OooO0OO(byteBuffer, this.maybeSilenceBuffer, this.maybeSilenceBufferSize);
                        this.maybeSilenceBufferSize = 0;
                        this.state = 2;
                    }
                    byteBuffer.limit(limit3);
                } else {
                    OooO00o(bArr, i3);
                    this.maybeSilenceBufferSize = 0;
                    this.state = 0;
                }
            } else if (i == 2) {
                int limit4 = byteBuffer.limit();
                int SJowARcXwM2 = SJowARcXwM(byteBuffer);
                byteBuffer.limit(SJowARcXwM2);
                this.skippedFrames += (long) (byteBuffer.remaining() / this.bytesPerFrame);
                OooO0OO(byteBuffer, this.paddingBuffer, this.paddingSize);
                if (SJowARcXwM2 < limit4) {
                    OooO00o(this.paddingBuffer, this.paddingSize);
                    this.state = 0;
                    byteBuffer.limit(limit4);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
