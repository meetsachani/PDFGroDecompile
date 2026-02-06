package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOoOO  reason: case insensitive filesystem */
public final class C9013OooOoOO extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9013OooOoOO(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(113, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9013OooOoOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9013OooOoOO(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[2];
        C9011OooOoO.BsUTWEAMAI(this.R7N8DF4OVS, ((C9013OooOoOO) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9013OooOoOO(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9013OooOoOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9013OooOoOO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9013OooOoOO) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        C9011OooOoO.Wja3o2vx62(this.R7N8DF4OVS, jArr, jArr5);
        C9011OooOoO.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        C9011OooOoO.Wja3o2vx62(jArr2, jArr3, jArr6);
        C9011OooOoO.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[2];
        C9011OooOoO.R7N8DF4OVS(jArr4, jArr7);
        return new C9013OooOoOO(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[2];
        long[] jArr2 = new long[4];
        HISPj7KHQ7.Wja3o2vx62(2, this.R7N8DF4OVS, jArr2);
        C9011OooOoO.R7N8DF4OVS(jArr2, jArr);
        return new C9013OooOoOO(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = this.R7N8DF4OVS;
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        long j = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        return new C9013OooOoOO(new long[]{((j << 57) ^ ((4294967295L & eyd3OXAZgV) | (eyd3OXAZgV2 << 32))) ^ (j << 5), (j >>> 59) ^ (j >>> 7)});
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9013OooOoOO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9013OooOoOO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        HISPj7KHQ7.Wja3o2vx62(2, this.R7N8DF4OVS, jArr4);
        C9011OooOoO.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        C9011OooOoO.Wja3o2vx62(jArr, jArr2, jArr5);
        C9011OooOoO.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[2];
        C9011OooOoO.R7N8DF4OVS(jArr3, jArr6);
        return new C9013OooOoOO(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[2];
        C9011OooOoO.cWbN6pumKk(i, this.R7N8DF4OVS, jArr);
        return new C9013OooOoOO(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 2; i++) {
            long j = this.R7N8DF4OVS[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (1 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[4];
        long[] jArr2 = this.R7N8DF4OVS;
        long[] jArr3 = {jArr2[0], jArr2[1]};
        for (int i = 1; i < 113; i += 2) {
            C9011OooOoO.DxDJysLV5r(jArr3, jArr);
            C9011OooOoO.R7N8DF4OVS(jArr, jArr3);
            C9011OooOoO.DxDJysLV5r(jArr3, jArr);
            C9011OooOoO.R7N8DF4OVS(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
        }
        return new C9013OooOoOO(jArr3);
    }

    public final int OooOOO() {
        return ((int) this.R7N8DF4OVS[0]) & 1;
    }

    public final boolean OyIbF7L6XB() {
        long[] jArr = this.R7N8DF4OVS;
        for (int i = 0; i < 2; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final int R7N8DF4OVS() {
        return 113;
    }

    public final boolean SJowARcXwM() {
        long[] jArr = this.R7N8DF4OVS;
        return jArr[0] == 1 && jArr[1] == 0;
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9013OooOoOO(new long[]{jArr[0] ^ 1, jArr[1]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[2];
        long[] jArr2 = this.R7N8DF4OVS;
        for (int i = 0; i < 2; i++) {
            if (jArr2[i] != 0) {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[4];
                HISPj7KHQ7.Wja3o2vx62(2, jArr2, jArr5);
                C9011OooOoO.R7N8DF4OVS(jArr5, jArr3);
                C9011OooOoO.BsUTWEAMAI(jArr3, jArr2, jArr3);
                long[] jArr6 = new long[4];
                HISPj7KHQ7.Wja3o2vx62(2, jArr3, jArr6);
                C9011OooOoO.R7N8DF4OVS(jArr6, jArr3);
                C9011OooOoO.BsUTWEAMAI(jArr3, jArr2, jArr3);
                C9011OooOoO.cWbN6pumKk(3, jArr3, jArr4);
                C9011OooOoO.BsUTWEAMAI(jArr4, jArr3, jArr4);
                long[] jArr7 = new long[4];
                HISPj7KHQ7.Wja3o2vx62(2, jArr4, jArr7);
                C9011OooOoO.R7N8DF4OVS(jArr7, jArr4);
                C9011OooOoO.BsUTWEAMAI(jArr4, jArr2, jArr4);
                C9011OooOoO.cWbN6pumKk(7, jArr4, jArr3);
                C9011OooOoO.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9011OooOoO.cWbN6pumKk(14, jArr3, jArr4);
                C9011OooOoO.BsUTWEAMAI(jArr4, jArr3, jArr4);
                C9011OooOoO.cWbN6pumKk(28, jArr4, jArr3);
                C9011OooOoO.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9011OooOoO.cWbN6pumKk(56, jArr3, jArr4);
                C9011OooOoO.BsUTWEAMAI(jArr4, jArr3, jArr4);
                long[] jArr8 = new long[4];
                HISPj7KHQ7.Wja3o2vx62(2, jArr4, jArr8);
                C9011OooOoO.R7N8DF4OVS(jArr8, jArr);
                return new C9013OooOoOO(jArr);
            }
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9013OooOoOO)) {
            return false;
        }
        long[] jArr = ((C9013OooOoOO) obj).R7N8DF4OVS;
        for (int i = 1; i >= 0; i--) {
            if (this.R7N8DF4OVS[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 2) ^ 113009;
    }

    public C9013OooOoOO(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
