package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import java.util.Random;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.R7N8DF4OVS;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooOOO0 extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));
    public final int[] R7N8DF4OVS;

    public OooOOO0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        int[] R7N8DF4OVS2 = R7N8DF4OVS.R7N8DF4OVS(bigInteger);
        if (R7N8DF4OVS2[6] == -1) {
            int[] iArr = C9003OooOO0o.HISPj7KHQ7;
            if (R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS2, iArr)) {
                long j = (((long) R7N8DF4OVS2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
                R7N8DF4OVS2[0] = (int) j;
                long j2 = ((((long) R7N8DF4OVS2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j >> 32);
                R7N8DF4OVS2[1] = (int) j2;
                long j3 = ((((long) R7N8DF4OVS2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j2 >> 32);
                R7N8DF4OVS2[2] = (int) j3;
                long j4 = ((((long) R7N8DF4OVS2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j3 >> 32);
                R7N8DF4OVS2[3] = (int) j4;
                long j5 = ((((long) R7N8DF4OVS2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j4 >> 32);
                R7N8DF4OVS2[4] = (int) j5;
                long j6 = ((((long) R7N8DF4OVS2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) + (j5 >> 32);
                R7N8DF4OVS2[5] = (int) j6;
                R7N8DF4OVS2[6] = (int) (((((long) R7N8DF4OVS2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) + (j6 >> 32));
            }
        }
        this.R7N8DF4OVS = R7N8DF4OVS2;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        Wja3o2vx62.Wja3o2vx62(C9003OooOO0o.HISPj7KHQ7, ((OooOOO0) oooO0Oo).R7N8DF4OVS, iArr);
        C9003OooOO0o.DxDJysLV5r(iArr, this.R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        C9003OooOO0o.HISPj7KHQ7(this.R7N8DF4OVS, ((OooOOO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        C9003OooOO0o.OyIbF7L6XB(this.R7N8DF4OVS, ((OooOOO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        C9003OooOO0o.DxDJysLV5r(this.R7N8DF4OVS, ((OooOOO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[7];
        int[] iArr2 = this.R7N8DF4OVS;
        int eyd3OXAZgV = C9003OooOO0o.eyd3OXAZgV(iArr2);
        int[] iArr3 = C9003OooOO0o.HISPj7KHQ7;
        if (eyd3OXAZgV != 0) {
            R7N8DF4OVS.OooO0o0(iArr3, iArr3, iArr);
        } else {
            R7N8DF4OVS.OooO0o0(iArr3, iArr2, iArr);
        }
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[7];
        C9003OooOO0o.SJowARcXwM(this.R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        char c;
        int i;
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = this.R7N8DF4OVS;
        if (R7N8DF4OVS.OooO00o(iArr3) || R7N8DF4OVS.OyIbF7L6XB(iArr3)) {
            return this;
        }
        int[] iArr4 = new int[7];
        int eyd3OXAZgV = C9003OooOO0o.eyd3OXAZgV(iArr3);
        int[] iArr5 = C9003OooOO0o.HISPj7KHQ7;
        if (eyd3OXAZgV != 0) {
            R7N8DF4OVS.OooO0o0(iArr5, iArr5, iArr4);
        } else {
            R7N8DF4OVS.OooO0o0(iArr5, iArr3, iArr4);
        }
        Random random = new Random();
        int[] iArr6 = new int[7];
        int i2 = iArr5[6];
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        do {
            c = 0;
            for (int i8 = 0; i8 != 7; i8++) {
                iArr6[i8] = random.nextInt();
            }
            iArr6[6] = iArr6[6] & i7;
        } while (SJowARcXwM.OooO0o0(iArr6, iArr5, 7));
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = new int[7];
        R7N8DF4OVS.eyd3OXAZgV(iArr3, iArr8);
        int i9 = 0;
        while (true) {
            i = 1;
            if (i9 >= 7) {
                break;
            }
            R7N8DF4OVS.eyd3OXAZgV(iArr8, iArr9);
            int i10 = 1 << i9;
            int[] iArr10 = new int[14];
            do {
                R7N8DF4OVS.OooO0Oo(iArr8, iArr10);
                C9003OooOO0o.R7N8DF4OVS(iArr10, iArr8);
                i10--;
            } while (i10 > 0);
            C9003OooOO0o.DxDJysLV5r(iArr8, iArr9, iArr8);
            i9++;
        }
        int[] iArr11 = new int[14];
        R7N8DF4OVS.OooO0Oo(iArr8, iArr11);
        C9003OooOO0o.R7N8DF4OVS(iArr11, iArr8);
        int i11 = 95;
        while (true) {
            i11--;
            if (i11 <= 0) {
                break;
            }
            R7N8DF4OVS.OooO0Oo(iArr8, iArr11);
            C9003OooOO0o.R7N8DF4OVS(iArr11, iArr8);
        }
        if (!R7N8DF4OVS.OyIbF7L6XB(iArr8)) {
            return null;
        }
        loop5:
        while (true) {
            int[] iArr12 = new int[7];
            R7N8DF4OVS.eyd3OXAZgV(iArr6, iArr12);
            int[] iArr13 = new int[7];
            iArr13[c] = i;
            int[] iArr14 = new int[7];
            R7N8DF4OVS.eyd3OXAZgV(iArr4, iArr14);
            int[] iArr15 = new int[7];
            int[] iArr16 = new int[7];
            int i12 = 0;
            while (i12 < 7) {
                R7N8DF4OVS.eyd3OXAZgV(iArr12, iArr15);
                R7N8DF4OVS.eyd3OXAZgV(iArr13, iArr16);
                int i13 = i << i12;
                while (true) {
                    i13--;
                    if (i13 < 0) {
                        break;
                    }
                    C9003OooOO0o.DxDJysLV5r(iArr13, iArr12, iArr13);
                    C9003OooOO0o.OooO00o(iArr13, iArr13);
                    C9003OooOO0o.SJowARcXwM(iArr12, iArr7);
                    C9003OooOO0o.HISPj7KHQ7(iArr14, iArr7, iArr12);
                    C9003OooOO0o.DxDJysLV5r(iArr14, iArr7, iArr14);
                    C9003OooOO0o.cWbN6pumKk(SJowARcXwM.OooOOO(7, iArr14), iArr14);
                }
                C9003OooOO0o.DxDJysLV5r(iArr13, iArr16, iArr7);
                C9003OooOO0o.DxDJysLV5r(iArr7, iArr4, iArr7);
                C9003OooOO0o.DxDJysLV5r(iArr12, iArr15, iArr14);
                C9003OooOO0o.HISPj7KHQ7(iArr14, iArr7, iArr14);
                C9003OooOO0o.DxDJysLV5r(iArr12, iArr16, iArr7);
                R7N8DF4OVS.eyd3OXAZgV(iArr14, iArr12);
                C9003OooOO0o.DxDJysLV5r(iArr13, iArr15, iArr13);
                C9003OooOO0o.HISPj7KHQ7(iArr13, iArr7, iArr13);
                C9003OooOO0o.SJowARcXwM(iArr13, iArr14);
                C9003OooOO0o.DxDJysLV5r(iArr14, iArr4, iArr14);
                i12++;
                i = 1;
            }
            iArr = new int[7];
            iArr2 = new int[7];
            for (int i14 = 1; i14 < 96; i14++) {
                R7N8DF4OVS.eyd3OXAZgV(iArr12, iArr);
                R7N8DF4OVS.eyd3OXAZgV(iArr13, iArr2);
                C9003OooOO0o.DxDJysLV5r(iArr13, iArr12, iArr13);
                C9003OooOO0o.OooO00o(iArr13, iArr13);
                C9003OooOO0o.SJowARcXwM(iArr12, iArr7);
                C9003OooOO0o.HISPj7KHQ7(iArr14, iArr7, iArr12);
                C9003OooOO0o.DxDJysLV5r(iArr14, iArr7, iArr14);
                C9003OooOO0o.cWbN6pumKk(SJowARcXwM.OooOOO(7, iArr14), iArr14);
                if (R7N8DF4OVS.OooO00o(iArr12)) {
                    break loop5;
                }
            }
            if (SJowARcXwM.OooO0oO(iArr6, iArr6, 7) != 0 || (iArr6[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr6, iArr5))) {
                C9003OooOO0o.Wja3o2vx62(iArr6);
            }
            c = 0;
            i = 1;
        }
        Wja3o2vx62.Wja3o2vx62(iArr5, iArr2, iArr7);
        C9003OooOO0o.DxDJysLV5r(iArr7, iArr, iArr7);
        C9003OooOO0o.SJowARcXwM(iArr7, iArr6);
        if (R7N8DF4OVS.BsUTWEAMAI(iArr3, iArr6)) {
            return new OooOOO0(iArr7);
        }
        return null;
    }

    public final boolean OooOO0() {
        return R7N8DF4OVS.cWbN6pumKk(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return R7N8DF4OVS.OooO0o(this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return R7N8DF4OVS.OooO00o(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return R7N8DF4OVS.OyIbF7L6XB(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[7];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 7) != 0 || (iArr[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr, C9003OooOO0o.HISPj7KHQ7))) {
            C9003OooOO0o.Wja3o2vx62(iArr);
        }
        return new OooOOO0(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[7];
        Wja3o2vx62.Wja3o2vx62(C9003OooOO0o.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new OooOOO0(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooOOO0)) {
            return false;
        }
        return R7N8DF4OVS.BsUTWEAMAI(this.R7N8DF4OVS, ((OooOOO0) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 7);
    }

    public OooOOO0(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
