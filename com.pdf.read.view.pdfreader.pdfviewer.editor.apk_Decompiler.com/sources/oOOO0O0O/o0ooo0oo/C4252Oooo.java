package oOOO0O0O.o0OOo0Oo;

import java.nio.ShortBuffer;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo  reason: case insensitive filesystem */
public final class C4252Oooo {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int BYTES_PER_SAMPLE = 2;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public C4252Oooo(int i, int i2, float f, float f2, int i3) {
        this.inputSampleRateHz = i;
        this.channelCount = i2;
        this.speed = f;
        this.pitch = f2;
        this.rate = ((float) i) / ((float) i3);
        this.minPeriod = i / 400;
        int i4 = i / 65;
        this.maxPeriod = i4;
        int i5 = i4 * 2;
        this.maxRequiredFrameCount = i5;
        this.downSampleBuffer = new short[i5];
        this.inputBuffer = new short[(i5 * i2)];
        this.outputBuffer = new short[(i5 * i2)];
        this.pitchBuffer = new short[(i5 * i2)];
    }

    public static void OyIbF7L6XB(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    public final void BsUTWEAMAI() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public final int DxDJysLV5r(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.channelCount;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i7 < i6 * i2) {
                i7 = i2;
                i6 = i9;
            }
            if (i9 * i5 > i8 * i2) {
                i5 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.minDiff = i6 / i7;
        this.maxDiff = i8 / i5;
        return i7;
    }

    public final void HISPj7KHQ7(short[] sArr, int i, int i2) {
        short[] eyd3OXAZgV = eyd3OXAZgV(this.outputBuffer, this.outputFrameCount, i2);
        this.outputBuffer = eyd3OXAZgV;
        int i3 = this.channelCount;
        System.arraycopy(sArr, i * i3, eyd3OXAZgV, this.outputFrameCount * i3, i3 * i2);
        this.outputFrameCount += i2;
    }

    public final void OooO00o() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.outputFrameCount;
        float f = this.speed;
        float f2 = this.pitch;
        float f3 = f / f2;
        float f4 = this.rate * f2;
        double d = (double) f3;
        float f5 = 1.0f;
        int i10 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i11 = this.inputFrameCount;
            if (i11 >= this.maxRequiredFrameCount) {
                int i12 = 0;
                while (true) {
                    int i13 = this.remainingInputToCopyFrameCount;
                    if (i13 > 0) {
                        int min = Math.min(this.maxRequiredFrameCount, i13);
                        HISPj7KHQ7(this.inputBuffer, i12, min);
                        this.remainingInputToCopyFrameCount -= min;
                        i12 += min;
                    } else {
                        short[] sArr = this.inputBuffer;
                        int i14 = this.inputSampleRateHz;
                        int i15 = i14 > 4000 ? i14 / 4000 : i10;
                        if (this.channelCount == i10 && i15 == i10) {
                            i5 = DxDJysLV5r(sArr, i12, this.minPeriod, this.maxPeriod);
                        } else {
                            Wja3o2vx62(sArr, i12, i15);
                            int DxDJysLV5r = DxDJysLV5r(this.downSampleBuffer, 0, this.minPeriod / i15, this.maxPeriod / i15);
                            if (i15 != i10) {
                                int i16 = DxDJysLV5r * i15;
                                int i17 = i15 * 4;
                                int i18 = i16 - i17;
                                int i19 = i16 + i17;
                                int i20 = this.minPeriod;
                                if (i18 < i20) {
                                    i18 = i20;
                                }
                                int i21 = this.maxPeriod;
                                if (i19 > i21) {
                                    i19 = i21;
                                }
                                if (this.channelCount == i10) {
                                    i5 = DxDJysLV5r(sArr, i12, i18, i19);
                                } else {
                                    Wja3o2vx62(sArr, i12, i10);
                                    i5 = DxDJysLV5r(this.downSampleBuffer, 0, i18, i19);
                                }
                            } else {
                                i5 = DxDJysLV5r;
                            }
                        }
                        int i22 = this.minDiff;
                        int i23 = (i22 == 0 || (i8 = this.prevPeriod) == 0 || this.maxDiff > i22 * 3 || i22 * 2 <= this.prevMinDiff * 3) ? i5 : i8;
                        this.prevMinDiff = i22;
                        this.prevPeriod = i5;
                        if (d > 1.0d) {
                            short[] sArr2 = this.inputBuffer;
                            if (f3 >= 2.0f) {
                                i7 = (int) (((float) i23) / (f3 - f5));
                            } else {
                                this.remainingInputToCopyFrameCount = (int) (((2.0f - f3) * ((float) i23)) / (f3 - f5));
                                i7 = i23;
                            }
                            short[] eyd3OXAZgV = eyd3OXAZgV(this.outputBuffer, this.outputFrameCount, i7);
                            this.outputBuffer = eyd3OXAZgV;
                            int i24 = i7;
                            short[] sArr3 = sArr2;
                            OyIbF7L6XB(i7, this.channelCount, eyd3OXAZgV, this.outputFrameCount, sArr3, i12, sArr3, i12 + i23);
                            this.outputFrameCount += i24;
                            i12 = i23 + i24 + i12;
                        } else {
                            int i25 = i23;
                            short[] sArr4 = this.inputBuffer;
                            if (f3 < 0.5f) {
                                i6 = (int) ((((float) i25) * f3) / (f5 - f3));
                            } else {
                                this.remainingInputToCopyFrameCount = (int) ((((2.0f * f3) - f5) * ((float) i25)) / (f5 - f3));
                                i6 = i25;
                            }
                            int i26 = i25 + i6;
                            short[] eyd3OXAZgV2 = eyd3OXAZgV(this.outputBuffer, this.outputFrameCount, i26);
                            this.outputBuffer = eyd3OXAZgV2;
                            int i27 = this.channelCount;
                            System.arraycopy(sArr4, i12 * i27, eyd3OXAZgV2, this.outputFrameCount * i27, i27 * i25);
                            OyIbF7L6XB(i6, this.channelCount, this.outputBuffer, this.outputFrameCount + i25, sArr4, i12 + i25, sArr4, i12);
                            this.outputFrameCount += i26;
                            i12 += i6;
                        }
                    }
                    if (this.maxRequiredFrameCount + i12 > i11) {
                        break;
                    }
                    f5 = 1.0f;
                    i10 = 1;
                }
                int i28 = this.inputFrameCount - i12;
                short[] sArr5 = this.inputBuffer;
                int i29 = this.channelCount;
                System.arraycopy(sArr5, i12 * i29, sArr5, 0, i29 * i28);
                this.inputFrameCount = i28;
            }
            f5 = 1.0f;
        } else {
            HISPj7KHQ7(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f4 != f5 && this.outputFrameCount != i9) {
            int i30 = this.inputSampleRateHz;
            int i31 = (int) (((float) i30) / f4);
            while (true) {
                if (i31 <= 16384 && i30 <= 16384) {
                    break;
                }
                i31 /= 2;
                i30 /= 2;
            }
            int i32 = this.outputFrameCount - i9;
            short[] eyd3OXAZgV3 = eyd3OXAZgV(this.pitchBuffer, this.pitchFrameCount, i32);
            this.pitchBuffer = eyd3OXAZgV3;
            short[] sArr6 = this.outputBuffer;
            int i33 = this.channelCount;
            System.arraycopy(sArr6, i9 * i33, eyd3OXAZgV3, this.pitchFrameCount * i33, i33 * i32);
            this.outputFrameCount = i9;
            this.pitchFrameCount += i32;
            int i34 = 0;
            while (true) {
                i = this.pitchFrameCount;
                i2 = i - 1;
                if (i34 >= i2) {
                    break;
                }
                while (true) {
                    i3 = this.oldRatePosition + 1;
                    int i35 = i3 * i31;
                    i4 = this.newRatePosition;
                    if (i35 <= i4 * i30) {
                        break;
                    }
                    this.outputBuffer = eyd3OXAZgV(this.outputBuffer, this.outputFrameCount, 1);
                    int i36 = 0;
                    while (true) {
                        int i37 = this.channelCount;
                        if (i36 >= i37) {
                            break;
                        }
                        short[] sArr7 = this.pitchBuffer;
                        int i38 = (i34 * i37) + i36;
                        short s = sArr7[i38];
                        short s2 = sArr7[i38 + i37];
                        int i39 = this.oldRatePosition;
                        int i40 = i39 * i31;
                        int i41 = (i39 + 1) * i31;
                        int i42 = i41 - (this.newRatePosition * i30);
                        int i43 = i41 - i40;
                        this.outputBuffer[(this.outputFrameCount * i37) + i36] = (short) ((((i43 - i42) * s2) + (s * i42)) / i43);
                        i36++;
                    }
                    this.newRatePosition++;
                    this.outputFrameCount++;
                }
                this.oldRatePosition = i3;
                if (i3 == i30) {
                    this.oldRatePosition = 0;
                    C3607eyd3OXAZgV.OooO0Oo(i4 == i31);
                    this.newRatePosition = 0;
                }
                i34++;
            }
            if (i2 != 0) {
                short[] sArr8 = this.pitchBuffer;
                int i44 = this.channelCount;
                System.arraycopy(sArr8, i2 * i44, sArr8, 0, (i - i2) * i44);
                this.pitchFrameCount -= i2;
            }
        }
    }

    public final void OooO0O0() {
        int i;
        int i2 = this.inputFrameCount;
        float f = this.speed;
        float f2 = this.pitch;
        int i3 = this.outputFrameCount + ((int) ((((((float) i2) / (f / f2)) + ((float) this.pitchFrameCount)) / (this.rate * f2)) + 0.5f));
        this.inputBuffer = eyd3OXAZgV(this.inputBuffer, i2, (this.maxRequiredFrameCount * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.maxRequiredFrameCount * 2;
            int i5 = this.channelCount;
            if (i4 >= i * i5) {
                break;
            }
            this.inputBuffer[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.inputFrameCount = i + this.inputFrameCount;
        OooO00o();
        if (this.outputFrameCount > i3) {
            this.outputFrameCount = i3;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public final void OooO0OO(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.channelCount;
        int i2 = remaining / i;
        short[] eyd3OXAZgV = eyd3OXAZgV(this.inputBuffer, this.inputFrameCount, i2);
        this.inputBuffer = eyd3OXAZgV;
        shortBuffer.get(eyd3OXAZgV, this.inputFrameCount * this.channelCount, ((i * i2) * 2) / 2);
        this.inputFrameCount += i2;
        OooO00o();
    }

    public final void R7N8DF4OVS(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * min);
        int i = this.outputFrameCount - min;
        this.outputFrameCount = i;
        short[] sArr = this.outputBuffer;
        int i2 = this.channelCount;
        System.arraycopy(sArr, min * i2, sArr, 0, i * i2);
    }

    public final int SJowARcXwM() {
        return this.inputFrameCount * this.channelCount * 2;
    }

    public final void Wja3o2vx62(short[] sArr, int i, int i2) {
        int i3 = this.maxRequiredFrameCount / i2;
        int i4 = this.channelCount;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.downSampleBuffer[i7] = (short) (i8 / i5);
        }
    }

    public final int cWbN6pumKk() {
        return this.outputFrameCount * this.channelCount * 2;
    }

    public final short[] eyd3OXAZgV(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.channelCount;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }
}
