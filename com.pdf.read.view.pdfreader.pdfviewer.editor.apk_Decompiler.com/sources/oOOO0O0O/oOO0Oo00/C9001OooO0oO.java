package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooO0oO  reason: case insensitive filesystem */
public final class C9001OooO0oO extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public C9001OooO0oO(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        int[] OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(bigInteger);
        if (OyIbF7L6XB[5] == -1) {
            int[] iArr = OooO0o.HISPj7KHQ7;
            if (BsUTWEAMAI.OooO0O0(OyIbF7L6XB, iArr)) {
                BsUTWEAMAI.OooOO0o(iArr, OyIbF7L6XB);
            }
        }
        this.R7N8DF4OVS = OyIbF7L6XB;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[6];
        Wja3o2vx62.Wja3o2vx62(OooO0o.HISPj7KHQ7, ((C9001OooO0oO) oooO0Oo).R7N8DF4OVS, iArr);
        OooO0o.eyd3OXAZgV(iArr, this.R7N8DF4OVS, iArr);
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[6];
        if (BsUTWEAMAI.HISPj7KHQ7(this.R7N8DF4OVS, ((C9001OooO0oO) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[5] == -1 && BsUTWEAMAI.OooO0O0(iArr, OooO0o.HISPj7KHQ7))) {
            OooO0o.HISPj7KHQ7(iArr);
        }
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[6];
        OooO0o.OyIbF7L6XB(this.R7N8DF4OVS, ((C9001OooO0oO) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[6];
        OooO0o.eyd3OXAZgV(this.R7N8DF4OVS, ((C9001OooO0oO) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[6];
        int[] iArr2 = this.R7N8DF4OVS;
        int Wja3o2vx62 = OooO0o.Wja3o2vx62(iArr2);
        int[] iArr3 = OooO0o.HISPj7KHQ7;
        if (Wja3o2vx62 != 0) {
            BsUTWEAMAI.OooOO0(iArr3, iArr3, iArr);
        } else {
            BsUTWEAMAI.OooOO0(iArr3, iArr2, iArr);
        }
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[6];
        OooO0o.cWbN6pumKk(this.R7N8DF4OVS, iArr);
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (BsUTWEAMAI.OooO0o0(iArr) || BsUTWEAMAI.OooO0OO(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        int[] iArr3 = new int[6];
        OooO0o.cWbN6pumKk(iArr, iArr2);
        OooO0o.eyd3OXAZgV(iArr2, iArr, iArr2);
        OooO0o.SJowARcXwM(iArr2, iArr3, 2);
        OooO0o.eyd3OXAZgV(iArr3, iArr2, iArr3);
        OooO0o.SJowARcXwM(iArr3, iArr2, 4);
        OooO0o.eyd3OXAZgV(iArr2, iArr3, iArr2);
        OooO0o.SJowARcXwM(iArr2, iArr3, 8);
        OooO0o.eyd3OXAZgV(iArr3, iArr2, iArr3);
        OooO0o.SJowARcXwM(iArr3, iArr2, 16);
        OooO0o.eyd3OXAZgV(iArr2, iArr3, iArr2);
        OooO0o.SJowARcXwM(iArr2, iArr3, 32);
        OooO0o.eyd3OXAZgV(iArr3, iArr2, iArr3);
        OooO0o.SJowARcXwM(iArr3, iArr2, 64);
        OooO0o.eyd3OXAZgV(iArr2, iArr3, iArr2);
        OooO0o.SJowARcXwM(iArr2, iArr2, 62);
        OooO0o.cWbN6pumKk(iArr2, iArr3);
        if (BsUTWEAMAI.SJowARcXwM(iArr, iArr3)) {
            return new C9001OooO0oO(iArr2);
        }
        return null;
    }

    public final boolean OooOO0() {
        return BsUTWEAMAI.OooO00o(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return BsUTWEAMAI.OooOOO0(this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return BsUTWEAMAI.OooO0o0(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return BsUTWEAMAI.OooO0OO(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[6];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 6) != 0 || (iArr[5] == -1 && BsUTWEAMAI.OooO0O0(iArr, OooO0o.HISPj7KHQ7))) {
            OooO0o.HISPj7KHQ7(iArr);
        }
        return new C9001OooO0oO(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[6];
        Wja3o2vx62.Wja3o2vx62(OooO0o.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C9001OooO0oO(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9001OooO0oO)) {
            return false;
        }
        return BsUTWEAMAI.SJowARcXwM(this.R7N8DF4OVS, ((C9001OooO0oO) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 6);
    }

    public C9001OooO0oO(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
