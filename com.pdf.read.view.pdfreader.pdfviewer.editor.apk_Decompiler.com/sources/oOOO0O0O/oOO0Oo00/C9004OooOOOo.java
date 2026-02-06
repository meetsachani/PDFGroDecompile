package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOOOo  reason: case insensitive filesystem */
public final class C9004OooOOOo extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));
    public final int[] R7N8DF4OVS;

    public C9004OooOOOo(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        int[] OooO0O0 = cWbN6pumKk.OooO0O0(bigInteger);
        if (OooO0O0[7] == -1) {
            int[] iArr = OooOOOO.HISPj7KHQ7;
            if (cWbN6pumKk.OooO0Oo(OooO0O0, iArr)) {
                cWbN6pumKk.OooOOO(iArr, OooO0O0);
            }
        }
        this.R7N8DF4OVS = OooO0O0;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(OooOOOO.HISPj7KHQ7, ((C9004OooOOOo) oooO0Oo).R7N8DF4OVS, iArr);
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooO(iArr, this.R7N8DF4OVS, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr);
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        if (cWbN6pumKk.HISPj7KHQ7(this.R7N8DF4OVS, ((C9004OooOOOo) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[7] == -1 && cWbN6pumKk.OooO0Oo(iArr, OooOOOO.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(8, 977, iArr);
        }
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        OooOOOO.cWbN6pumKk(this.R7N8DF4OVS, ((C9004OooOOOo) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooO(this.R7N8DF4OVS, ((C9004OooOOOo) oooO0Oo).R7N8DF4OVS, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr);
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[8];
        int[] iArr2 = this.R7N8DF4OVS;
        int HISPj7KHQ7 = OooOOOO.HISPj7KHQ7(iArr2);
        int[] iArr3 = OooOOOO.HISPj7KHQ7;
        if (HISPj7KHQ7 != 0) {
            cWbN6pumKk.OooOO0o(iArr3, iArr3, iArr);
        } else {
            cWbN6pumKk.OooOO0o(iArr3, iArr2, iArr);
        }
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooOO0O(this.R7N8DF4OVS, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr);
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (cWbN6pumKk.OooO0oO(iArr) || cWbN6pumKk.OooO0o0(iArr)) {
            return this;
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[8];
        cWbN6pumKk.OooOO0O(iArr, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr3);
        cWbN6pumKk.OooO(iArr3, iArr, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr3);
        int[] iArr4 = new int[8];
        cWbN6pumKk.OooOO0O(iArr3, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr4);
        cWbN6pumKk.OooO(iArr4, iArr, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr4);
        int[] iArr5 = new int[8];
        OooOOOO.R7N8DF4OVS(3, iArr4, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr4, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        OooOOOO.R7N8DF4OVS(3, iArr5, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr4, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        OooOOOO.R7N8DF4OVS(2, iArr5, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr3, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        int[] iArr6 = new int[8];
        OooOOOO.R7N8DF4OVS(11, iArr5, iArr6, iArr2);
        cWbN6pumKk.OooO(iArr6, iArr5, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr6);
        OooOOOO.R7N8DF4OVS(22, iArr6, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr6, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        int[] iArr7 = new int[8];
        OooOOOO.R7N8DF4OVS(44, iArr5, iArr7, iArr2);
        cWbN6pumKk.OooO(iArr7, iArr5, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr7);
        int[] iArr8 = new int[8];
        OooOOOO.R7N8DF4OVS(88, iArr7, iArr8, iArr2);
        cWbN6pumKk.OooO(iArr8, iArr7, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr8);
        OooOOOO.R7N8DF4OVS(44, iArr8, iArr7, iArr2);
        cWbN6pumKk.OooO(iArr7, iArr5, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr7);
        OooOOOO.R7N8DF4OVS(3, iArr7, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr4, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        OooOOOO.R7N8DF4OVS(23, iArr5, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr6, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        OooOOOO.R7N8DF4OVS(6, iArr5, iArr5, iArr2);
        cWbN6pumKk.OooO(iArr5, iArr3, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr5);
        OooOOOO.R7N8DF4OVS(2, iArr5, iArr5, iArr2);
        cWbN6pumKk.OooOO0O(iArr5, iArr2);
        OooOOOO.DxDJysLV5r(iArr2, iArr3);
        if (cWbN6pumKk.OyIbF7L6XB(iArr, iArr3)) {
            return new C9004OooOOOo(iArr5);
        }
        return null;
    }

    public final boolean OooOO0() {
        return cWbN6pumKk.OooO0OO(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return cWbN6pumKk.OooOOOO(this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return cWbN6pumKk.OooO0oO(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return cWbN6pumKk.OooO0o0(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[8];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 8) != 0 || (iArr[7] == -1 && cWbN6pumKk.OooO0Oo(iArr, OooOOOO.HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(8, 977, iArr);
        }
        return new C9004OooOOOo(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(OooOOOO.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C9004OooOOOo(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9004OooOOOo)) {
            return false;
        }
        return cWbN6pumKk.OyIbF7L6XB(this.R7N8DF4OVS, ((C9004OooOOOo) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 8);
    }

    public C9004OooOOOo(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
