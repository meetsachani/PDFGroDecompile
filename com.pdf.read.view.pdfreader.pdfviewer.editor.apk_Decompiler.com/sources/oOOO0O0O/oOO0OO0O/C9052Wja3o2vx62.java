package oOOO0O0O.oOO0Oo0o;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.moloco.sdk.internal.publisher.C6889OooOOOo;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOO0Oo0O.C9047HISPj7KHQ7;
import oOOO0O0O.oOO0Oo0O.C9048Wja3o2vx62;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9052Wja3o2vx62 {
    private static final int[] B_x = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    private static final int[] B_y = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    private static final int COORD_INTS = 8;
    private static final int[] C_d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    private static final int[] C_d2 = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    private static final int[] C_d4 = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    private static final byte[] DOM2_PREFIX = {83, 105, 103, 69, 100, 50, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, 50, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, 115, 105, 111, 110, 115};
    private static final int[] L = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    private static final int L0 = -50998291;
    private static final int L1 = 19280294;
    private static final int L2 = 127719000;
    private static final int L3 = -6428113;
    private static final int L4 = 5343;
    private static final long M08L = 255;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int[] P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int POINT_BYTES = 32;
    private static int[] PRECOMP_BASE_COMB = null;
    private static C9051HISPj7KHQ7[] PRECOMP_BASE_WNAF = null;
    private static final int PRECOMP_BLOCKS = 8;
    private static final Object PRECOMP_LOCK = new Object();
    private static final int PRECOMP_MASK = 7;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_TEETH = 4;
    private static final int SCALAR_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    private static final int WNAF_WIDTH = 5;
    private static final int WNAF_WIDTH_BASE = 7;

    public static void BsUTWEAMAI(C6889OooOOOo oooOOOo) {
        C6889OooOOOo oooOOOo2 = oooOOOo;
        int[] iArr = (int[]) oooOOOo2.HISPj7KHQ7;
        int[] iArr2 = (int[]) oooOOOo2.Wja3o2vx62;
        int[] iArr3 = (int[]) oooOOOo2.DxDJysLV5r;
        C9048Wja3o2vx62.HISPj7KHQ7(iArr, iArr2, iArr3);
        int[] iArr4 = (int[]) oooOOOo2.HISPj7KHQ7;
        C9048Wja3o2vx62.OooO0oo(iArr4, iArr);
        C9048Wja3o2vx62.OooO0oo(iArr2, iArr2);
        int[] iArr5 = (int[]) oooOOOo2.eyd3OXAZgV;
        C9048Wja3o2vx62.OooO0oo(iArr5, iArr5);
        C9048Wja3o2vx62.HISPj7KHQ7(iArr5, iArr5, iArr5);
        int[] iArr6 = (int[]) oooOOOo2.BsUTWEAMAI;
        C9048Wja3o2vx62.Wja3o2vx62(iArr, iArr2, iArr6, iArr2);
        C9048Wja3o2vx62.OooO0oo(iArr3, iArr3);
        C9048Wja3o2vx62.OooO(iArr6, iArr3, iArr3);
        C9048Wja3o2vx62.HISPj7KHQ7(iArr5, iArr2, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = i3 + (i2 >> 26);
        int i11 = i5 + (i4 >> 26);
        int i12 = i8 + (i7 >> 26);
        int i13 = iArr[9] + (i9 >> 26);
        int i14 = (i4 & 67108863) + (i10 >> 25);
        int i15 = i6 + (i11 >> 25);
        int i16 = (i9 & 67108863) + (i12 >> 25);
        int i17 = ((i13 >> 25) * 38) + i;
        int i18 = (i2 & 67108863) + (i17 >> 26);
        int i19 = (i7 & 67108863) + (i15 >> 26);
        iArr[0] = i17 & 67108863;
        iArr[1] = i18 & 67108863;
        iArr[2] = (i10 & 33554431) + (i18 >> 26);
        iArr[3] = i14 & 67108863;
        iArr[4] = (i11 & 33554431) + (i14 >> 26);
        iArr[5] = i15 & 67108863;
        iArr[6] = i19 & 67108863;
        iArr[7] = (i12 & 33554431) + (i19 >> 26);
        iArr[8] = i16 & 67108863;
        iArr[9] = (i13 & 33554431) + (i16 >> 26);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr2, iArr5);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr3, iArr4);
        C9048Wja3o2vx62.OooO0Oo(iArr2, iArr6, iArr2);
    }

    public static void DxDJysLV5r(C6889OooOOOo oooOOOo, BsUTWEAMAI bsUTWEAMAI) {
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo.HISPj7KHQ7, (int[]) bsUTWEAMAI.o0000OO);
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo.Wja3o2vx62, (int[]) bsUTWEAMAI.o0000OOO);
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo.eyd3OXAZgV, (int[]) bsUTWEAMAI.o0000OOo);
        C9048Wja3o2vx62.OooO0Oo((int[]) oooOOOo.DxDJysLV5r, (int[]) oooOOOo.BsUTWEAMAI, (int[]) bsUTWEAMAI.o0000Oo0);
    }

    public static void HISPj7KHQ7(byte[] bArr, byte[] bArr2) {
        OooO00o oooO00o = new OooO00o();
        byte[] bArr3 = new byte[64];
        oooO00o.cWbN6pumKk(0, 32, bArr);
        oooO00o.R7N8DF4OVS(0, bArr3);
        byte[] bArr4 = new byte[32];
        R7N8DF4OVS(bArr3, bArr4);
        C6889OooOOOo oooOOOo = new C6889OooOOOo(6);
        cWbN6pumKk(bArr4, oooOOOo);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        C9048Wja3o2vx62.OooO00o((int[]) oooOOOo.eyd3OXAZgV, iArr2);
        C9048Wja3o2vx62.OooO0Oo((int[]) oooOOOo.HISPj7KHQ7, iArr2, iArr);
        C9048Wja3o2vx62.OooO0Oo((int[]) oooOOOo.Wja3o2vx62, iArr2, iArr2);
        C9048Wja3o2vx62.OooO0o0(iArr);
        C9048Wja3o2vx62.OooO0o0(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        C9048Wja3o2vx62.OooO0oo(iArr, iArr4);
        C9048Wja3o2vx62.OooO0oo(iArr2, iArr5);
        C9048Wja3o2vx62.OooO0Oo(iArr4, iArr5, iArr3);
        C9048Wja3o2vx62.OooO(iArr5, iArr4, iArr5);
        C9048Wja3o2vx62.OooO0Oo(iArr3, C_d, iArr3);
        iArr3[0] = iArr3[0] + 1;
        C9048Wja3o2vx62.OooO(iArr3, iArr5, iArr3);
        C9048Wja3o2vx62.OooO0o0(iArr3);
        int OooO0OO = C9048Wja3o2vx62.OooO0OO(iArr3);
        C9048Wja3o2vx62.SJowARcXwM(iArr2, 0, bArr2, 0);
        C9048Wja3o2vx62.SJowARcXwM(iArr2, 5, bArr2, 16);
        bArr2[31] = (byte) (((iArr[0] & 1) << 7) | bArr2[31]);
        if (OooO0OO == 0) {
            throw new IllegalStateException();
        }
    }

    public static void R7N8DF4OVS(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b2 = (byte) (bArr2[31] & Byte.MAX_VALUE);
        bArr2[31] = b2;
        bArr2[31] = (byte) (b2 | 64);
    }

    public static void SJowARcXwM(C9047HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, int[] iArr, int[] iArr2) {
        if (hISPj7KHQ7 != null) {
            byte[] bArr2 = new byte[32];
            R7N8DF4OVS(bArr, bArr2);
            C6889OooOOOo oooOOOo = new C6889OooOOOo(6);
            cWbN6pumKk(bArr2, oooOOOo);
            int[] iArr3 = new int[10];
            int[] iArr4 = new int[10];
            int[] iArr5 = new int[10];
            int[] iArr6 = new int[10];
            C9048Wja3o2vx62.OooO0oo((int[]) oooOOOo.HISPj7KHQ7, iArr4);
            C9048Wja3o2vx62.OooO0oo((int[]) oooOOOo.Wja3o2vx62, iArr5);
            C9048Wja3o2vx62.OooO0oo((int[]) oooOOOo.eyd3OXAZgV, iArr6);
            C9048Wja3o2vx62.OooO0Oo(iArr4, iArr5, iArr3);
            C9048Wja3o2vx62.OooO(iArr5, iArr4, iArr5);
            C9048Wja3o2vx62.OooO0Oo(iArr5, iArr6, iArr5);
            C9048Wja3o2vx62.OooO0oo(iArr6, iArr6);
            C9048Wja3o2vx62.OooO0Oo(iArr3, C_d, iArr3);
            C9048Wja3o2vx62.HISPj7KHQ7(iArr3, iArr6, iArr3);
            C9048Wja3o2vx62.OooO(iArr3, iArr5, iArr3);
            C9048Wja3o2vx62.OooO0o0(iArr3);
            if (C9048Wja3o2vx62.OooO0OO(iArr3) != 0) {
                C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo.Wja3o2vx62, iArr);
                C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo.eyd3OXAZgV, iArr2);
                return;
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("This method is only for use by X25519");
    }

    public static void Wja3o2vx62(BsUTWEAMAI[] bsUTWEAMAIArr) {
        int length = bsUTWEAMAIArr.length;
        int[] iArr = new int[(length * 10)];
        int[] iArr2 = new int[10];
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) bsUTWEAMAIArr[0].o0000OOo, iArr2);
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr2, iArr);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= length) {
                break;
            }
            C9048Wja3o2vx62.OooO0Oo(iArr2, (int[]) bsUTWEAMAIArr[i2].o0000OOo, iArr2);
            C9048Wja3o2vx62.BsUTWEAMAI(0, i2 * 10, iArr2, iArr);
            i = i2;
        }
        C9048Wja3o2vx62.HISPj7KHQ7(iArr2, iArr2, iArr2);
        C9048Wja3o2vx62.OooO0O0(iArr2, iArr2);
        int[] iArr3 = new int[10];
        while (i > 0) {
            int i3 = i - 1;
            C9048Wja3o2vx62.BsUTWEAMAI(i3 * 10, 0, iArr, iArr3);
            C9048Wja3o2vx62.OooO0Oo(iArr3, iArr2, iArr3);
            C9048Wja3o2vx62.OooO0Oo(iArr2, (int[]) bsUTWEAMAIArr[i].o0000OOo, iArr2);
            C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr3, (int[]) bsUTWEAMAIArr[i].o0000OOo);
            i = i3;
        }
        C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr2, (int[]) bsUTWEAMAIArr[0].o0000OOo);
    }

    public static void cWbN6pumKk(byte[] bArr, C6889OooOOOo oooOOOo) {
        int i;
        int i2;
        int i3;
        C6889OooOOOo oooOOOo2 = oooOOOo;
        synchronized (PRECOMP_LOCK) {
            try {
                int i4 = 4;
                int i5 = 3;
                int i6 = 10;
                int i7 = 1;
                if (PRECOMP_BASE_WNAF == null || PRECOMP_BASE_COMB == null) {
                    BsUTWEAMAI[] bsUTWEAMAIArr = new BsUTWEAMAI[96];
                    C4022HISPj7KHQ7 hISPj7KHQ7 = new C4022HISPj7KHQ7(13);
                    int[] iArr = new int[10];
                    int[] iArr2 = new int[10];
                    int[] iArr3 = B_x;
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr3, iArr);
                    int[] iArr4 = B_y;
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr4, iArr2);
                    BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
                    bsUTWEAMAIArr[0] = bsUTWEAMAI;
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr, (int[]) bsUTWEAMAI.o0000OO);
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr2, (int[]) bsUTWEAMAI.o0000OOO);
                    C9048Wja3o2vx62.OooO0o((int[]) bsUTWEAMAI.o0000OOo);
                    C9048Wja3o2vx62.OooO0Oo(iArr, iArr2, (int[]) bsUTWEAMAI.o0000Oo0);
                    BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI();
                    BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAIArr[0];
                    eyd3OXAZgV(bsUTWEAMAI3, bsUTWEAMAI3, bsUTWEAMAI2, hISPj7KHQ7);
                    int i8 = 1;
                    while (true) {
                        if (i8 >= 32) {
                            break;
                        }
                        BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAIArr[i8 - 1];
                        BsUTWEAMAI bsUTWEAMAI5 = new BsUTWEAMAI();
                        bsUTWEAMAIArr[i8] = bsUTWEAMAI5;
                        eyd3OXAZgV(bsUTWEAMAI4, bsUTWEAMAI2, bsUTWEAMAI5, hISPj7KHQ7);
                        i8++;
                    }
                    C6889OooOOOo oooOOOo3 = new C6889OooOOOo(6);
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr3, (int[]) oooOOOo3.HISPj7KHQ7);
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, iArr4, (int[]) oooOOOo3.Wja3o2vx62);
                    C9048Wja3o2vx62.OooO0o((int[]) oooOOOo3.eyd3OXAZgV);
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo3.HISPj7KHQ7, (int[]) oooOOOo3.DxDJysLV5r);
                    C9048Wja3o2vx62.BsUTWEAMAI(0, 0, (int[]) oooOOOo3.Wja3o2vx62, (int[]) oooOOOo3.BsUTWEAMAI);
                    BsUTWEAMAI[] bsUTWEAMAIArr2 = new BsUTWEAMAI[4];
                    for (int i9 = 0; i9 < 4; i9++) {
                        bsUTWEAMAIArr2[i9] = new BsUTWEAMAI();
                    }
                    BsUTWEAMAI bsUTWEAMAI6 = new BsUTWEAMAI();
                    int i10 = 0;
                    int i11 = 32;
                    for (int i12 = 8; i10 < i12; i12 = 8) {
                        int i13 = i11 + 1;
                        BsUTWEAMAI bsUTWEAMAI7 = new BsUTWEAMAI();
                        bsUTWEAMAIArr[i11] = bsUTWEAMAI7;
                        int i14 = 0;
                        while (i14 < i4) {
                            if (i14 == 0) {
                                DxDJysLV5r(oooOOOo3, bsUTWEAMAI7);
                            } else {
                                DxDJysLV5r(oooOOOo3, bsUTWEAMAI6);
                                eyd3OXAZgV(bsUTWEAMAI7, bsUTWEAMAI6, bsUTWEAMAI7, hISPj7KHQ7);
                            }
                            BsUTWEAMAI(oooOOOo3);
                            DxDJysLV5r(oooOOOo3, bsUTWEAMAIArr2[i14]);
                            if (i10 + i14 != i6) {
                                for (int i15 = i7; i15 < i12; i15++) {
                                    BsUTWEAMAI(oooOOOo3);
                                }
                            }
                            i14++;
                            i4 = 4;
                        }
                        int[] iArr5 = (int[]) bsUTWEAMAI7.o0000OO;
                        for (int i16 = 0; i16 < i6; i16++) {
                            iArr5[i16] = -iArr5[i16];
                        }
                        int[] iArr6 = (int[]) bsUTWEAMAI7.o0000Oo0;
                        for (int i17 = 0; i17 < i6; i17++) {
                            iArr6[i17] = -iArr6[i17];
                        }
                        i11 = i13;
                        int i18 = 0;
                        while (i18 < i5) {
                            int i19 = i7 << i18;
                            int i20 = 0;
                            while (i20 < i19) {
                                BsUTWEAMAI bsUTWEAMAI8 = new BsUTWEAMAI();
                                bsUTWEAMAIArr[i11] = bsUTWEAMAI8;
                                eyd3OXAZgV(bsUTWEAMAIArr[i11 - i19], bsUTWEAMAIArr2[i18], bsUTWEAMAI8, hISPj7KHQ7);
                                i20++;
                                i11++;
                            }
                            i18++;
                            i5 = 3;
                            i7 = 1;
                        }
                        i10++;
                        i4 = 4;
                        i5 = 3;
                        i6 = 10;
                        i7 = 1;
                    }
                    Wja3o2vx62(bsUTWEAMAIArr);
                    PRECOMP_BASE_WNAF = new C9051HISPj7KHQ7[32];
                    for (int i21 = 0; i21 < 32; i21++) {
                        BsUTWEAMAI bsUTWEAMAI9 = bsUTWEAMAIArr[i21];
                        C9051HISPj7KHQ7[] hISPj7KHQ7Arr = PRECOMP_BASE_WNAF;
                        C9051HISPj7KHQ7 hISPj7KHQ72 = new C9051HISPj7KHQ7();
                        hISPj7KHQ7Arr[i21] = hISPj7KHQ72;
                        int[] iArr7 = (int[]) bsUTWEAMAI9.o0000OO;
                        C9048Wja3o2vx62.OooO0Oo(iArr7, (int[]) bsUTWEAMAI9.o0000OOo, iArr7);
                        int[] iArr8 = (int[]) bsUTWEAMAI9.o0000OOO;
                        C9048Wja3o2vx62.OooO0Oo(iArr8, (int[]) bsUTWEAMAI9.o0000OOo, iArr8);
                        C9048Wja3o2vx62.Wja3o2vx62((int[]) bsUTWEAMAI9.o0000OOO, (int[]) bsUTWEAMAI9.o0000OO, hISPj7KHQ72.Wja3o2vx62, hISPj7KHQ72.HISPj7KHQ7);
                        C9048Wja3o2vx62.OooO0Oo((int[]) bsUTWEAMAI9.o0000OO, (int[]) bsUTWEAMAI9.o0000OOO, hISPj7KHQ72.eyd3OXAZgV);
                        int[] iArr9 = hISPj7KHQ72.eyd3OXAZgV;
                        C9048Wja3o2vx62.OooO0Oo(iArr9, C_d4, iArr9);
                        C9048Wja3o2vx62.OooO0o0(hISPj7KHQ72.HISPj7KHQ7);
                        C9048Wja3o2vx62.OooO0o0(hISPj7KHQ72.Wja3o2vx62);
                        C9048Wja3o2vx62.OooO0o0(hISPj7KHQ72.eyd3OXAZgV);
                    }
                    PRECOMP_BASE_COMB = new int[1920];
                    int[] iArr10 = new int[10];
                    int[] iArr11 = new int[10];
                    int[] iArr12 = new int[10];
                    int i22 = 0;
                    for (i3 = 32; i3 < 96; i3++) {
                        BsUTWEAMAI bsUTWEAMAI10 = bsUTWEAMAIArr[i3];
                        int[] iArr13 = (int[]) bsUTWEAMAI10.o0000OO;
                        C9048Wja3o2vx62.OooO0Oo(iArr13, (int[]) bsUTWEAMAI10.o0000OOo, iArr13);
                        int[] iArr14 = (int[]) bsUTWEAMAI10.o0000OOO;
                        C9048Wja3o2vx62.OooO0Oo(iArr14, (int[]) bsUTWEAMAI10.o0000OOo, iArr14);
                        C9048Wja3o2vx62.Wja3o2vx62((int[]) bsUTWEAMAI10.o0000OOO, (int[]) bsUTWEAMAI10.o0000OO, iArr11, iArr10);
                        C9048Wja3o2vx62.OooO0Oo((int[]) bsUTWEAMAI10.o0000OO, (int[]) bsUTWEAMAI10.o0000OOO, iArr12);
                        C9048Wja3o2vx62.OooO0Oo(iArr12, C_d4, iArr12);
                        C9048Wja3o2vx62.OooO0o0(iArr10);
                        C9048Wja3o2vx62.OooO0o0(iArr11);
                        C9048Wja3o2vx62.OooO0o0(iArr12);
                        C9048Wja3o2vx62.BsUTWEAMAI(0, i22, iArr10, PRECOMP_BASE_COMB);
                        C9048Wja3o2vx62.BsUTWEAMAI(0, i22 + 10, iArr11, PRECOMP_BASE_COMB);
                        C9048Wja3o2vx62.BsUTWEAMAI(0, i22 + 20, iArr12, PRECOMP_BASE_COMB);
                        i22 += 30;
                    }
                    i = 8;
                } else {
                    i = 8;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        int[] iArr15 = new int[i];
        int i23 = 0;
        while (i23 < i) {
            int i24 = i23 * 4;
            iArr15[i23] = (bArr[i24] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i24 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i) | ((bArr[i24 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | (bArr[i24 + 3] << 24);
            i23++;
            i = 8;
        }
        SJowARcXwM.SJowARcXwM(8, (~iArr15[0]) & 1, iArr15, L, iArr15);
        int i25 = 8;
        int i26 = 1;
        while (true) {
            i25--;
            if (i25 < 0) {
                break;
            }
            int i27 = iArr15[i25];
            iArr15[i25] = (i26 << 31) | (i27 >>> 1);
            i26 = i27;
        }
        int i28 = 0;
        while (true) {
            i2 = 7;
            if (i28 >= 8) {
                break;
            }
            iArr15[i28] = OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(iArr15[i28], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i28++;
        }
        int[] iArr16 = new int[10];
        int[] iArr17 = new int[10];
        int[] iArr18 = new int[10];
        int[] iArr19 = new int[10];
        int[] iArr20 = (int[]) oooOOOo2.HISPj7KHQ7;
        int i29 = 0;
        for (int i30 = 10; i29 < i30; i30 = 10) {
            iArr20[i29] = 0;
            i29++;
        }
        C9048Wja3o2vx62.OooO0o((int[]) oooOOOo2.Wja3o2vx62);
        C9048Wja3o2vx62.OooO0o((int[]) oooOOOo2.eyd3OXAZgV);
        int[] iArr21 = (int[]) oooOOOo2.DxDJysLV5r;
        for (int i31 = 0; i31 < 10; i31++) {
            iArr21[i31] = 0;
        }
        int i32 = 0;
        C9048Wja3o2vx62.OooO0o((int[]) oooOOOo2.BsUTWEAMAI);
        int i33 = 28;
        int i34 = 0;
        while (true) {
            int i35 = i34;
            int i36 = i32;
            while (i36 < 8) {
                int i37 = iArr15[i36] >>> i33;
                int i38 = (i37 >>> 3) & 1;
                int i39 = (i37 ^ (-i38)) & i2;
                int i40 = i36 * PsExtractor.VIDEO_STREAM_MASK;
                int i41 = i32;
                for (int i42 = 8; i41 < i42; i42 = 8) {
                    int i43 = ((i41 ^ i39) - 1) >> 31;
                    C9048Wja3o2vx62.eyd3OXAZgV(i43, i40, PRECOMP_BASE_COMB, iArr16);
                    C9048Wja3o2vx62.eyd3OXAZgV(i43, i40 + 10, PRECOMP_BASE_COMB, iArr17);
                    C9048Wja3o2vx62.eyd3OXAZgV(i43, i40 + 20, PRECOMP_BASE_COMB, iArr18);
                    i40 += 30;
                    i41++;
                }
                int i44 = i35 ^ i38;
                C9048Wja3o2vx62.DxDJysLV5r(i44, (int[]) oooOOOo2.HISPj7KHQ7);
                C9048Wja3o2vx62.DxDJysLV5r(i44, (int[]) oooOOOo2.DxDJysLV5r);
                int[] iArr22 = (int[]) oooOOOo2.HISPj7KHQ7;
                int[] iArr23 = (int[]) oooOOOo2.Wja3o2vx62;
                C9048Wja3o2vx62.Wja3o2vx62(iArr23, iArr22, iArr23, iArr22);
                C9048Wja3o2vx62.OooO0Oo(iArr22, iArr16, iArr22);
                C9048Wja3o2vx62.OooO0Oo(iArr23, iArr17, iArr23);
                int[] iArr24 = (int[]) oooOOOo2.DxDJysLV5r;
                int[] iArr25 = (int[]) oooOOOo2.BsUTWEAMAI;
                C9048Wja3o2vx62.OooO0Oo(iArr24, iArr25, iArr19);
                C9048Wja3o2vx62.OooO0Oo(iArr19, iArr18, iArr19);
                C9048Wja3o2vx62.Wja3o2vx62(iArr23, iArr22, iArr25, iArr24);
                int[] iArr26 = (int[]) oooOOOo2.eyd3OXAZgV;
                C9048Wja3o2vx62.Wja3o2vx62(iArr26, iArr19, iArr23, iArr22);
                C9048Wja3o2vx62.OooO0Oo(iArr22, iArr23, iArr26);
                C9048Wja3o2vx62.OooO0Oo(iArr22, iArr24, (int[]) oooOOOo2.HISPj7KHQ7);
                C9048Wja3o2vx62.OooO0Oo(iArr23, iArr25, iArr23);
                i36++;
                i35 = i38;
                i2 = 7;
                i32 = 0;
            }
            i33 -= 4;
            if (i33 < 0) {
                C9048Wja3o2vx62.DxDJysLV5r(i35, (int[]) oooOOOo2.HISPj7KHQ7);
                C9048Wja3o2vx62.DxDJysLV5r(i35, (int[]) oooOOOo2.DxDJysLV5r);
                return;
            }
            BsUTWEAMAI(oooOOOo);
            i34 = i35;
            i2 = 7;
            i32 = 0;
        }
    }

    public static void eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2, BsUTWEAMAI bsUTWEAMAI3, C4022HISPj7KHQ7 hISPj7KHQ7) {
        int[] iArr = (int[]) bsUTWEAMAI3.o0000OO;
        int[] iArr2 = (int[]) hISPj7KHQ7.o0000OO;
        int[] iArr3 = (int[]) bsUTWEAMAI3.o0000OOO;
        C9048Wja3o2vx62.Wja3o2vx62((int[]) bsUTWEAMAI.o0000OOO, (int[]) bsUTWEAMAI.o0000OO, iArr3, iArr);
        int[] iArr4 = (int[]) hISPj7KHQ7.o0000OOO;
        C9048Wja3o2vx62.Wja3o2vx62((int[]) bsUTWEAMAI2.o0000OOO, (int[]) bsUTWEAMAI2.o0000OO, iArr4, iArr2);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr2, iArr);
        C9048Wja3o2vx62.OooO0Oo(iArr3, iArr4, iArr3);
        C9048Wja3o2vx62.OooO0Oo((int[]) bsUTWEAMAI.o0000Oo0, (int[]) bsUTWEAMAI2.o0000Oo0, iArr2);
        C9048Wja3o2vx62.OooO0Oo(iArr2, C_d2, iArr2);
        int[] iArr5 = (int[]) bsUTWEAMAI.o0000OOo;
        C9048Wja3o2vx62.HISPj7KHQ7(iArr5, iArr5, iArr4);
        C9048Wja3o2vx62.OooO0Oo(iArr4, (int[]) bsUTWEAMAI2.o0000OOo, iArr4);
        C9048Wja3o2vx62.Wja3o2vx62(iArr3, iArr, iArr3, iArr);
        C9048Wja3o2vx62.Wja3o2vx62(iArr4, iArr2, iArr4, iArr2);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr3, (int[]) bsUTWEAMAI3.o0000Oo0);
        C9048Wja3o2vx62.OooO0Oo(iArr2, iArr4, (int[]) bsUTWEAMAI3.o0000OOo);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr2, (int[]) bsUTWEAMAI3.o0000OO);
        C9048Wja3o2vx62.OooO0Oo(iArr3, iArr4, iArr3);
    }
}
