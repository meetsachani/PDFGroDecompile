package oOOO0O0O.o000O0;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 {
    private static final boolean DEBUG = false;
    private static float sEpsilon = 0.001f;
    public int HISPj7KHQ7 = 0;
    public final R7N8DF4OVS Wja3o2vx62;
    private int[] mArrayIndices = new int[8];
    private int[] mArrayNextIndices = new int[8];
    private float[] mArrayValues = new float[8];
    private SJowARcXwM mCandidate = null;
    private boolean mDidFillOnce = false;
    private int mHead = -1;
    private int mLast = -1;
    private final Wja3o2vx62 mRow;
    private int mRowSize = 8;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, R7N8DF4OVS r7n8df4ovs) {
        this.mRow = wja3o2vx62;
        this.Wja3o2vx62 = r7n8df4ovs;
    }

    public final float BsUTWEAMAI(SJowARcXwM sJowARcXwM) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            if (this.mArrayIndices[i] == sJowARcXwM.o0000OO) {
                return this.mArrayValues[i];
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return 0.0f;
    }

    public final void DxDJysLV5r(float f) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            float[] fArr = this.mArrayValues;
            fArr[i] = fArr[i] / f;
            i = this.mArrayNextIndices[i];
            i2++;
        }
    }

    public final void HISPj7KHQ7(SJowARcXwM sJowARcXwM, float f, boolean z) {
        float f2 = sEpsilon;
        if (f <= (-f2) || f >= f2) {
            int i = this.mHead;
            if (i == -1) {
                this.mHead = 0;
                this.mArrayValues[0] = f;
                this.mArrayIndices[0] = sJowARcXwM.o0000OO;
                this.mArrayNextIndices[0] = -1;
                sJowARcXwM.o0000oO0++;
                sJowARcXwM.HISPj7KHQ7(this.mRow);
                this.HISPj7KHQ7++;
                if (!this.mDidFillOnce) {
                    int i2 = this.mLast + 1;
                    this.mLast = i2;
                    int[] iArr = this.mArrayIndices;
                    if (i2 >= iArr.length) {
                        this.mDidFillOnce = true;
                        this.mLast = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i3 = 0;
            int i4 = -1;
            while (i != -1 && i3 < this.HISPj7KHQ7) {
                int i5 = this.mArrayIndices[i];
                int i6 = sJowARcXwM.o0000OO;
                if (i5 == i6) {
                    float[] fArr = this.mArrayValues;
                    float f3 = fArr[i] + f;
                    float f4 = sEpsilon;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.mHead) {
                            this.mHead = this.mArrayNextIndices[i];
                        } else {
                            int[] iArr2 = this.mArrayNextIndices;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            sJowARcXwM.eyd3OXAZgV(this.mRow);
                        }
                        if (this.mDidFillOnce) {
                            this.mLast = i;
                        }
                        sJowARcXwM.o0000oO0--;
                        this.HISPj7KHQ7--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i4 = i;
                }
                i = this.mArrayNextIndices[i];
                i3++;
            }
            int i7 = this.mLast;
            int i8 = i7 + 1;
            if (this.mDidFillOnce) {
                int[] iArr3 = this.mArrayIndices;
                if (iArr3[i7] != -1) {
                    i7 = iArr3.length;
                }
            } else {
                i7 = i8;
            }
            int[] iArr4 = this.mArrayIndices;
            if (i7 >= iArr4.length && this.HISPj7KHQ7 < iArr4.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr5 = this.mArrayIndices;
                    if (i9 >= iArr5.length) {
                        break;
                    } else if (iArr5[i9] == -1) {
                        i7 = i9;
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            int[] iArr6 = this.mArrayIndices;
            if (i7 >= iArr6.length) {
                i7 = iArr6.length;
                int i10 = this.mRowSize * 2;
                this.mRowSize = i10;
                this.mDidFillOnce = false;
                this.mLast = i7 - 1;
                this.mArrayValues = Arrays.copyOf(this.mArrayValues, i10);
                this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.mRowSize);
                this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.mRowSize);
            }
            this.mArrayIndices[i7] = sJowARcXwM.o0000OO;
            this.mArrayValues[i7] = f;
            if (i4 != -1) {
                int[] iArr7 = this.mArrayNextIndices;
                iArr7[i7] = iArr7[i4];
                iArr7[i4] = i7;
            } else {
                this.mArrayNextIndices[i7] = this.mHead;
                this.mHead = i7;
            }
            sJowARcXwM.o0000oO0++;
            sJowARcXwM.HISPj7KHQ7(this.mRow);
            this.HISPj7KHQ7++;
            if (!this.mDidFillOnce) {
                this.mLast++;
            }
            int i11 = this.mLast;
            int[] iArr8 = this.mArrayIndices;
            if (i11 >= iArr8.length) {
                this.mDidFillOnce = true;
                this.mLast = iArr8.length - 1;
            }
        }
    }

    public final void OooO00o(SJowARcXwM sJowARcXwM, float f) {
        if (f == 0.0f) {
            OooO0O0(sJowARcXwM, true);
            return;
        }
        int i = this.mHead;
        if (i == -1) {
            this.mHead = 0;
            this.mArrayValues[0] = f;
            this.mArrayIndices[0] = sJowARcXwM.o0000OO;
            this.mArrayNextIndices[0] = -1;
            sJowARcXwM.o0000oO0++;
            sJowARcXwM.HISPj7KHQ7(this.mRow);
            this.HISPj7KHQ7++;
            if (!this.mDidFillOnce) {
                int i2 = this.mLast + 1;
                this.mLast = i2;
                int[] iArr = this.mArrayIndices;
                if (i2 >= iArr.length) {
                    this.mDidFillOnce = true;
                    this.mLast = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i3 = 0;
        int i4 = -1;
        while (i != -1 && i3 < this.HISPj7KHQ7) {
            int i5 = this.mArrayIndices[i];
            int i6 = sJowARcXwM.o0000OO;
            if (i5 == i6) {
                this.mArrayValues[i] = f;
                return;
            }
            if (i5 < i6) {
                i4 = i;
            }
            i = this.mArrayNextIndices[i];
            i3++;
        }
        int i7 = this.mLast;
        int i8 = i7 + 1;
        if (this.mDidFillOnce) {
            int[] iArr2 = this.mArrayIndices;
            if (iArr2[i7] != -1) {
                i7 = iArr2.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr3 = this.mArrayIndices;
        if (i7 >= iArr3.length && this.HISPj7KHQ7 < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.mArrayIndices;
                if (i9 >= iArr4.length) {
                    break;
                } else if (iArr4[i9] == -1) {
                    i7 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        }
        int[] iArr5 = this.mArrayIndices;
        if (i7 >= iArr5.length) {
            i7 = iArr5.length;
            int i10 = this.mRowSize * 2;
            this.mRowSize = i10;
            this.mDidFillOnce = false;
            this.mLast = i7 - 1;
            this.mArrayValues = Arrays.copyOf(this.mArrayValues, i10);
            this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.mRowSize);
            this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.mRowSize);
        }
        this.mArrayIndices[i7] = sJowARcXwM.o0000OO;
        this.mArrayValues[i7] = f;
        if (i4 != -1) {
            int[] iArr6 = this.mArrayNextIndices;
            iArr6[i7] = iArr6[i4];
            iArr6[i4] = i7;
        } else {
            this.mArrayNextIndices[i7] = this.mHead;
            this.mHead = i7;
        }
        sJowARcXwM.o0000oO0++;
        sJowARcXwM.HISPj7KHQ7(this.mRow);
        int i11 = this.HISPj7KHQ7 + 1;
        this.HISPj7KHQ7 = i11;
        if (!this.mDidFillOnce) {
            this.mLast++;
        }
        int[] iArr7 = this.mArrayIndices;
        if (i11 >= iArr7.length) {
            this.mDidFillOnce = true;
        }
        if (this.mLast >= iArr7.length) {
            this.mDidFillOnce = true;
            this.mLast = iArr7.length - 1;
        }
    }

    public final float OooO0O0(SJowARcXwM sJowARcXwM, boolean z) {
        if (this.mCandidate == sJowARcXwM) {
            this.mCandidate = null;
        }
        int i = this.mHead;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            if (this.mArrayIndices[i] == sJowARcXwM.o0000OO) {
                if (i == this.mHead) {
                    this.mHead = this.mArrayNextIndices[i];
                } else {
                    int[] iArr = this.mArrayNextIndices;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    sJowARcXwM.eyd3OXAZgV(this.mRow);
                }
                sJowARcXwM.o0000oO0--;
                this.HISPj7KHQ7--;
                this.mArrayIndices[i] = -1;
                if (this.mDidFillOnce) {
                    this.mLast = i;
                }
                return this.mArrayValues[i];
            }
            i2++;
            i3 = i;
            i = this.mArrayNextIndices[i];
        }
        return 0.0f;
    }

    public final float OooO0OO(Wja3o2vx62 wja3o2vx62, boolean z) {
        float BsUTWEAMAI = BsUTWEAMAI(wja3o2vx62.HISPj7KHQ7);
        OooO0O0(wja3o2vx62.HISPj7KHQ7, z);
        HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.DxDJysLV5r;
        int R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        for (int i = 0; i < R7N8DF4OVS; i++) {
            SJowARcXwM cWbN6pumKk = hISPj7KHQ7.cWbN6pumKk(i);
            HISPj7KHQ7(cWbN6pumKk, hISPj7KHQ7.BsUTWEAMAI(cWbN6pumKk) * BsUTWEAMAI, z);
        }
        return BsUTWEAMAI;
    }

    public final void OyIbF7L6XB() {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            float[] fArr = this.mArrayValues;
            fArr[i] = fArr[i] * -1.0f;
            i = this.mArrayNextIndices[i];
            i2++;
        }
    }

    public final int R7N8DF4OVS() {
        return this.HISPj7KHQ7;
    }

    public final float SJowARcXwM(int i) {
        int i2 = this.mHead;
        int i3 = 0;
        while (i2 != -1 && i3 < this.HISPj7KHQ7) {
            if (i3 == i) {
                return this.mArrayValues[i2];
            }
            i2 = this.mArrayNextIndices[i2];
            i3++;
        }
        return 0.0f;
    }

    public final void Wja3o2vx62() {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            SJowARcXwM sJowARcXwM = ((SJowARcXwM[]) this.Wja3o2vx62.o0000OOo)[this.mArrayIndices[i]];
            if (sJowARcXwM != null) {
                sJowARcXwM.eyd3OXAZgV(this.mRow);
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.HISPj7KHQ7 = 0;
    }

    public final SJowARcXwM cWbN6pumKk(int i) {
        int i2 = this.mHead;
        int i3 = 0;
        while (i2 != -1 && i3 < this.HISPj7KHQ7) {
            if (i3 == i) {
                return ((SJowARcXwM[]) this.Wja3o2vx62.o0000OOo)[this.mArrayIndices[i2]];
            }
            i2 = this.mArrayNextIndices[i2];
            i3++;
        }
        return null;
    }

    public final boolean eyd3OXAZgV(SJowARcXwM sJowARcXwM) {
        int i = this.mHead;
        if (i == -1) {
            return false;
        }
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            if (this.mArrayIndices[i] == sJowARcXwM.o0000OO) {
                return true;
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return false;
    }

    public final String toString() {
        int i = this.mHead;
        String str = "";
        int i2 = 0;
        while (i != -1 && i2 < this.HISPj7KHQ7) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OyIbF7L6XB(str, " -> "));
            OooOO0O.append(this.mArrayValues[i]);
            OooOO0O.append(" : ");
            StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(OooOO0O.toString());
            OooOO0O2.append(((SJowARcXwM[]) this.Wja3o2vx62.o0000OOo)[this.mArrayIndices[i]]);
            str = OooOO0O2.toString();
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return str;
    }
}
