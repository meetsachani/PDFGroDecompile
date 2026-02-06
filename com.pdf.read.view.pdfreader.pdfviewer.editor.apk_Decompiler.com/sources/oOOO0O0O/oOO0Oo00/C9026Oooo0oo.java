package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0Oo00.Oooo0oo  reason: case insensitive filesystem */
public final class C9026Oooo0oo extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9026Oooo0oo(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(193, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9026Oooo0oo) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9026Oooo0oo(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[4];
        C9025Oooo0oO.R7N8DF4OVS(this.R7N8DF4OVS, ((C9026Oooo0oo) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9026Oooo0oo(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9026Oooo0oo) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9026Oooo0oo) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9026Oooo0oo) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        C9025Oooo0oO.eyd3OXAZgV(this.R7N8DF4OVS, jArr, jArr5);
        C9025Oooo0oO.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        C9025Oooo0oO.eyd3OXAZgV(jArr2, jArr3, jArr6);
        C9025Oooo0oO.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        C9025Oooo0oO.cWbN6pumKk(jArr4, jArr7);
        return new C9026Oooo0oo(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        C9025Oooo0oO.BsUTWEAMAI(this.R7N8DF4OVS, jArr2);
        C9025Oooo0oO.cWbN6pumKk(jArr2, jArr);
        return new C9026Oooo0oo(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = this.R7N8DF4OVS;
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        long j = (eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32);
        long j2 = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[2]);
        long j3 = eyd3OXAZgV3 >>> 32;
        return new C9026Oooo0oo(new long[]{j ^ (j2 << 8), ((((4294967295L & eyd3OXAZgV3) ^ (jArr[3] << 32)) ^ (j3 << 8)) ^ (j2 >>> 56)) ^ (j2 << 33), (j2 >>> 31) ^ (j3 << 33), eyd3OXAZgV3 >>> 63});
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9026Oooo0oo) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9026Oooo0oo) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        C9025Oooo0oO.BsUTWEAMAI(this.R7N8DF4OVS, jArr4);
        C9025Oooo0oO.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        C9025Oooo0oO.eyd3OXAZgV(jArr, jArr2, jArr5);
        C9025Oooo0oO.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        C9025Oooo0oO.cWbN6pumKk(jArr3, jArr6);
        return new C9026Oooo0oo(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        C9025Oooo0oO.SJowARcXwM(i, this.R7N8DF4OVS, jArr);
        return new C9026Oooo0oo(jArr);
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
        for (int i = 1; i < 193; i += 2) {
            C9025Oooo0oO.BsUTWEAMAI(jArr, jArr2);
            C9025Oooo0oO.cWbN6pumKk(jArr2, jArr);
            C9025Oooo0oO.BsUTWEAMAI(jArr, jArr2);
            C9025Oooo0oO.cWbN6pumKk(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C9026Oooo0oo(jArr);
    }

    public final int OooOOO() {
        return ((int) this.R7N8DF4OVS[0]) & 1;
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return cWbN6pumKk.OooO0oo(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return 193;
    }

    public final boolean SJowARcXwM() {
        return cWbN6pumKk.OooO0o(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9026Oooo0oo(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[4];
        long[] jArr2 = this.R7N8DF4OVS;
        if (!cWbN6pumKk.OooO0oo(jArr2)) {
            long[] jArr3 = new long[4];
            long[] jArr4 = new long[4];
            long[] jArr5 = new long[8];
            C9025Oooo0oO.BsUTWEAMAI(jArr2, jArr5);
            C9025Oooo0oO.cWbN6pumKk(jArr5, jArr3);
            C9025Oooo0oO.SJowARcXwM(1, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(1, jArr4, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(3, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(6, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(12, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(24, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(48, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9025Oooo0oO.SJowARcXwM(96, jArr3, jArr4);
            C9025Oooo0oO.R7N8DF4OVS(jArr3, jArr4, jArr);
            return new C9026Oooo0oo(jArr);
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9026Oooo0oo)) {
            return false;
        }
        return cWbN6pumKk.OooO00o(this.R7N8DF4OVS, ((C9026Oooo0oo) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 4) ^ 1930015;
    }

    public C9026Oooo0oo(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
