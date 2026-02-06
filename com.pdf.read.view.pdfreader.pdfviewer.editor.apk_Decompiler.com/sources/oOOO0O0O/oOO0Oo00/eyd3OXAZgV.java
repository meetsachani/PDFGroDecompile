package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class eyd3OXAZgV extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public eyd3OXAZgV(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        } else if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            throw new IllegalArgumentException();
        } else {
            int[] iArr = new int[4];
            for (int i = 0; i < 4; i++) {
                iArr[i] = bigInteger.intValue();
                bigInteger = bigInteger.shiftRight(32);
            }
            if ((iArr[3] >>> 1) >= 2147483646) {
                int[] iArr2 = Wja3o2vx62.HISPj7KHQ7;
                if (oOOO0O0O.oOO0OoO0.eyd3OXAZgV.DxDJysLV5r(iArr, iArr2)) {
                    long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
                    iArr[0] = (int) j;
                    long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
                    iArr[1] = (int) j2;
                    long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
                    iArr[2] = (int) j3;
                    iArr[3] = (int) (((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32));
                }
            }
            this.R7N8DF4OVS = iArr;
        }
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[4];
        Wja3o2vx62.Wja3o2vx62(Wja3o2vx62.HISPj7KHQ7, ((eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        Wja3o2vx62.DxDJysLV5r(iArr, this.R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[4];
        Wja3o2vx62.HISPj7KHQ7(this.R7N8DF4OVS, ((eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[4];
        Wja3o2vx62.OooO00o(this.R7N8DF4OVS, ((eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[4];
        Wja3o2vx62.DxDJysLV5r(this.R7N8DF4OVS, ((eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[4];
        int[] iArr2 = this.R7N8DF4OVS;
        int eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(iArr2);
        int[] iArr3 = Wja3o2vx62.HISPj7KHQ7;
        if (eyd3OXAZgV != 0) {
            oOOO0O0O.oOO0OoO0.eyd3OXAZgV.OyIbF7L6XB(iArr3, iArr3, iArr);
        } else {
            oOOO0O0O.oOO0OoO0.eyd3OXAZgV.OyIbF7L6XB(iArr3, iArr2, iArr);
        }
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[4];
        Wja3o2vx62.SJowARcXwM(this.R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (oOOO0O0O.oOO0OoO0.eyd3OXAZgV.R7N8DF4OVS(iArr) || oOOO0O0O.oOO0OoO0.eyd3OXAZgV.BsUTWEAMAI(iArr)) {
            return this;
        }
        int[] iArr2 = new int[4];
        Wja3o2vx62.SJowARcXwM(iArr, iArr2);
        Wja3o2vx62.DxDJysLV5r(iArr2, iArr, iArr2);
        int[] iArr3 = new int[4];
        Wja3o2vx62.OyIbF7L6XB(iArr2, iArr3, 2);
        Wja3o2vx62.DxDJysLV5r(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[4];
        Wja3o2vx62.OyIbF7L6XB(iArr3, iArr4, 4);
        Wja3o2vx62.DxDJysLV5r(iArr4, iArr3, iArr4);
        Wja3o2vx62.OyIbF7L6XB(iArr4, iArr3, 2);
        Wja3o2vx62.DxDJysLV5r(iArr3, iArr2, iArr3);
        Wja3o2vx62.OyIbF7L6XB(iArr3, iArr2, 10);
        Wja3o2vx62.DxDJysLV5r(iArr2, iArr3, iArr2);
        Wja3o2vx62.OyIbF7L6XB(iArr2, iArr4, 10);
        Wja3o2vx62.DxDJysLV5r(iArr4, iArr3, iArr4);
        Wja3o2vx62.SJowARcXwM(iArr4, iArr3);
        Wja3o2vx62.DxDJysLV5r(iArr3, iArr, iArr3);
        Wja3o2vx62.OyIbF7L6XB(iArr3, iArr3, 95);
        Wja3o2vx62.SJowARcXwM(iArr3, iArr4);
        for (int i = 3; i >= 0; i--) {
            if (iArr[i] != iArr4[i]) {
                return null;
            }
        }
        return new eyd3OXAZgV(iArr3);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) == 1;
    }

    public final BigInteger OooOO0O() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 4; i++) {
            int i2 = this.R7N8DF4OVS[i];
            if (i2 != 0) {
                C4651Wja3o2vx62.OooOoo0(i2, (3 - i) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public final boolean OyIbF7L6XB() {
        return oOOO0O0O.oOO0OoO0.eyd3OXAZgV.R7N8DF4OVS(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return oOOO0O0O.oOO0OoO0.eyd3OXAZgV.BsUTWEAMAI(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[4];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 4) != 0 || ((iArr[3] >>> 1) >= 2147483646 && oOOO0O0O.oOO0OoO0.eyd3OXAZgV.DxDJysLV5r(iArr, Wja3o2vx62.HISPj7KHQ7))) {
            Wja3o2vx62.Wja3o2vx62(iArr);
        }
        return new eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[4];
        Wja3o2vx62.Wja3o2vx62(Wja3o2vx62.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new eyd3OXAZgV(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        int[] iArr = this.R7N8DF4OVS;
        int[] iArr2 = ((eyd3OXAZgV) obj).R7N8DF4OVS;
        for (int i = 3; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 4);
    }

    public eyd3OXAZgV(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
