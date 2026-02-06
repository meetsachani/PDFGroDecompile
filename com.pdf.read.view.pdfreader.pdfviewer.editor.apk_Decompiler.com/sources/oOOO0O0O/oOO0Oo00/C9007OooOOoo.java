package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOOoo  reason: case insensitive filesystem */
public final class C9007OooOOoo extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public C9007OooOOoo(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        int[] OooO0O0 = cWbN6pumKk.OooO0O0(bigInteger);
        if (OooO0O0[7] == -1) {
            int[] iArr = C9005OooOOo.HISPj7KHQ7;
            if (cWbN6pumKk.OooO0Oo(OooO0O0, iArr)) {
                cWbN6pumKk.OooOOO(iArr, OooO0O0);
            }
        }
        this.R7N8DF4OVS = OooO0O0;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C9005OooOOo.HISPj7KHQ7, ((C9007OooOOoo) oooO0Oo).R7N8DF4OVS, iArr);
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooO(iArr, this.R7N8DF4OVS, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr);
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        if (cWbN6pumKk.HISPj7KHQ7(this.R7N8DF4OVS, ((C9007OooOOoo) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[7] == -1 && cWbN6pumKk.OooO0Oo(iArr, C9005OooOOo.HISPj7KHQ7))) {
            C9005OooOOo.HISPj7KHQ7(iArr);
        }
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C9005OooOOo.SJowARcXwM(this.R7N8DF4OVS, ((C9007OooOOoo) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooO(this.R7N8DF4OVS, ((C9007OooOOoo) oooO0Oo).R7N8DF4OVS, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr);
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[8];
        int[] iArr2 = this.R7N8DF4OVS;
        int Wja3o2vx62 = C9005OooOOo.Wja3o2vx62(iArr2);
        int[] iArr3 = C9005OooOOo.HISPj7KHQ7;
        if (Wja3o2vx62 != 0) {
            cWbN6pumKk.OooOO0o(iArr3, iArr3, iArr);
        } else {
            cWbN6pumKk.OooOO0o(iArr3, iArr2, iArr);
        }
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        cWbN6pumKk.OooOO0O(this.R7N8DF4OVS, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr);
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (cWbN6pumKk.OooO0oO(iArr) || cWbN6pumKk.OooO0o0(iArr)) {
            return this;
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        cWbN6pumKk.OooOO0O(iArr, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        cWbN6pumKk.OooO(iArr3, iArr, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        C9005OooOOo.cWbN6pumKk(2, iArr3, iArr4, iArr2);
        cWbN6pumKk.OooO(iArr4, iArr3, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr4);
        C9005OooOOo.cWbN6pumKk(4, iArr4, iArr3, iArr2);
        cWbN6pumKk.OooO(iArr3, iArr4, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        C9005OooOOo.cWbN6pumKk(8, iArr3, iArr4, iArr2);
        cWbN6pumKk.OooO(iArr4, iArr3, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr4);
        C9005OooOOo.cWbN6pumKk(16, iArr4, iArr3, iArr2);
        cWbN6pumKk.OooO(iArr3, iArr4, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        C9005OooOOo.cWbN6pumKk(32, iArr3, iArr3, iArr2);
        cWbN6pumKk.OooO(iArr3, iArr, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        C9005OooOOo.cWbN6pumKk(96, iArr3, iArr3, iArr2);
        cWbN6pumKk.OooO(iArr3, iArr, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr3);
        C9005OooOOo.cWbN6pumKk(94, iArr3, iArr3, iArr2);
        cWbN6pumKk.OooOO0O(iArr3, iArr2);
        C9005OooOOo.BsUTWEAMAI(iArr2, iArr4);
        if (cWbN6pumKk.OyIbF7L6XB(iArr, iArr4)) {
            return new C9007OooOOoo(iArr3);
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
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 8) != 0 || (iArr[7] == -1 && cWbN6pumKk.OooO0Oo(iArr, C9005OooOOo.HISPj7KHQ7))) {
            C9005OooOOo.HISPj7KHQ7(iArr);
        }
        return new C9007OooOOoo(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C9005OooOOo.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C9007OooOOoo(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9007OooOOoo)) {
            return false;
        }
        return cWbN6pumKk.OyIbF7L6XB(this.R7N8DF4OVS, ((C9007OooOOoo) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 8);
    }

    public C9007OooOOoo(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
