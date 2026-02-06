package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOoO0  reason: case insensitive filesystem */
public final class C9012OooOoO0 extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public C9012OooOoO0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        int[] OooO0O0 = SJowARcXwM.OooO0O0(521, bigInteger);
        if (SJowARcXwM.OooO00o(OooO0O0, OooOo.HISPj7KHQ7, 17)) {
            for (int i = 0; i < 17; i++) {
                OooO0O0[i] = 0;
            }
        }
        this.R7N8DF4OVS = OooO0O0;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[17];
        Wja3o2vx62.Wja3o2vx62(OooOo.HISPj7KHQ7, ((C9012OooOoO0) oooO0Oo).R7N8DF4OVS, iArr);
        int[] iArr2 = new int[33];
        OooOo.Wja3o2vx62(iArr, this.R7N8DF4OVS, iArr2);
        OooOo.R7N8DF4OVS(iArr2, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[17];
        OooOo.HISPj7KHQ7(this.R7N8DF4OVS, ((C9012OooOoO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[17];
        OooOo.SJowARcXwM(this.R7N8DF4OVS, ((C9012OooOoO0) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[17];
        int[] iArr2 = new int[33];
        OooOo.Wja3o2vx62(this.R7N8DF4OVS, ((C9012OooOoO0) oooO0Oo).R7N8DF4OVS, iArr2);
        OooOo.R7N8DF4OVS(iArr2, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[17];
        int[] iArr2 = this.R7N8DF4OVS;
        int DxDJysLV5r = OooOo.DxDJysLV5r(iArr2);
        int[] iArr3 = OooOo.HISPj7KHQ7;
        if (DxDJysLV5r != 0) {
            SJowARcXwM.OooOOOo(17, iArr3, iArr3, iArr);
        } else {
            SJowARcXwM.OooOOOo(17, iArr3, iArr2, iArr);
        }
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[17];
        int[] iArr2 = new int[33];
        OooOo.eyd3OXAZgV(this.R7N8DF4OVS, iArr2);
        OooOo.R7N8DF4OVS(iArr2, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (SJowARcXwM.OooOO0O(17, iArr) || SJowARcXwM.OooOO0(17, iArr)) {
            return this;
        }
        int[] iArr2 = new int[33];
        int[] iArr3 = new int[17];
        int[] iArr4 = new int[17];
        OooOo.eyd3OXAZgV(iArr, iArr2);
        OooOo.R7N8DF4OVS(iArr2, iArr3);
        int i = 519;
        while (true) {
            i--;
            if (i <= 0) {
                break;
            }
            OooOo.eyd3OXAZgV(iArr3, iArr2);
            OooOo.R7N8DF4OVS(iArr2, iArr3);
        }
        OooOo.eyd3OXAZgV(iArr3, iArr2);
        OooOo.R7N8DF4OVS(iArr2, iArr4);
        if (SJowARcXwM.OooO00o(iArr, iArr4, 17)) {
            return new C9012OooOoO0(iArr3);
        }
        return null;
    }

    public final boolean OooOO0() {
        return SJowARcXwM.OooO0Oo(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return SJowARcXwM.OooOo00(17, this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return SJowARcXwM.OooOO0O(17, this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return SJowARcXwM.OooOO0(17, this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[17];
        int[] iArr2 = this.R7N8DF4OVS;
        int OooO0oO = SJowARcXwM.OooO0oO(iArr2, iArr, 16) + iArr2[16];
        if (OooO0oO > 511 || (OooO0oO == 511 && SJowARcXwM.OooO00o(iArr, OooOo.HISPj7KHQ7, 16))) {
            OooO0oO = (SJowARcXwM.OooO0o(iArr) + OooO0oO) & 511;
        }
        iArr[16] = OooO0oO;
        return new C9012OooOoO0(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[17];
        Wja3o2vx62.Wja3o2vx62(OooOo.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C9012OooOoO0(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9012OooOoO0)) {
            return false;
        }
        return SJowARcXwM.OooO00o(this.R7N8DF4OVS, ((C9012OooOoO0) obj).R7N8DF4OVS, 17);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 17);
    }

    public C9012OooOoO0(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
