package oOOO0O0O.oOO0Oo00;

import com.artifex.sonui.editor.R;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooOOO  reason: case insensitive filesystem */
public final class C9032OoooOOO extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9032OoooOOO(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(239, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9032OoooOOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9032OoooOOO(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[4];
        o000oOoO.R7N8DF4OVS(this.R7N8DF4OVS, ((C9032OoooOOO) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9032OoooOOO(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9032OoooOOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9032OoooOOO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9032OoooOOO) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        o000oOoO.eyd3OXAZgV(this.R7N8DF4OVS, jArr, jArr5);
        o000oOoO.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        o000oOoO.eyd3OXAZgV(jArr2, jArr3, jArr6);
        o000oOoO.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        o000oOoO.cWbN6pumKk(jArr4, jArr7);
        return new C9032OoooOOO(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[4];
        o000oOoO.SJowARcXwM(this.R7N8DF4OVS, jArr);
        return new C9032OoooOOO(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = new long[4];
        long[] jArr2 = this.R7N8DF4OVS;
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr2[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr2[1]);
        long j = (eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32);
        long j2 = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr2[2]);
        long eyd3OXAZgV4 = HISPj7KHQ7.eyd3OXAZgV(jArr2[3]);
        long j3 = (eyd3OXAZgV3 & 4294967295L) | (eyd3OXAZgV4 << 32);
        long j4 = (eyd3OXAZgV3 >>> 32) | (eyd3OXAZgV4 & -4294967296L);
        long j5 = j4 >>> 49;
        long j6 = (j2 >>> 49) | (j4 << 15);
        long j7 = j4 ^ (j2 << 15);
        long[] jArr3 = new long[8];
        int[] iArr = {39, R.styleable.AppCompatTheme_windowNoTitle};
        int i = 0;
        for (int i2 = 2; i < i2; i2 = 2) {
            int i3 = iArr[i];
            int i4 = i3 >>> 6;
            int i5 = i3 & 63;
            jArr3[i4] = jArr3[i4] ^ (j2 << i5);
            int i6 = i4 + 1;
            int i7 = -i5;
            jArr3[i6] = jArr3[i6] ^ ((j7 << i5) | (j2 >>> i7));
            int i8 = i4 + 2;
            jArr3[i8] = jArr3[i8] ^ ((j6 << i5) | (j7 >>> i7));
            int i9 = i4 + 3;
            jArr3[i9] = jArr3[i9] ^ ((j5 << i5) | (j6 >>> i7));
            int i10 = i4 + 4;
            jArr3[i10] = jArr3[i10] ^ (j5 >>> i7);
            i++;
        }
        o000oOoO.cWbN6pumKk(jArr3, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j3;
        return new C9032OoooOOO(jArr);
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9032OoooOOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9032OoooOOO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        HISPj7KHQ7.Wja3o2vx62(4, this.R7N8DF4OVS, jArr4);
        o000oOoO.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        o000oOoO.eyd3OXAZgV(jArr, jArr2, jArr5);
        o000oOoO.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        o000oOoO.cWbN6pumKk(jArr3, jArr6);
        return new C9032OoooOOO(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        o000oOoO.OyIbF7L6XB(i, this.R7N8DF4OVS, jArr);
        return new C9032OoooOOO(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        return cWbN6pumKk.OooOOOo(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.R7N8DF4OVS;
        cWbN6pumKk.cWbN6pumKk(jArr3, jArr);
        for (int i = 1; i < 239; i += 2) {
            o000oOoO.BsUTWEAMAI(jArr, jArr2);
            o000oOoO.cWbN6pumKk(jArr2, jArr);
            o000oOoO.BsUTWEAMAI(jArr, jArr2);
            o000oOoO.cWbN6pumKk(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C9032OoooOOO(jArr);
    }

    public final int OooOOO() {
        long[] jArr = this.R7N8DF4OVS;
        return 1 & ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34)));
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return cWbN6pumKk.OooO0oo(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return 239;
    }

    public final boolean SJowARcXwM() {
        return cWbN6pumKk.OooO0o(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9032OoooOOO(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[4];
        long[] jArr2 = this.R7N8DF4OVS;
        if (!cWbN6pumKk.OooO0oo(jArr2)) {
            long[] jArr3 = new long[4];
            long[] jArr4 = new long[4];
            o000oOoO.SJowARcXwM(jArr2, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr2, jArr3);
            o000oOoO.SJowARcXwM(jArr3, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr2, jArr3);
            o000oOoO.OyIbF7L6XB(3, jArr3, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr3, jArr4);
            o000oOoO.SJowARcXwM(jArr4, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr2, jArr4);
            o000oOoO.OyIbF7L6XB(7, jArr4, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            o000oOoO.OyIbF7L6XB(14, jArr3, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr3, jArr4);
            o000oOoO.SJowARcXwM(jArr4, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr2, jArr4);
            o000oOoO.OyIbF7L6XB(29, jArr4, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            o000oOoO.SJowARcXwM(jArr3, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr2, jArr3);
            o000oOoO.OyIbF7L6XB(59, jArr3, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr3, jArr4);
            o000oOoO.SJowARcXwM(jArr4, jArr4);
            o000oOoO.R7N8DF4OVS(jArr4, jArr2, jArr4);
            o000oOoO.OyIbF7L6XB(119, jArr4, jArr3);
            o000oOoO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            o000oOoO.SJowARcXwM(jArr3, jArr);
            return new C9032OoooOOO(jArr);
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9032OoooOOO)) {
            return false;
        }
        return cWbN6pumKk.OooO00o(this.R7N8DF4OVS, ((C9032OoooOOO) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 4) ^ 23900158;
    }

    public C9032OoooOOO(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
