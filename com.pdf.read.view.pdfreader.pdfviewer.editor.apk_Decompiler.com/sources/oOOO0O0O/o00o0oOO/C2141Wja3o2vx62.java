package oOOO0O0O.o00O0OOo;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O0Oo0.C2162R7N8DF4OVS;
import oOOO0O0O.o0Ooo.C5249o000O0oo;
import oOOO0O0O.o0Ooo.o0000O0;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o00O0OOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2141Wja3o2vx62 implements OooOO0O {
    private final float bandwidthFraction = 0.7f;
    private final float bufferedFractionToLiveEdgeForQualityIncrease = 0.75f;
    private final Wja3o2vx62 clock;
    private final int maxDurationForQualityDecreaseMs = 25000;
    private final int maxHeightToDiscard = 719;
    private final int maxWidthToDiscard = 1279;
    private final int minDurationForQualityIncreaseMs = 10000;
    private final int minDurationToRetainAfterDiscardMs = 25000;

    public C2141Wja3o2vx62() {
        C1914OooOOo oooOOo = Wja3o2vx62.HISPj7KHQ7;
        this.clock = oooOOo;
    }

    public final C2135OooOO0o[] HISPj7KHQ7(OooOO0[] oooOO0Arr, C2162R7N8DF4OVS r7n8df4ovs) {
        int i;
        long j;
        ImmutableList immutableList;
        C2135OooOO0o oooOO0o;
        int i2;
        int i3;
        OooOO0[] oooOO0Arr2 = oooOO0Arr;
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = 1;
            if (i5 >= oooOO0Arr2.length) {
                break;
            }
            OooOO0 oooOO0 = oooOO0Arr2[i5];
            if (oooOO0 == null || oooOO0.Wja3o2vx62.length <= 1) {
                arrayList.add((Object) null);
            } else {
                o00O0O builder = ImmutableList.builder();
                builder.OooooO0(new C2130HISPj7KHQ7(0, 0));
                arrayList.add(builder);
            }
            i5++;
        }
        int length = oooOO0Arr2.length;
        long[][] jArr = new long[length][];
        int i6 = 0;
        while (true) {
            j = -1;
            if (i6 >= oooOO0Arr2.length) {
                break;
            }
            OooOO0 oooOO02 = oooOO0Arr2[i6];
            if (oooOO02 == null) {
                jArr[i6] = new long[0];
            } else {
                int[] iArr = oooOO02.Wja3o2vx62;
                jArr[i6] = new long[iArr.length];
                for (int i7 = 0; i7 < iArr.length; i7++) {
                    long j2 = (long) oooOO02.HISPj7KHQ7.HISPj7KHQ7(iArr[i7]).OyIbF7L6XB;
                    long[] jArr2 = jArr[i6];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i7] = j2;
                }
                Arrays.sort(jArr[i6]);
            }
            i6++;
        }
        int[] iArr2 = new int[length];
        long[] jArr3 = new long[length];
        for (int i8 = 0; i8 < length; i8++) {
            long[] jArr4 = jArr[i8];
            jArr3[i8] = jArr4.length == 0 ? 0 : jArr4[0];
        }
        C2143eyd3OXAZgV.DxDJysLV5r(arrayList, jArr3);
        o0000O0 Wja3o2vx62 = C5249o000O0oo.HISPj7KHQ7().HISPj7KHQ7().Wja3o2vx62();
        int i9 = 0;
        while (i9 < length) {
            long[] jArr5 = jArr[i9];
            if (jArr5.length <= i) {
                i3 = i4;
                i2 = length;
            } else {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i10 = i4;
                while (true) {
                    long[] jArr6 = jArr[i9];
                    double d = 0.0d;
                    if (i10 >= jArr6.length) {
                        break;
                    }
                    int i11 = length;
                    long j3 = jArr6[i10];
                    if (j3 != j) {
                        d = Math.log((double) j3);
                    }
                    dArr[i10] = d;
                    i10++;
                    length = i11;
                }
                i2 = length;
                int i12 = length2 - 1;
                double d2 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d3 = dArr[i13];
                    i13++;
                    Wja3o2vx62.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i13]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i9));
                }
                i3 = 0;
            }
            i9++;
            i4 = i3;
            length = i2;
            i = 1;
            j = -1;
        }
        int i14 = i4;
        ImmutableList copyOf = ImmutableList.copyOf(Wja3o2vx62.values());
        for (int i15 = i14; i15 < copyOf.size(); i15++) {
            int intValue = ((Integer) copyOf.get(i15)).intValue();
            int i16 = iArr2[intValue] + 1;
            iArr2[intValue] = i16;
            jArr3[intValue] = jArr[intValue][i16];
            C2143eyd3OXAZgV.DxDJysLV5r(arrayList, jArr3);
        }
        for (int i17 = i14; i17 < oooOO0Arr2.length; i17++) {
            if (arrayList.get(i17) != null) {
                jArr3[i17] = jArr3[i17] * 2;
            }
        }
        C2143eyd3OXAZgV.DxDJysLV5r(arrayList, jArr3);
        o00O0O builder2 = ImmutableList.builder();
        while (i14 < arrayList.size()) {
            o00O0O o00o0o = (o00O0O) arrayList.get(i14);
            builder2.OooooO0(o00o0o == null ? ImmutableList.of() : o00o0o.OoooooO());
            i14++;
        }
        ImmutableList OoooooO = builder2.OoooooO();
        C2135OooOO0o[] oooOO0oArr = new C2135OooOO0o[oooOO0Arr2.length];
        char c = 0;
        int i18 = 0;
        while (i18 < oooOO0Arr2.length) {
            OooOO0 oooOO03 = oooOO0Arr2[i18];
            if (oooOO03 != null) {
                int[] iArr3 = oooOO03.Wja3o2vx62;
                if (iArr3.length != 0) {
                    if (iArr3.length == 1) {
                        oooOO0o = new OooOOO0(oooOO03.HISPj7KHQ7, iArr3[c]);
                        immutableList = OoooooO;
                    } else {
                        immutableList = OoooooO;
                        oooOO0o = new C2143eyd3OXAZgV(oooOO03.HISPj7KHQ7, iArr3, r7n8df4ovs, (long) this.minDurationForQualityIncreaseMs, (long) this.maxDurationForQualityDecreaseMs, (long) this.minDurationToRetainAfterDiscardMs, this.maxWidthToDiscard, this.maxHeightToDiscard, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, (ImmutableList) OoooooO.get(i18), this.clock);
                    }
                    oooOO0oArr[i18] = oooOO0o;
                    i18++;
                    oooOO0Arr2 = oooOO0Arr;
                    OoooooO = immutableList;
                    c = 0;
                }
            }
            immutableList = OoooooO;
            i18++;
            oooOO0Arr2 = oooOO0Arr;
            OoooooO = immutableList;
            c = 0;
        }
        return oooOO0oArr;
    }
}
