package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.R7N8DF4OVS;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooOO0 extends OooO00o {
    private static final int[] PRECOMP_POW2 = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));
    public final int[] R7N8DF4OVS;

    public OooOO0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        int[] R7N8DF4OVS2 = R7N8DF4OVS.R7N8DF4OVS(bigInteger);
        if (R7N8DF4OVS2[6] == -1 && R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS2, OooO.HISPj7KHQ7)) {
            SJowARcXwM.Wja3o2vx62(7, 6803, R7N8DF4OVS2);
        }
        this.R7N8DF4OVS = R7N8DF4OVS2;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        Wja3o2vx62.Wja3o2vx62(OooO.HISPj7KHQ7, ((OooOO0) oooO0Oo).R7N8DF4OVS, iArr);
        OooO.Wja3o2vx62(iArr, this.R7N8DF4OVS, iArr);
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        if (R7N8DF4OVS.HISPj7KHQ7(this.R7N8DF4OVS, ((OooOO0) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr, OooO.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(7, 6803, iArr);
        }
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        OooO.SJowARcXwM(this.R7N8DF4OVS, ((OooOO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[7];
        OooO.Wja3o2vx62(this.R7N8DF4OVS, ((OooOO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[7];
        int[] iArr2 = this.R7N8DF4OVS;
        int HISPj7KHQ7 = OooO.HISPj7KHQ7(iArr2);
        int[] iArr3 = OooO.HISPj7KHQ7;
        if (HISPj7KHQ7 != 0) {
            R7N8DF4OVS.OooO0o0(iArr3, iArr3, iArr);
        } else {
            R7N8DF4OVS.OooO0o0(iArr3, iArr2, iArr);
        }
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[7];
        OooO.R7N8DF4OVS(this.R7N8DF4OVS, iArr);
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (R7N8DF4OVS.OooO00o(iArr) || R7N8DF4OVS.OyIbF7L6XB(iArr)) {
            return this;
        }
        int[] iArr2 = new int[7];
        OooO.R7N8DF4OVS(iArr, iArr2);
        OooO.Wja3o2vx62(iArr2, iArr, iArr2);
        OooO.R7N8DF4OVS(iArr2, iArr2);
        OooO.Wja3o2vx62(iArr2, iArr, iArr2);
        int[] iArr3 = new int[7];
        OooO.R7N8DF4OVS(iArr2, iArr3);
        OooO.Wja3o2vx62(iArr3, iArr, iArr3);
        int[] iArr4 = new int[7];
        OooO.cWbN6pumKk(iArr3, iArr4, 4);
        OooO.Wja3o2vx62(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[7];
        OooO.cWbN6pumKk(iArr4, iArr5, 3);
        OooO.Wja3o2vx62(iArr5, iArr2, iArr5);
        OooO.cWbN6pumKk(iArr5, iArr5, 8);
        OooO.Wja3o2vx62(iArr5, iArr4, iArr5);
        OooO.cWbN6pumKk(iArr5, iArr4, 4);
        OooO.Wja3o2vx62(iArr4, iArr3, iArr4);
        OooO.cWbN6pumKk(iArr4, iArr3, 19);
        OooO.Wja3o2vx62(iArr3, iArr5, iArr3);
        int[] iArr6 = new int[7];
        OooO.cWbN6pumKk(iArr3, iArr6, 42);
        OooO.Wja3o2vx62(iArr6, iArr3, iArr6);
        OooO.cWbN6pumKk(iArr6, iArr3, 23);
        OooO.Wja3o2vx62(iArr3, iArr4, iArr3);
        OooO.cWbN6pumKk(iArr3, iArr4, 84);
        OooO.Wja3o2vx62(iArr4, iArr6, iArr4);
        OooO.cWbN6pumKk(iArr4, iArr4, 20);
        OooO.Wja3o2vx62(iArr4, iArr5, iArr4);
        OooO.cWbN6pumKk(iArr4, iArr4, 3);
        OooO.Wja3o2vx62(iArr4, iArr, iArr4);
        OooO.cWbN6pumKk(iArr4, iArr4, 2);
        OooO.Wja3o2vx62(iArr4, iArr, iArr4);
        OooO.cWbN6pumKk(iArr4, iArr4, 4);
        OooO.Wja3o2vx62(iArr4, iArr2, iArr4);
        OooO.R7N8DF4OVS(iArr4, iArr4);
        OooO.R7N8DF4OVS(iArr4, iArr6);
        if (R7N8DF4OVS.BsUTWEAMAI(iArr, iArr6)) {
            return new OooOO0(iArr4);
        }
        OooO.Wja3o2vx62(iArr4, PRECOMP_POW2, iArr4);
        OooO.R7N8DF4OVS(iArr4, iArr6);
        if (R7N8DF4OVS.BsUTWEAMAI(iArr, iArr6)) {
            return new OooOO0(iArr4);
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
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 7) != 0 || (iArr[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr, OooO.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(7, 6803, iArr);
        }
        return new OooOO0(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[7];
        Wja3o2vx62.Wja3o2vx62(OooO.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new OooOO0(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        return R7N8DF4OVS.BsUTWEAMAI(this.R7N8DF4OVS, ((OooOO0) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 7);
    }

    public OooOO0(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
