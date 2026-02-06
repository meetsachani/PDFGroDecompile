package oOOO0O0O.o000O0;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.Arrays;

public final class cWbN6pumKk extends Wja3o2vx62 {
    private static final boolean DEBUG = false;
    private static final float EPSILON = 1.0E-4f;
    public final Wja3o2vx62 R7N8DF4OVS = new Wja3o2vx62(this);
    private SJowARcXwM[] mArrayGoals = new SJowARcXwM[128];
    private int mNumGoals = 0;
    private SJowARcXwM[] mSortArray = new SJowARcXwM[128];
    private int mTableSize = 128;

    public cWbN6pumKk(R7N8DF4OVS r7n8df4ovs) {
        super(r7n8df4ovs);
    }

    public final void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        this.R7N8DF4OVS.o0000OO = sJowARcXwM;
        Arrays.fill(sJowARcXwM.o0000o0, 0.0f);
        sJowARcXwM.o0000o0[sJowARcXwM.o0000OOo] = 1.0f;
        OooO00o(sJowARcXwM);
    }

    public final void OooO00o(SJowARcXwM sJowARcXwM) {
        int i;
        int i2 = this.mNumGoals + 1;
        SJowARcXwM[] sJowARcXwMArr = this.mArrayGoals;
        if (i2 > sJowARcXwMArr.length) {
            SJowARcXwM[] sJowARcXwMArr2 = (SJowARcXwM[]) Arrays.copyOf(sJowARcXwMArr, sJowARcXwMArr.length * 2);
            this.mArrayGoals = sJowARcXwMArr2;
            this.mSortArray = (SJowARcXwM[]) Arrays.copyOf(sJowARcXwMArr2, sJowARcXwMArr2.length * 2);
        }
        SJowARcXwM[] sJowARcXwMArr3 = this.mArrayGoals;
        int i3 = this.mNumGoals;
        sJowARcXwMArr3[i3] = sJowARcXwM;
        int i4 = i3 + 1;
        this.mNumGoals = i4;
        if (i4 > 1 && sJowARcXwMArr3[i3].o0000OO > sJowARcXwM.o0000OO) {
            int i5 = 0;
            while (true) {
                i = this.mNumGoals;
                if (i5 >= i) {
                    break;
                }
                this.mSortArray[i5] = this.mArrayGoals[i5];
                i5++;
            }
            Arrays.sort(this.mSortArray, 0, i, new OyIbF7L6XB(5));
            for (int i6 = 0; i6 < this.mNumGoals; i6++) {
                this.mArrayGoals[i6] = this.mSortArray[i6];
            }
        }
        sJowARcXwM.o0000OO0 = true;
        sJowARcXwM.HISPj7KHQ7(this);
    }

    public final void OooO0O0(SJowARcXwM sJowARcXwM) {
        int i = 0;
        while (i < this.mNumGoals) {
            if (this.mArrayGoals[i] == sJowARcXwM) {
                while (true) {
                    int i2 = this.mNumGoals;
                    if (i < i2 - 1) {
                        SJowARcXwM[] sJowARcXwMArr = this.mArrayGoals;
                        int i3 = i + 1;
                        sJowARcXwMArr[i] = sJowARcXwMArr[i3];
                        i = i3;
                    } else {
                        this.mNumGoals = i2 - 1;
                        sJowARcXwM.o0000OO0 = false;
                        return;
                    }
                }
            } else {
                i++;
            }
        }
    }

    public final void OyIbF7L6XB(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, boolean z) {
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        SJowARcXwM sJowARcXwM = wja3o2vx622.HISPj7KHQ7;
        if (sJowARcXwM != null) {
            HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx622.DxDJysLV5r;
            int R7N8DF4OVS2 = hISPj7KHQ7.R7N8DF4OVS();
            for (int i = 0; i < R7N8DF4OVS2; i++) {
                SJowARcXwM cWbN6pumKk = hISPj7KHQ7.cWbN6pumKk(i);
                float SJowARcXwM = hISPj7KHQ7.SJowARcXwM(i);
                Wja3o2vx62 wja3o2vx623 = this.R7N8DF4OVS;
                wja3o2vx623.o0000OO = cWbN6pumKk;
                boolean z2 = cWbN6pumKk.o0000OO0;
                float[] fArr = sJowARcXwM.o0000o0;
                if (z2) {
                    boolean z3 = true;
                    for (int i2 = 0; i2 < 9; i2++) {
                        float[] fArr2 = ((SJowARcXwM) wja3o2vx623.o0000OO).o0000o0;
                        float f = (fArr[i2] * SJowARcXwM) + fArr2[i2];
                        fArr2[i2] = f;
                        if (Math.abs(f) < EPSILON) {
                            ((SJowARcXwM) wja3o2vx623.o0000OO).o0000o0[i2] = 0.0f;
                        } else {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        ((cWbN6pumKk) wja3o2vx623.o0000OOO).OooO0O0((SJowARcXwM) wja3o2vx623.o0000OO);
                    }
                } else {
                    for (int i3 = 0; i3 < 9; i3++) {
                        float f2 = fArr[i3];
                        if (f2 != 0.0f) {
                            float f3 = f2 * SJowARcXwM;
                            if (Math.abs(f3) < EPSILON) {
                                f3 = 0.0f;
                            }
                            ((SJowARcXwM) wja3o2vx623.o0000OO).o0000o0[i3] = f3;
                        } else {
                            ((SJowARcXwM) wja3o2vx623.o0000OO).o0000o0[i3] = 0.0f;
                        }
                    }
                    OooO00o(cWbN6pumKk);
                }
                this.Wja3o2vx62 = (wja3o2vx622.Wja3o2vx62 * SJowARcXwM) + this.Wja3o2vx62;
            }
            OooO0O0(sJowARcXwM);
        }
    }

    public final SJowARcXwM Wja3o2vx62(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.mNumGoals; i2++) {
            SJowARcXwM[] sJowARcXwMArr = this.mArrayGoals;
            SJowARcXwM sJowARcXwM = sJowARcXwMArr[i2];
            if (!zArr[sJowARcXwM.o0000OO]) {
                Wja3o2vx62 wja3o2vx62 = this.R7N8DF4OVS;
                wja3o2vx62.o0000OO = sJowARcXwM;
                int i3 = 8;
                if (i != -1) {
                    SJowARcXwM sJowARcXwM2 = sJowARcXwMArr[i];
                    while (true) {
                        if (i3 < 0) {
                            break;
                        }
                        float f = sJowARcXwM2.o0000o0[i3];
                        float f2 = ((SJowARcXwM) wja3o2vx62.o0000OO).o0000o0[i3];
                        if (f2 == f) {
                            i3--;
                        } else if (f2 >= f) {
                        }
                    }
                } else {
                    while (true) {
                        if (i3 < 0) {
                            break;
                        }
                        float f3 = ((SJowARcXwM) wja3o2vx62.o0000OO).o0000o0[i3];
                        if (f3 > 0.0f) {
                            break;
                        } else if (f3 < 0.0f) {
                            break;
                        } else {
                            i3--;
                        }
                    }
                }
                i = i2;
            }
        }
        if (i == -1) {
            return null;
        }
        return this.mArrayGoals[i];
    }

    public final void clear() {
        this.mNumGoals = 0;
        this.Wja3o2vx62 = 0.0f;
    }

    public final boolean isEmpty() {
        return this.mNumGoals == 0;
    }

    public final String toString() {
        String str = " goal -> (" + this.Wja3o2vx62 + ") : ";
        for (int i = 0; i < this.mNumGoals; i++) {
            SJowARcXwM sJowARcXwM = this.mArrayGoals[i];
            Wja3o2vx62 wja3o2vx62 = this.R7N8DF4OVS;
            wja3o2vx62.o0000OO = sJowARcXwM;
            str = str + wja3o2vx62 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return str;
    }
}
