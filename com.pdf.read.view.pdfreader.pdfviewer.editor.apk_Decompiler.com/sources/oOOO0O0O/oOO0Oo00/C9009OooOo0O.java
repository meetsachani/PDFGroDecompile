package oOOO0O0O.oOO0Oo00;

import com.artifex.sonui.editor.R;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO00o;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOo0O  reason: case insensitive filesystem */
public final class C9009OooOo0O extends OooO00o {
    public static final BigInteger cWbN6pumKk = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    public final int[] R7N8DF4OVS;

    public C9009OooOo0O(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(cWbN6pumKk) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        int[] OooO0O0 = SJowARcXwM.OooO0O0(384, bigInteger);
        if (OooO0O0[11] == -1) {
            int[] iArr = C9008OooOo0.HISPj7KHQ7;
            if (SJowARcXwM.OooO0o0(OooO0O0, iArr, 12)) {
                SJowARcXwM.OooOOoo(iArr, OooO0O0, 12);
            }
        }
        this.R7N8DF4OVS = OooO0O0;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[12];
        Wja3o2vx62.Wja3o2vx62(C9008OooOo0.HISPj7KHQ7, ((C9009OooOo0O) oooO0Oo).R7N8DF4OVS, iArr);
        int[] iArr2 = new int[24];
        C3595DxDJysLV5r.Oooo0O0(iArr, this.R7N8DF4OVS, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr);
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[12];
        if (SJowARcXwM.HISPj7KHQ7(12, this.R7N8DF4OVS, ((C9009OooOo0O) oooO0Oo).R7N8DF4OVS, iArr) != 0 || (iArr[11] == -1 && SJowARcXwM.OooO0o0(iArr, C9008OooOo0.HISPj7KHQ7, 12))) {
            C9008OooOo0.Wja3o2vx62(iArr);
        }
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[12];
        C9008OooOo0.SJowARcXwM(this.R7N8DF4OVS, ((C9009OooOo0O) oooO0Oo).R7N8DF4OVS, iArr);
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        C3595DxDJysLV5r.Oooo0O0(this.R7N8DF4OVS, ((C9009OooOo0O) oooO0Oo).R7N8DF4OVS, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr);
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo OooO0Oo() {
        int[] iArr = new int[12];
        int[] iArr2 = this.R7N8DF4OVS;
        int eyd3OXAZgV = C9008OooOo0.eyd3OXAZgV(iArr2);
        int[] iArr3 = C9008OooOo0.HISPj7KHQ7;
        if (eyd3OXAZgV != 0) {
            SJowARcXwM.OooOOOo(12, iArr3, iArr3, iArr);
        } else {
            SJowARcXwM.OooOOOo(12, iArr3, iArr2, iArr);
        }
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo OooO0o() {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        C3595DxDJysLV5r.OoooO0O(this.R7N8DF4OVS, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr);
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        int[] iArr = this.R7N8DF4OVS;
        if (SJowARcXwM.OooOO0O(12, iArr) || SJowARcXwM.OooOO0(12, iArr)) {
            return this;
        }
        int[] iArr2 = new int[24];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        int[] iArr6 = new int[12];
        C3595DxDJysLV5r.OoooO0O(iArr, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr3);
        C3595DxDJysLV5r.Oooo0O0(iArr3, iArr, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr3);
        C9008OooOo0.cWbN6pumKk(2, iArr3, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr3, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C3595DxDJysLV5r.OoooO0O(iArr4, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(5, iArr4, iArr5, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr5, iArr4, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr5);
        C9008OooOo0.cWbN6pumKk(5, iArr5, iArr6, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr6, iArr4, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr6);
        C9008OooOo0.cWbN6pumKk(15, iArr6, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr6, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(2, iArr4, iArr5, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr3, iArr5, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr3);
        C9008OooOo0.cWbN6pumKk(28, iArr5, iArr5, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr5, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(60, iArr4, iArr5, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr5, iArr4, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr5);
        C9008OooOo0.cWbN6pumKk(R.styleable.AppCompatTheme_windowNoTitle, iArr5, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr5, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(15, iArr4, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr6, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(33, iArr4, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr3, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(64, iArr4, iArr4, iArr2);
        C3595DxDJysLV5r.Oooo0O0(iArr4, iArr, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        C9008OooOo0.cWbN6pumKk(30, iArr4, iArr3, iArr2);
        C3595DxDJysLV5r.OoooO0O(iArr3, iArr2);
        C9008OooOo0.BsUTWEAMAI(iArr2, iArr4);
        if (SJowARcXwM.OooO00o(iArr, iArr4, 12)) {
            return new C9009OooOo0O(iArr3);
        }
        return null;
    }

    public final boolean OooOO0() {
        return SJowARcXwM.OooO0Oo(this.R7N8DF4OVS) == 1;
    }

    public final BigInteger OooOO0O() {
        return SJowARcXwM.OooOo00(12, this.R7N8DF4OVS);
    }

    public final boolean OyIbF7L6XB() {
        return SJowARcXwM.OooOO0O(12, this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return cWbN6pumKk.bitLength();
    }

    public final boolean SJowARcXwM() {
        return SJowARcXwM.OooOO0(12, this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        int[] iArr = new int[12];
        if (SJowARcXwM.OooO0oO(this.R7N8DF4OVS, iArr, 12) != 0 || (iArr[11] == -1 && SJowARcXwM.OooO0o0(iArr, C9008OooOo0.HISPj7KHQ7, 12))) {
            C9008OooOo0.Wja3o2vx62(iArr);
        }
        return new C9009OooOo0O(iArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        int[] iArr = new int[12];
        Wja3o2vx62.Wja3o2vx62(C9008OooOo0.HISPj7KHQ7, this.R7N8DF4OVS, iArr);
        return new C9009OooOo0O(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9009OooOo0O)) {
            return false;
        }
        return SJowARcXwM.OooO00o(this.R7N8DF4OVS, ((C9009OooOo0O) obj).R7N8DF4OVS, 12);
    }

    public final int hashCode() {
        return cWbN6pumKk.hashCode() ^ C3607eyd3OXAZgV.OooOoo0(this.R7N8DF4OVS, 12);
    }

    public C9009OooOo0O(int[] iArr) {
        this.R7N8DF4OVS = iArr;
    }
}
