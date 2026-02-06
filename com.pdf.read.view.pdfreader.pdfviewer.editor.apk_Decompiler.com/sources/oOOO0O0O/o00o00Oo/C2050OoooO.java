package oOOO0O0O.o00O00oO;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O000o.BsUTWEAMAI;
import oOOO0O0O.o00O000o.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00oO.OoooO  reason: case insensitive filesystem */
public final class C2050OoooO extends BsUTWEAMAI {
    private static final int AVOID_TRUNCATION_FACTOR = 1000;
    private static final int DO_NOT_CHANGE_VOLUME = 3;
    private static final int FADE_IN = 2;
    private static final int FADE_OUT = 0;
    private static final int MUTE = 1;
    private static final int STATE_NOISY = 0;
    private static final int STATE_SHORTENING_SILENCE = 1;
    private int bytesPerFrame;
    private byte[] contiguousOutputBuffer;
    private boolean enabled;
    private final long maxSilenceToKeepDurationUs = 2000000;
    private byte[] maybeSilenceBuffer;
    private int maybeSilenceBufferContentsSize = 0;
    private int maybeSilenceBufferStartIndex = 0;
    private final int minVolumeToKeepPercentageWhenMuting = 10;
    private final long minimumSilenceDurationUs = 100000;
    private int outputSilenceFramesSinceNoise = 0;
    private final float silenceRetentionRatio = 0.2f;
    private final short silenceThresholdLevel = 1024;
    private long skippedFrames;
    private int state;

    public C2050OoooO() {
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        this.maybeSilenceBuffer = bArr;
        this.contiguousOutputBuffer = bArr;
    }

    public final void BsUTWEAMAI() {
        if (this.maybeSilenceBufferContentsSize > 0) {
            OooO00o(true);
            this.outputSilenceFramesSinceNoise = 0;
        }
    }

    public final void DxDJysLV5r() {
        if (isActive()) {
            Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
            int i = wja3o2vx62.Wja3o2vx62 * 2;
            this.bytesPerFrame = i;
            int i2 = ((((int) ((this.minimumSilenceDurationUs * ((long) wja3o2vx62.HISPj7KHQ7)) / 1000000)) / 2) / i) * i * 2;
            if (this.maybeSilenceBuffer.length != i2) {
                this.maybeSilenceBuffer = new byte[i2];
                this.contiguousOutputBuffer = new byte[i2];
            }
        }
        this.state = 0;
        this.skippedFrames = 0;
        this.outputSilenceFramesSinceNoise = 0;
        this.maybeSilenceBufferStartIndex = 0;
        this.maybeSilenceBufferContentsSize = 0;
    }

    public final void OooO00o(boolean z) {
        int i;
        int i2;
        int i3 = this.maybeSilenceBufferContentsSize;
        byte[] bArr = this.maybeSilenceBuffer;
        if (i3 == bArr.length || z) {
            boolean z2 = false;
            if (this.outputSilenceFramesSinceNoise == 0) {
                if (z) {
                    OooO0O0(i3, 3);
                    i = i3;
                } else {
                    C8253OooO0Oo.OooOOO0(i3 >= bArr.length / 2);
                    i = this.maybeSilenceBuffer.length / 2;
                    OooO0O0(i, 0);
                }
                i2 = i;
            } else if (z) {
                int length = i3 - (bArr.length / 2);
                int length2 = (bArr.length / 2) + length;
                int SJowARcXwM = SJowARcXwM(length) + (this.maybeSilenceBuffer.length / 2);
                OooO0O0(SJowARcXwM, 2);
                int i4 = length2;
                i2 = SJowARcXwM;
                i = i4;
            } else {
                i = i3 - (bArr.length / 2);
                i2 = SJowARcXwM(i);
                OooO0O0(i2, 1);
            }
            C8253OooO0Oo.OooOOO(i % this.bytesPerFrame == 0, "bytesConsumed is not aligned to frame size: %s" + i);
            if (i3 >= i2) {
                z2 = true;
            }
            C8253OooO0Oo.OooOOO0(z2);
            this.maybeSilenceBufferContentsSize -= i;
            int i5 = this.maybeSilenceBufferStartIndex + i;
            this.maybeSilenceBufferStartIndex = i5;
            this.maybeSilenceBufferStartIndex = i5 % this.maybeSilenceBuffer.length;
            int i6 = this.outputSilenceFramesSinceNoise;
            int i7 = this.bytesPerFrame;
            this.outputSilenceFramesSinceNoise = (i2 / i7) + i6;
            this.skippedFrames += (long) ((i - i2) / i7);
        }
    }

    public final void OooO0O0(int i, int i2) {
        int i3;
        if (i != 0) {
            boolean z = true;
            C8253OooO0Oo.OooO0oo(this.maybeSilenceBufferContentsSize >= i);
            if (i2 == 2) {
                int i4 = this.maybeSilenceBufferStartIndex;
                int i5 = this.maybeSilenceBufferContentsSize;
                int i6 = i4 + i5;
                byte[] bArr = this.maybeSilenceBuffer;
                if (i6 <= bArr.length) {
                    System.arraycopy(bArr, i6 - i, this.contiguousOutputBuffer, 0, i);
                } else {
                    int length = i5 - (bArr.length - i4);
                    if (length >= i) {
                        System.arraycopy(bArr, length - i, this.contiguousOutputBuffer, 0, i);
                    } else {
                        int i7 = i - length;
                        System.arraycopy(bArr, bArr.length - i7, this.contiguousOutputBuffer, 0, i7);
                        System.arraycopy(this.maybeSilenceBuffer, 0, this.contiguousOutputBuffer, i7, length);
                    }
                }
            } else {
                int i8 = this.maybeSilenceBufferStartIndex;
                int i9 = i8 + i;
                byte[] bArr2 = this.maybeSilenceBuffer;
                if (i9 <= bArr2.length) {
                    System.arraycopy(bArr2, i8, this.contiguousOutputBuffer, 0, i);
                } else {
                    int length2 = bArr2.length - i8;
                    System.arraycopy(bArr2, i8, this.contiguousOutputBuffer, 0, length2);
                    System.arraycopy(this.maybeSilenceBuffer, 0, this.contiguousOutputBuffer, length2, i - length2);
                }
            }
            C8253OooO0Oo.OooO(i % this.bytesPerFrame == 0, "sizeToOutput is not aligned to frame size: " + i);
            C8253OooO0Oo.OooOOO0(this.maybeSilenceBufferStartIndex < this.maybeSilenceBuffer.length);
            byte[] bArr3 = this.contiguousOutputBuffer;
            if (i % this.bytesPerFrame != 0) {
                z = false;
            }
            C8253OooO0Oo.OooO(z, "byteOutput size is not aligned to frame size " + i);
            if (i2 != 3) {
                for (int i10 = 0; i10 < i; i10 += 2) {
                    int i11 = i10 + 1;
                    byte b2 = (bArr3[i11] << 8) | (bArr3[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    if (i2 == 0) {
                        i3 = ((((i10 * 1000) / (i - 1)) * (this.minVolumeToKeepPercentageWhenMuting - 100)) / 1000) + 100;
                    } else if (i2 == 2) {
                        int i12 = this.minVolumeToKeepPercentageWhenMuting;
                        i3 = ((((i10 * 1000) * (100 - i12)) / (i - 1)) / 1000) + i12;
                    } else {
                        i3 = this.minVolumeToKeepPercentageWhenMuting;
                    }
                    int i13 = (b2 * i3) / 100;
                    if (i13 >= 32767) {
                        bArr3[i10] = -1;
                        bArr3[i11] = Byte.MAX_VALUE;
                    } else if (i13 <= -32768) {
                        bArr3[i10] = 0;
                        bArr3[i11] = Byte.MIN_VALUE;
                    } else {
                        bArr3[i10] = (byte) (i13 & 255);
                        bArr3[i11] = (byte) (i13 >> 8);
                    }
                }
            }
            cWbN6pumKk(i).put(bArr3, 0, i).flip();
        }
    }

    public final void OooO0OO(boolean z) {
        this.enabled = z;
    }

    public final long OyIbF7L6XB() {
        return this.skippedFrames;
    }

    public final void R7N8DF4OVS() {
        this.enabled = false;
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        this.maybeSilenceBuffer = bArr;
        this.contiguousOutputBuffer = bArr;
    }

    public final int SJowARcXwM(int i) {
        int length = ((((int) ((this.maxSilenceToKeepDurationUs * ((long) this.Wja3o2vx62.HISPj7KHQ7)) / 1000000)) - this.outputSilenceFramesSinceNoise) * this.bytesPerFrame) - (this.maybeSilenceBuffer.length / 2);
        C8253OooO0Oo.OooOOO0(length >= 0);
        int i2 = this.bytesPerFrame;
        return (((int) Math.min((((float) i) * this.silenceRetentionRatio) + 0.5f, (float) length)) / i2) * i2;
    }

    public final Wja3o2vx62 eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.eyd3OXAZgV == 2) {
            return wja3o2vx62.HISPj7KHQ7 == -1 ? Wja3o2vx62.BsUTWEAMAI : wja3o2vx62;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(wja3o2vx62);
    }

    public final boolean isActive() {
        return super.isActive() && this.enabled;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        int position;
        int limit;
        while (byteBuffer.hasRemaining() && !Wja3o2vx62()) {
            int i = this.state;
            boolean z = true;
            if (i == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.maybeSilenceBuffer.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) > this.silenceThresholdLevel) {
                        int i2 = this.bytesPerFrame;
                        position = ((limit3 / i2) * i2) + i2;
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.state = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    cWbN6pumKk(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else if (i == 1) {
                C8253OooO0Oo.OooOOO0(this.maybeSilenceBufferStartIndex < this.maybeSilenceBuffer.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) > this.silenceThresholdLevel) {
                        int i3 = this.bytesPerFrame;
                        limit = (position2 / i3) * i3;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i4 = this.maybeSilenceBufferStartIndex;
                int i5 = this.maybeSilenceBufferContentsSize;
                int i6 = i4 + i5;
                byte[] bArr = this.maybeSilenceBuffer;
                if (i6 < bArr.length) {
                    i4 = bArr.length;
                } else {
                    i6 = i5 - (bArr.length - i4);
                }
                int i7 = i4 - i6;
                boolean z2 = limit < limit4;
                int min = Math.min(position3, i7);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.maybeSilenceBuffer, i6, min);
                int i8 = this.maybeSilenceBufferContentsSize + min;
                this.maybeSilenceBufferContentsSize = i8;
                C8253OooO0Oo.OooOOO0(i8 <= this.maybeSilenceBuffer.length);
                if (!z2 || position3 >= i7) {
                    z = false;
                }
                OooO00o(z);
                if (z) {
                    this.state = 0;
                    this.outputSilenceFramesSinceNoise = 0;
                }
                byteBuffer.limit(limit4);
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
