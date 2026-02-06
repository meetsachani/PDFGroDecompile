package oOOO0O0O.oOO0OOoo;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8996eyd3OXAZgV extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public C8996eyd3OXAZgV(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        int[] OooO0O0 = cWbN6pumKk.OooO0O0(bigInteger);
        if ((OooO0O0[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = C8995Wja3o2vx62.HISPj7KHQ7;
            if (cWbN6pumKk.OooO0Oo(OooO0O0, iArr)) {
                cWbN6pumKk.OooOOO(iArr, OooO0O0);
            }
        }
        this.R7N8DF4OVS = OooO0O0;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C8995Wja3o2vx62.HISPj7KHQ7, ((C8996eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        C8995Wja3o2vx62.DxDJysLV5r(iArr, this.R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C8995Wja3o2vx62.HISPj7KHQ7(this.R7N8DF4OVS, ((C8996eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C8995Wja3o2vx62.OooO00o(this.R7N8DF4OVS, ((C8996eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C8995Wja3o2vx62.DxDJysLV5r(this.R7N8DF4OVS, ((C8996eyd3OXAZgV) oooO0Oo).R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[8];
        int[] iArr2 = this.R7N8DF4OVS;
        int eyd3OXAZgV = C8995Wja3o2vx62.eyd3OXAZgV(iArr2);
        int[] iArr3 = C8995Wja3o2vx62.HISPj7KHQ7;
        if (eyd3OXAZgV != 0) {
            cWbN6pumKk.OooOO0o(iArr3, iArr3, iArr);
        } else {
            cWbN6pumKk.OooOO0o(iArr3, iArr2, iArr);
        }
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[8];
        C8995Wja3o2vx62.SJowARcXwM(this.R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (cWbN6pumKk.OooO0oO(iArr) || cWbN6pumKk.OooO0o0(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        C8995Wja3o2vx62.SJowARcXwM(iArr, iArr2);
        C8995Wja3o2vx62.DxDJysLV5r(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        C8995Wja3o2vx62.OyIbF7L6XB(iArr2, iArr3, 2);
        C8995Wja3o2vx62.DxDJysLV5r(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[8];
        C8995Wja3o2vx62.OyIbF7L6XB(iArr3, iArr4, 2);
        C8995Wja3o2vx62.DxDJysLV5r(iArr4, iArr2, iArr4);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr4, iArr2, 6);
        C8995Wja3o2vx62.DxDJysLV5r(iArr2, iArr4, iArr2);
        int[] iArr5 = new int[8];
        C8995Wja3o2vx62.OyIbF7L6XB(iArr2, iArr5, 12);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr2, iArr5);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr2, 6);
        C8995Wja3o2vx62.DxDJysLV5r(iArr2, iArr4, iArr2);
        C8995Wja3o2vx62.SJowARcXwM(iArr2, iArr4);
        C8995Wja3o2vx62.DxDJysLV5r(iArr4, iArr, iArr4);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr4, iArr5, 31);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr4, iArr2);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr5, 32);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr2, iArr5);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr5, 62);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr2, iArr5);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr5, 4);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr3, iArr5);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr5, 32);
        C8995Wja3o2vx62.DxDJysLV5r(iArr5, iArr, iArr5);
        C8995Wja3o2vx62.OyIbF7L6XB(iArr5, iArr5, 62);
        C8995Wja3o2vx62.SJowARcXwM(iArr5, iArr3);
        if (cWbN6pumKk.OyIbF7L6XB(iArr, iArr3)) {
            return new C8996eyd3OXAZgV(iArr5);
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
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 8) != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && cWbN6pumKk.OooO0Oo(iArr, C8995Wja3o2vx62.HISPj7KHQ7))) {
            C8995Wja3o2vx62.Wja3o2vx62(iArr);
        }
        return new C8996eyd3OXAZgV(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C8995Wja3o2vx62.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8996eyd3OXAZgV)) {
            return false;
        }
        return cWbN6pumKk.OyIbF7L6XB(this.R7N8DF4OVS, ((C8996eyd3OXAZgV) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 8);
    }

    public C8996eyd3OXAZgV(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
