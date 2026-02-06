package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooO0O  reason: case insensitive filesystem */
public final class C9030OoooO0O extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9030OoooO0O(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(233, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9030OoooO0O) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9030OoooO0O(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[4];
        C9028OoooO0.R7N8DF4OVS(this.R7N8DF4OVS, ((C9030OoooO0O) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9030OoooO0O(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9030OoooO0O) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9030OoooO0O) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9030OoooO0O) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        C9028OoooO0.eyd3OXAZgV(this.R7N8DF4OVS, jArr, jArr5);
        C9028OoooO0.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        C9028OoooO0.eyd3OXAZgV(jArr2, jArr3, jArr6);
        C9028OoooO0.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        C9028OoooO0.cWbN6pumKk(jArr4, jArr7);
        return new C9030OoooO0O(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[4];
        C9028OoooO0.SJowARcXwM(this.R7N8DF4OVS, jArr);
        return new C9030OoooO0O(jArr);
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
        long j3 = (4294967295L & eyd3OXAZgV3) | (eyd3OXAZgV4 << 32);
        long j4 = (eyd3OXAZgV3 >>> 32) | (eyd3OXAZgV4 & -4294967296L);
        long j5 = j4 >>> 27;
        long j6 = j4 ^ ((j2 >>> 27) | (j4 << 37));
        long j7 = j2 ^ (j2 << 37);
        long[] jArr3 = new long[8];
        int[] iArr = {32, 117, 191};
        int i = 3;
        int i2 = 0;
        while (i2 < i) {
            int i3 = iArr[i2];
            int i4 = i3 >>> 6;
            int i5 = i3 & 63;
            jArr3[i4] = jArr3[i4] ^ (j7 << i5);
            int i6 = i4 + 1;
            int i7 = -i5;
            jArr3[i6] = jArr3[i6] ^ ((j6 << i5) | (j7 >>> i7));
            int i8 = i4 + 2;
            jArr3[i8] = jArr3[i8] ^ ((j5 << i5) | (j6 >>> i7));
            i = 3;
            int i9 = i4 + 3;
            jArr3[i9] = jArr3[i9] ^ (j5 >>> i7);
            i2++;
        }
        C9028OoooO0.cWbN6pumKk(jArr3, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j3;
        return new C9030OoooO0O(jArr);
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9030OoooO0O) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9030OoooO0O) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        HISPj7KHQ7.Wja3o2vx62(4, this.R7N8DF4OVS, jArr4);
        C9028OoooO0.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        C9028OoooO0.eyd3OXAZgV(jArr, jArr2, jArr5);
        C9028OoooO0.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        C9028OoooO0.cWbN6pumKk(jArr3, jArr6);
        return new C9030OoooO0O(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        C9028OoooO0.OyIbF7L6XB(i, this.R7N8DF4OVS, jArr);
        return new C9030OoooO0O(jArr);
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
        for (int i = 1; i < 233; i += 2) {
            C9028OoooO0.BsUTWEAMAI(jArr, jArr2);
            C9028OoooO0.cWbN6pumKk(jArr2, jArr);
            C9028OoooO0.BsUTWEAMAI(jArr, jArr2);
            C9028OoooO0.cWbN6pumKk(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C9030OoooO0O(jArr);
    }

    public final int OooOOO() {
        long[] jArr = this.R7N8DF4OVS;
        return ((int) ((jArr[2] >>> 31) ^ jArr[0])) & 1;
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return cWbN6pumKk.OooO0oo(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return 233;
    }

    public final boolean SJowARcXwM() {
        return cWbN6pumKk.OooO0o(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9030OoooO0O(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[4];
        long[] jArr2 = this.R7N8DF4OVS;
        if (!cWbN6pumKk.OooO0oo(jArr2)) {
            long[] jArr3 = new long[4];
            long[] jArr4 = new long[4];
            C9028OoooO0.SJowARcXwM(jArr2, jArr3);
            C9028OoooO0.R7N8DF4OVS(jArr3, jArr2, jArr3);
            C9028OoooO0.SJowARcXwM(jArr3, jArr3);
            C9028OoooO0.R7N8DF4OVS(jArr3, jArr2, jArr3);
            C9028OoooO0.OyIbF7L6XB(3, jArr3, jArr4);
            C9028OoooO0.R7N8DF4OVS(jArr4, jArr3, jArr4);
            C9028OoooO0.SJowARcXwM(jArr4, jArr4);
            C9028OoooO0.R7N8DF4OVS(jArr4, jArr2, jArr4);
            C9028OoooO0.OyIbF7L6XB(7, jArr4, jArr3);
            C9028OoooO0.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9028OoooO0.OyIbF7L6XB(14, jArr3, jArr4);
            C9028OoooO0.R7N8DF4OVS(jArr4, jArr3, jArr4);
            C9028OoooO0.SJowARcXwM(jArr4, jArr4);
            C9028OoooO0.R7N8DF4OVS(jArr4, jArr2, jArr4);
            C9028OoooO0.OyIbF7L6XB(29, jArr4, jArr3);
            C9028OoooO0.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9028OoooO0.OyIbF7L6XB(58, jArr3, jArr4);
            C9028OoooO0.R7N8DF4OVS(jArr4, jArr3, jArr4);
            C9028OoooO0.OyIbF7L6XB(116, jArr4, jArr3);
            C9028OoooO0.R7N8DF4OVS(jArr3, jArr4, jArr3);
            C9028OoooO0.SJowARcXwM(jArr3, jArr);
            return new C9030OoooO0O(jArr);
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9030OoooO0O)) {
            return false;
        }
        return cWbN6pumKk.OooO00o(this.R7N8DF4OVS, ((C9030OoooO0O) obj).R7N8DF4OVS);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 4) ^ 2330074;
    }

    public C9030OoooO0O(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
