package oOOO0O0O.o00O00o0;

import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.C1903OoooOoo;
import oOOO0O0O.o00O000.C1904Ooooo00;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0OO0.C2089OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2117Ooooo0o;
import oOOO0O0O.o00O0OO0.C2126o00ooo;
import oOOO0O0O.o00O0OO0.DxDJysLV5r;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0OOo.C2137OooOOo;
import oOOO0O0O.o00O0OOo.C2138OooOOo0;
import oOOO0O0O.o00O0OOo.OooOOO;
import oOOO0O0O.o00O0OOo.OooOOOO;
import oOOO0O0O.o0Ooo.C5218Ooooooo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.OoooO00  reason: case insensitive filesystem */
public final class C1990OoooO00 {
    private static final String TAG = "MediaPeriodHolder";
    public boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public final C2089OooOo0o HISPj7KHQ7;
    public C1989OoooO0 R7N8DF4OVS;
    public final Object Wja3o2vx62;
    public boolean cWbN6pumKk;
    public final C2117Ooooo0o[] eyd3OXAZgV;
    private final boolean[] mayRetainStreamFlags;
    private final C1999Ooooo0o mediaSourceList;
    private C1990OoooO00 next;
    private final o00O0O[] rendererCapabilities;
    private long rendererPositionOffsetUs;
    private C2126o00ooo trackGroups = C2126o00ooo.Wja3o2vx62;
    private final C2138OooOOo0 trackSelector;
    private C2137OooOOo trackSelectorResult;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: oOOO0O0O.o00O0OO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: oOOO0O0O.o00O0OO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.o00O0OO0.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o00O0OO0.OooOOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1990OoooO00(oOOO0O0O.o00O00o0.o00O0O[] r8, long r9, oOOO0O0O.o00O0OOo.C2138OooOOo0 r11, oOOO0O0O.o00O0Oo0.C2163SJowARcXwM r12, oOOO0O0O.o00O00o0.C1999Ooooo0o r13, oOOO0O0O.o00O00o0.C1989OoooO0 r14, oOOO0O0O.o00O0OOo.C2137OooOOo r15) {
        /*
            r7 = this;
            r7.<init>()
            r7.rendererCapabilities = r8
            r7.rendererPositionOffsetUs = r9
            r7.trackSelector = r11
            r7.mediaSourceList = r13
            oOOO0O0O.o00O0OO0.OooOoO0 r9 = r14.HISPj7KHQ7
            java.lang.Object r10 = r9.HISPj7KHQ7
            r7.Wja3o2vx62 = r10
            r7.R7N8DF4OVS = r14
            oOOO0O0O.o00O0OO0.o00ooo r10 = oOOO0O0O.o00O0OO0.C2126o00ooo.Wja3o2vx62
            r7.trackGroups = r10
            r7.trackSelectorResult = r15
            int r10 = r8.length
            oOOO0O0O.o00O0OO0.Ooooo0o[] r10 = new oOOO0O0O.o00O0OO0.C2117Ooooo0o[r10]
            r7.eyd3OXAZgV = r10
            int r8 = r8.length
            boolean[] r8 = new boolean[r8]
            r7.mayRetainStreamFlags = r8
            long r10 = r14.Wja3o2vx62
            oOOO0O0O.o00O0OO0.OooOOo0 r1 = r13.BsUTWEAMAI(r9, r12, r10)
            long r5 = r14.DxDJysLV5r
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 == 0) goto L_0x003e
            oOOO0O0O.o00O0OO0.DxDJysLV5r r8 = new oOOO0O0O.o00O0OO0.DxDJysLV5r
            r2 = 1
            r3 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r5)
            r1 = r8
        L_0x003e:
            r7.HISPj7KHQ7 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1990OoooO00.<init>(oOOO0O0O.o00O00o0.o00O0O[], long, oOOO0O0O.o00O0OOo.OooOOo0, oOOO0O0O.o00O0Oo0.SJowARcXwM, oOOO0O0O.o00O00o0.Ooooo0o, oOOO0O0O.o00O00o0.OoooO0, oOOO0O0O.o00O0OOo.OooOOo):void");
    }

    public final void BsUTWEAMAI() {
        if (this.next == null) {
            int i = 0;
            while (true) {
                C2137OooOOo oooOOo = this.trackSelectorResult;
                if (i < oooOOo.HISPj7KHQ7) {
                    boolean Wja3o2vx622 = oooOOo.Wja3o2vx62(i);
                    C2135OooOO0o oooOO0o = this.trackSelectorResult.eyd3OXAZgV[i];
                    if (Wja3o2vx622 && oooOO0o != null) {
                        oooOO0o.enable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void DxDJysLV5r() {
        if (this.next == null) {
            int i = 0;
            while (true) {
                C2137OooOOo oooOOo = this.trackSelectorResult;
                if (i < oooOOo.HISPj7KHQ7) {
                    boolean Wja3o2vx622 = oooOOo.Wja3o2vx62(i);
                    C2135OooOO0o oooOO0o = this.trackSelectorResult.eyd3OXAZgV[i];
                    if (Wja3o2vx622 && oooOO0o != null) {
                        oooOO0o.disable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final long HISPj7KHQ7(C2137OooOOo oooOOo, long j) {
        return Wja3o2vx62(oooOOo, j, false, new boolean[this.rendererCapabilities.length]);
    }

    public final void OooO(long j) {
        this.rendererPositionOffsetUs = j;
    }

    public final C2126o00ooo OooO00o() {
        return this.trackGroups;
    }

    public final C2137OooOOo OooO0O0() {
        return this.trackSelectorResult;
    }

    public final void OooO0OO(float f, C1898OoooOO0 ooooOO0) {
        this.DxDJysLV5r = true;
        this.trackGroups = this.HISPj7KHQ7.getTrackGroups();
        C2137OooOOo OooO0oO = OooO0oO(f, ooooOO0);
        C1989OoooO0 ooooO0 = this.R7N8DF4OVS;
        long j = ooooO0.Wja3o2vx62;
        long j2 = ooooO0.BsUTWEAMAI;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0, j2 - 1);
        }
        long HISPj7KHQ72 = HISPj7KHQ7(OooO0oO, j);
        long j3 = this.rendererPositionOffsetUs;
        C1989OoooO0 ooooO02 = this.R7N8DF4OVS;
        this.rendererPositionOffsetUs = (ooooO02.Wja3o2vx62 - HISPj7KHQ72) + j3;
        this.R7N8DF4OVS = ooooO02.Wja3o2vx62(HISPj7KHQ72);
    }

    public final boolean OooO0Oo() {
        return this.DxDJysLV5r && (!this.BsUTWEAMAI || this.HISPj7KHQ7.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public final void OooO0o() {
        DxDJysLV5r();
        C1999Ooooo0o ooooo0o = this.mediaSourceList;
        C2089OooOo0o oooOo0o = this.HISPj7KHQ7;
        try {
            if (oooOo0o instanceof DxDJysLV5r) {
                ooooo0o.OooO0o(((DxDJysLV5r) oooOo0o).o0000OO0);
            } else {
                ooooo0o.OooO0o(oooOo0o);
            }
        } catch (RuntimeException e) {
            OooO.DxDJysLV5r(TAG, "Period release failed.", e);
        }
    }

    public final void OooO0o0(long j) {
        C8253OooO0Oo.OooOOO0(this.next == null);
        if (this.DxDJysLV5r) {
            this.HISPj7KHQ7.reevaluateBuffer(j - this.rendererPositionOffsetUs);
        }
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [oOOO0O0O.o0Ooo.o00O0O, oOOO0O0O.o0Ooo.Ooooooo] */
    public final C2137OooOOo OooO0oO(float f, C1898OoooOO0 ooooOO0) {
        C2135OooOO0o[] oooOO0oArr;
        boolean z;
        boolean z2;
        C2126o00ooo o00ooo;
        int i;
        int[] iArr;
        C2138OooOOo0 oooOOo0 = this.trackSelector;
        o00O0O[] o00o0oArr = this.rendererCapabilities;
        C2126o00ooo o00ooo2 = this.trackGroups;
        C2091OooOoO0 oooOoO0 = this.R7N8DF4OVS.HISPj7KHQ7;
        OooOOOO oooOOOO = (OooOOOO) oooOOo0;
        oooOOOO.getClass();
        boolean z3 = true;
        int[] iArr2 = new int[(o00o0oArr.length + 1)];
        int length = o00o0oArr.length + 1;
        o000oOoO[][] o000ooooArr = new o000oOoO[length][];
        int[][][] iArr3 = new int[(o00o0oArr.length + 1)][][];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = o00ooo2.HISPj7KHQ7;
            o000ooooArr[i2] = new o000oOoO[i3];
            iArr3[i2] = new int[i3][];
        }
        int length2 = o00o0oArr.length;
        int[] iArr4 = new int[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = o00o0oArr[i4].supportsMixedMimeTypeAdaptation();
        }
        int i5 = 0;
        while (i5 < o00ooo2.HISPj7KHQ7) {
            o000oOoO HISPj7KHQ72 = o00ooo2.HISPj7KHQ7(i5);
            boolean z4 = HISPj7KHQ72.eyd3OXAZgV == 5 ? z3 : false;
            int length3 = o00o0oArr.length;
            boolean z5 = z3;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int length4 = o00o0oArr.length;
                o00ooo = o00ooo2;
                i = HISPj7KHQ72.HISPj7KHQ7;
                if (i6 >= length4) {
                    break;
                }
                o00O0O o00o0o = o00o0oArr[i6];
                int[] iArr5 = iArr4;
                int i8 = 0;
                int i9 = 0;
                while (i9 < i) {
                    i8 = Math.max(i8, o00o0o.BsUTWEAMAI(HISPj7KHQ72.HISPj7KHQ7(i9)) & 7);
                    i9++;
                    oooOoO0 = oooOoO0;
                }
                C2091OooOoO0 oooOoO02 = oooOoO0;
                boolean z6 = iArr2[i6] == 0;
                if (i8 > i7 || (i8 == i7 && z4 && !z5 && z6)) {
                    i7 = i8;
                    z5 = z6;
                    length3 = i6;
                }
                i6++;
                o00ooo2 = o00ooo;
                iArr4 = iArr5;
                oooOoO0 = oooOoO02;
            }
            C2091OooOoO0 oooOoO03 = oooOoO0;
            int[] iArr6 = iArr4;
            if (length3 == o00o0oArr.length) {
                iArr = new int[i];
            } else {
                o00O0O o00o0o2 = o00o0oArr[length3];
                int[] iArr7 = new int[i];
                for (int i10 = 0; i10 < i; i10++) {
                    iArr7[i10] = o00o0o2.BsUTWEAMAI(HISPj7KHQ72.HISPj7KHQ7(i10));
                }
                iArr = iArr7;
            }
            int i11 = iArr2[length3];
            o000ooooArr[length3][i11] = HISPj7KHQ72;
            iArr3[length3][i11] = iArr;
            iArr2[length3] = i11 + 1;
            i5++;
            z3 = true;
            o00ooo2 = o00ooo;
            iArr4 = iArr6;
            oooOoO0 = oooOoO03;
        }
        boolean z7 = z3;
        C2091OooOoO0 oooOoO04 = oooOoO0;
        int[] iArr8 = iArr4;
        C2126o00ooo[] o00oooArr = new C2126o00ooo[o00o0oArr.length];
        String[] strArr = new String[o00o0oArr.length];
        int[] iArr9 = new int[o00o0oArr.length];
        for (int i12 = 0; i12 < o00o0oArr.length; i12++) {
            int i13 = iArr2[i12];
            o00oooArr[i12] = new C2126o00ooo((o000oOoO[]) C1919OooOo0o.OooOo(o000ooooArr[i12], i13));
            iArr3[i12] = (int[][]) C1919OooOo0o.OooOo(iArr3[i12], i13);
            strArr[i12] = o00o0oArr[i12].getName();
            iArr9[i12] = ((SJowARcXwM) o00o0oArr[i12]).OooOOOo();
        }
        int i14 = iArr2[o00o0oArr.length];
        int[] iArr10 = iArr8;
        boolean z8 = false;
        OooOOO oooOOO = new OooOOO(strArr, iArr9, o00oooArr, iArr10, iArr3, new C2126o00ooo((o000oOoO[]) C1919OooOo0o.OooOo(o000ooooArr[o00o0oArr.length], i14)));
        Pair SJowARcXwM = oooOOOO.SJowARcXwM(oooOOO, iArr3, iArr10, oooOoO04, ooooOO0);
        C2135OooOO0o[] oooOO0oArr2 = (C2135OooOO0o[]) SJowARcXwM.second;
        List[] listArr = new List[oooOO0oArr2.length];
        for (int i15 = 0; i15 < oooOO0oArr2.length; i15++) {
            C2135OooOO0o oooOO0o = oooOO0oArr2[i15];
            listArr[i15] = oooOO0o != null ? ImmutableList.of(oooOO0o) : ImmutableList.of();
        }
        ? ooooooo = new C5218Ooooooo(4);
        int i16 = 0;
        while (i16 < oooOOO.Wja3o2vx62()) {
            C2126o00ooo DxDJysLV5r2 = oooOOO.DxDJysLV5r(i16);
            List list = listArr[i16];
            int i17 = z8;
            while (i17 < DxDJysLV5r2.HISPj7KHQ7) {
                o000oOoO HISPj7KHQ73 = DxDJysLV5r2.HISPj7KHQ7(i17);
                boolean z9 = oooOOO.HISPj7KHQ7(i16, i17) != 0 ? z7 : z8;
                int i18 = HISPj7KHQ73.HISPj7KHQ7;
                int[] iArr11 = new int[i18];
                boolean[] zArr = new boolean[i18];
                int i19 = z8;
                while (i19 < HISPj7KHQ73.HISPj7KHQ7) {
                    iArr11[i19] = oooOOO.BsUTWEAMAI(i16, i17, i19);
                    int i20 = z8;
                    while (true) {
                        if (i20 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        C2135OooOO0o oooOO0o2 = (C2135OooOO0o) list.get(i20);
                        if (oooOO0o2.getTrackGroup().equals(HISPj7KHQ73) && oooOO0o2.indexOf(i19) != -1) {
                            z2 = true;
                            break;
                        }
                        i20++;
                    }
                    zArr[i19] = z2;
                    i19++;
                    z8 = false;
                }
                ooooooo.Ooooo0o(new C1903OoooOoo(HISPj7KHQ73, z9, iArr11, zArr));
                i17++;
                z7 = true;
                z8 = false;
            }
            i16++;
            z7 = true;
            z8 = false;
        }
        C2126o00ooo R7N8DF4OVS2 = oooOOO.R7N8DF4OVS();
        for (int i21 = 0; i21 < R7N8DF4OVS2.HISPj7KHQ7; i21++) {
            o000oOoO HISPj7KHQ74 = R7N8DF4OVS2.HISPj7KHQ7(i21);
            int[] iArr12 = new int[HISPj7KHQ74.HISPj7KHQ7];
            Arrays.fill(iArr12, 0);
            ooooooo.Ooooo0o(new C1903OoooOoo(HISPj7KHQ74, false, iArr12, new boolean[HISPj7KHQ74.HISPj7KHQ7]));
        }
        C2137OooOOo oooOOo = new C2137OooOOo((o00Oo0[]) SJowARcXwM.first, (C2135OooOO0o[]) SJowARcXwM.second, new C1904Ooooo00(ooooooo.OoooooO()), oooOOO);
        int i22 = 0;
        while (true) {
            int i23 = oooOOo.HISPj7KHQ7;
            oooOO0oArr = oooOOo.eyd3OXAZgV;
            if (i22 >= i23) {
                break;
            }
            if (oooOOo.Wja3o2vx62(i22)) {
                if (oooOO0oArr[i22] == null) {
                    if (((SJowARcXwM) this.rendererCapabilities[i22]).OooOOOo() != -2) {
                        z = false;
                        C8253OooO0Oo.OooOOO0(z);
                    }
                }
                z = true;
                C8253OooO0Oo.OooOOO0(z);
            } else {
                C8253OooO0Oo.OooOOO0(oooOO0oArr[i22] == null);
            }
            i22++;
        }
        for (C2135OooOO0o oooOO0o3 : oooOO0oArr) {
            float f2 = f;
            if (oooOO0o3 != null) {
                oooOO0o3.onPlaybackSpeed(f2);
            }
        }
        return oooOOo;
    }

    public final void OooO0oo(C1990OoooO00 ooooO00) {
        if (ooooO00 != this.next) {
            DxDJysLV5r();
            this.next = ooooO00;
            BsUTWEAMAI();
        }
    }

    public final long OooOO0(long j) {
        return j - this.rendererPositionOffsetUs;
    }

    public final long OooOO0O(long j) {
        return j + this.rendererPositionOffsetUs;
    }

    public final void OooOO0o() {
        C2089OooOo0o oooOo0o = this.HISPj7KHQ7;
        if (oooOo0o instanceof DxDJysLV5r) {
            long j = this.R7N8DF4OVS.DxDJysLV5r;
            if (j == C.TIME_UNSET) {
                j = Long.MIN_VALUE;
            }
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) oooOo0o;
            dxDJysLV5r.o0000OO = 0;
            dxDJysLV5r.o0000OOO = j;
        }
    }

    public final long OyIbF7L6XB() {
        return this.R7N8DF4OVS.Wja3o2vx62 + this.rendererPositionOffsetUs;
    }

    public final long R7N8DF4OVS() {
        if (!this.DxDJysLV5r) {
            return this.R7N8DF4OVS.Wja3o2vx62;
        }
        long bufferedPositionUs = this.BsUTWEAMAI ? this.HISPj7KHQ7.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.R7N8DF4OVS.BsUTWEAMAI : bufferedPositionUs;
    }

    public final long SJowARcXwM() {
        return this.rendererPositionOffsetUs;
    }

    public final long Wja3o2vx62(C2137OooOOo oooOOo, long j, boolean z, boolean[] zArr) {
        C2117Ooooo0o[] ooooo0oArr;
        C2137OooOOo oooOOo2 = oooOOo;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= oooOOo2.HISPj7KHQ7) {
                break;
            }
            boolean[] zArr2 = this.mayRetainStreamFlags;
            if (z || !oooOOo2.HISPj7KHQ7(this.trackSelectorResult, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            o00O0O[] o00o0oArr = this.rendererCapabilities;
            int length = o00o0oArr.length;
            ooooo0oArr = this.eyd3OXAZgV;
            if (i2 >= length) {
                break;
            }
            if (((SJowARcXwM) o00o0oArr[i2]).OooOOOo() == -2) {
                ooooo0oArr[i2] = null;
            }
            i2++;
        }
        DxDJysLV5r();
        this.trackSelectorResult = oooOOo2;
        BsUTWEAMAI();
        long BsUTWEAMAI2 = this.HISPj7KHQ7.BsUTWEAMAI(oooOOo2.eyd3OXAZgV, this.mayRetainStreamFlags, this.eyd3OXAZgV, zArr, j);
        int i3 = 0;
        while (true) {
            o00O0O[] o00o0oArr2 = this.rendererCapabilities;
            if (i3 >= o00o0oArr2.length) {
                break;
            }
            if (((SJowARcXwM) o00o0oArr2[i3]).OooOOOo() == -2 && this.trackSelectorResult.Wja3o2vx62(i3)) {
                ooooo0oArr[i3] = new C1303OooOO0o(25);
            }
            i3++;
        }
        this.BsUTWEAMAI = false;
        for (int i4 = 0; i4 < ooooo0oArr.length; i4++) {
            if (ooooo0oArr[i4] != null) {
                C8253OooO0Oo.OooOOO0(oooOOo2.Wja3o2vx62(i4));
                if (((SJowARcXwM) this.rendererCapabilities[i4]).OooOOOo() != -2) {
                    this.BsUTWEAMAI = true;
                }
            } else {
                C8253OooO0Oo.OooOOO0(oooOOo2.eyd3OXAZgV[i4] == null);
            }
        }
        return BsUTWEAMAI2;
    }

    public final C1990OoooO00 cWbN6pumKk() {
        return this.next;
    }

    public final void eyd3OXAZgV(long j, float f, long j2) {
        C8253OooO0Oo.OooOOO0(this.next == null);
        long j3 = j - this.rendererPositionOffsetUs;
        C2089OooOo0o oooOo0o = this.HISPj7KHQ7;
        C1984Oooo0o oooo0o = new C1984Oooo0o();
        oooo0o.BsUTWEAMAI(j3);
        oooo0o.R7N8DF4OVS(f);
        oooo0o.DxDJysLV5r(j2);
        oooOo0o.HISPj7KHQ7(new C1986Oooo0oO(oooo0o));
    }
}
