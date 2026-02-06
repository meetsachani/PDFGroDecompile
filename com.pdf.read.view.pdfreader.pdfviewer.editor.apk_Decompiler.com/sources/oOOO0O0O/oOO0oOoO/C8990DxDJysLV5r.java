package oOOO0O0O.oOO0OOoO;

import com.artifex.sonui.editor.R;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0OOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8990DxDJysLV5r extends OooO00o {
    private static final int[] PRECOMP_POW2 = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};
    public static final BigInteger cWbN6pumKk = cWbN6pumKk.OooOOOO(C8993eyd3OXAZgV.HISPj7KHQ7);
    public int[] R7N8DF4OVS;

    public C8990DxDJysLV5r(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        int[] OooO0O0 = cWbN6pumKk.OooO0O0(bigInteger);
        while (true) {
            int[] iArr = C8993eyd3OXAZgV.HISPj7KHQ7;
            if (cWbN6pumKk.OooO0Oo(OooO0O0, iArr)) {
                cWbN6pumKk.OooOOO(iArr, OooO0O0);
            } else {
                this.R7N8DF4OVS = OooO0O0;
                return;
            }
        }
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C8993eyd3OXAZgV.HISPj7KHQ7, ((C8990DxDJysLV5r) oooO0Oo).R7N8DF4OVS, iArr);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr, this.R7N8DF4OVS, iArr);
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        cWbN6pumKk.HISPj7KHQ7(this.R7N8DF4OVS, ((C8990DxDJysLV5r) oooO0Oo).R7N8DF4OVS, iArr);
        if (cWbN6pumKk.OooO0Oo(iArr, C8993eyd3OXAZgV.HISPj7KHQ7)) {
            C8993eyd3OXAZgV.SJowARcXwM(iArr);
        }
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C8993eyd3OXAZgV.OyIbF7L6XB(this.R7N8DF4OVS, ((C8990DxDJysLV5r) oooO0Oo).R7N8DF4OVS, iArr);
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[8];
        C8993eyd3OXAZgV.Wja3o2vx62(this.R7N8DF4OVS, ((C8990DxDJysLV5r) oooO0Oo).R7N8DF4OVS, iArr);
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[8];
        int[] iArr2 = this.R7N8DF4OVS;
        int HISPj7KHQ7 = C8993eyd3OXAZgV.HISPj7KHQ7(iArr2);
        int[] iArr3 = C8993eyd3OXAZgV.HISPj7KHQ7;
        if (HISPj7KHQ7 != 0) {
            cWbN6pumKk.OooOO0o(iArr3, iArr3, iArr);
        } else {
            cWbN6pumKk.OooOO0o(iArr3, iArr2, iArr);
        }
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[8];
        C8993eyd3OXAZgV.R7N8DF4OVS(this.R7N8DF4OVS, iArr);
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (cWbN6pumKk.OooO0oO(iArr) || cWbN6pumKk.OooO0o0(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr, iArr2);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr2, iArr, iArr2);
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr2, iArr2);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr2, iArr3);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        C8993eyd3OXAZgV.cWbN6pumKk(iArr3, iArr4, 3);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr4, iArr2, iArr4);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr4, iArr2, 4);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr2, iArr3, iArr2);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr2, iArr4, 4);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr4, iArr3, iArr4);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr4, iArr3, 15);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr3, iArr4, iArr3);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr3, iArr4, 30);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr4, iArr3, iArr4);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr4, iArr3, 60);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr3, iArr4, iArr3);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr3, iArr4, 11);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr4, iArr2, iArr4);
        C8993eyd3OXAZgV.cWbN6pumKk(iArr4, iArr2, R.styleable.AppCompatTheme_windowNoTitle);
        C8993eyd3OXAZgV.Wja3o2vx62(iArr2, iArr3, iArr2);
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr2, iArr2);
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr2, iArr3);
        if (cWbN6pumKk.OyIbF7L6XB(iArr, iArr3)) {
            return new C8990DxDJysLV5r(iArr2);
        }
        C8993eyd3OXAZgV.Wja3o2vx62(iArr2, PRECOMP_POW2, iArr2);
        C8993eyd3OXAZgV.R7N8DF4OVS(iArr2, iArr3);
        if (cWbN6pumKk.OyIbF7L6XB(iArr, iArr3)) {
            return new C8990DxDJysLV5r(iArr2);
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
        SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 8);
        if (cWbN6pumKk.OooO0Oo(iArr, C8993eyd3OXAZgV.HISPj7KHQ7)) {
            C8993eyd3OXAZgV.SJowARcXwM(iArr);
        }
        return new C8990DxDJysLV5r(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[8];
        Wja3o2vx62.Wja3o2vx62(C8993eyd3OXAZgV.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C8990DxDJysLV5r(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8990DxDJysLV5r)) {
            return false;
        }
        return cWbN6pumKk.OyIbF7L6XB(this.R7N8DF4OVS, ((C8990DxDJysLV5r) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 8);
    }

    public C8990DxDJysLV5r(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
