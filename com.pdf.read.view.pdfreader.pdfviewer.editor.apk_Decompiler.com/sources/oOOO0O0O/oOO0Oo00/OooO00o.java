package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OoO0.DxDJysLV5r;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooO00o extends oOOO0O0O.oOO0OOo.OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));
    public final int[] R7N8DF4OVS;

    public OooO00o(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        int[] BsUTWEAMAI = DxDJysLV5r.BsUTWEAMAI(bigInteger);
        if (BsUTWEAMAI[4] == -1) {
            int[] iArr = OyIbF7L6XB.HISPj7KHQ7;
            if (DxDJysLV5r.cWbN6pumKk(BsUTWEAMAI, iArr)) {
                DxDJysLV5r.OooO0o0(iArr, BsUTWEAMAI);
            }
        }
        this.R7N8DF4OVS = BsUTWEAMAI;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[5];
        Wja3o2vx62.Wja3o2vx62(OyIbF7L6XB.HISPj7KHQ7, ((OooO00o) oooO0Oo).R7N8DF4OVS, iArr);
        OyIbF7L6XB.Wja3o2vx62(iArr, this.R7N8DF4OVS, iArr);
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[5];
        if (DxDJysLV5r.HISPj7KHQ7(this.R7N8DF4OVS, ((OooO00o) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[4] == -1 && DxDJysLV5r.cWbN6pumKk(iArr, OyIbF7L6XB.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(5, 21389, iArr);
        }
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[5];
        OyIbF7L6XB.SJowARcXwM(this.R7N8DF4OVS, ((OooO00o) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[5];
        OyIbF7L6XB.Wja3o2vx62(this.R7N8DF4OVS, ((OooO00o) oooO0Oo).R7N8DF4OVS, iArr);
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[5];
        int[] iArr2 = this.R7N8DF4OVS;
        int HISPj7KHQ7 = OyIbF7L6XB.HISPj7KHQ7(iArr2);
        int[] iArr3 = OyIbF7L6XB.HISPj7KHQ7;
        if (HISPj7KHQ7 != 0) {
            DxDJysLV5r.OooO0Oo(iArr3, iArr3, iArr);
        } else {
            DxDJysLV5r.OooO0Oo(iArr3, iArr2, iArr);
        }
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[5];
        OyIbF7L6XB.R7N8DF4OVS(this.R7N8DF4OVS, iArr);
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (DxDJysLV5r.OyIbF7L6XB(iArr) || DxDJysLV5r.SJowARcXwM(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        OyIbF7L6XB.R7N8DF4OVS(iArr, iArr2);
        OyIbF7L6XB.Wja3o2vx62(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        OyIbF7L6XB.R7N8DF4OVS(iArr2, iArr3);
        OyIbF7L6XB.Wja3o2vx62(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        OyIbF7L6XB.R7N8DF4OVS(iArr3, iArr4);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr5, 3);
        OyIbF7L6XB.Wja3o2vx62(iArr5, iArr3, iArr5);
        OyIbF7L6XB.cWbN6pumKk(iArr5, iArr4, 7);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr5, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr5, 3);
        OyIbF7L6XB.Wja3o2vx62(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        OyIbF7L6XB.cWbN6pumKk(iArr5, iArr6, 14);
        OyIbF7L6XB.Wja3o2vx62(iArr6, iArr4, iArr6);
        OyIbF7L6XB.cWbN6pumKk(iArr6, iArr4, 31);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr6, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr6, 62);
        OyIbF7L6XB.Wja3o2vx62(iArr6, iArr4, iArr6);
        OyIbF7L6XB.cWbN6pumKk(iArr6, iArr4, 3);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr3, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr4, 18);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr5, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr4, 2);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr4, 3);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr2, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr4, 6);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr3, iArr4);
        OyIbF7L6XB.cWbN6pumKk(iArr4, iArr4, 2);
        OyIbF7L6XB.Wja3o2vx62(iArr4, iArr, iArr4);
        OyIbF7L6XB.R7N8DF4OVS(iArr4, iArr2);
        if (DxDJysLV5r.DxDJysLV5r(iArr, iArr2)) {
            return new OooO00o(iArr4);
        }
        return null;
    }

    public final boolean OooOO0() {
        return DxDJysLV5r.R7N8DF4OVS(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return DxDJysLV5r.OooO0o(this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return DxDJysLV5r.OyIbF7L6XB(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return DxDJysLV5r.SJowARcXwM(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[5];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 5) != 0 || (iArr[4] == -1 && DxDJysLV5r.cWbN6pumKk(iArr, OyIbF7L6XB.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(5, 21389, iArr);
        }
        return new OooO00o(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[5];
        Wja3o2vx62.Wja3o2vx62(OyIbF7L6XB.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new OooO00o(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        return DxDJysLV5r.DxDJysLV5r(this.R7N8DF4OVS, ((OooO00o) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 5);
    }

    public OooO00o(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
