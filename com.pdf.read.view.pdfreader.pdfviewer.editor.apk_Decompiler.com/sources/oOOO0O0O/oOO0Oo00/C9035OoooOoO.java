package oOOO0O0O.oOO0Oo00;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooOoO  reason: case insensitive filesystem */
public final class C9035OoooOoO extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9035OoooOoO(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(283, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9035OoooOoO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9035OoooOoO(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[5];
        C9034OoooOo0.R7N8DF4OVS(this.R7N8DF4OVS, ((C9035OoooOoO) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9035OoooOoO(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9035OoooOoO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9035OoooOoO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9035OoooOoO) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[10];
        C9034OoooOo0.eyd3OXAZgV(this.R7N8DF4OVS, jArr, jArr5);
        C9034OoooOo0.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[10];
        C9034OoooOo0.eyd3OXAZgV(jArr2, jArr3, jArr6);
        C9034OoooOo0.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[5];
        C9034OoooOo0.cWbN6pumKk(jArr4, jArr7);
        return new C9035OoooOoO(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[5];
        C9034OoooOo0.OyIbF7L6XB(this.R7N8DF4OVS, jArr);
        return new C9035OoooOoO(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = new long[5];
        C9034OoooOo0.SJowARcXwM(this.R7N8DF4OVS, jArr);
        return new C9035OoooOoO(jArr);
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9035OoooOoO) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9035OoooOoO) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        C9034OoooOo0.BsUTWEAMAI(this.R7N8DF4OVS, jArr4);
        C9034OoooOo0.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[10];
        C9034OoooOo0.eyd3OXAZgV(jArr, jArr2, jArr5);
        C9034OoooOo0.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[5];
        C9034OoooOo0.cWbN6pumKk(jArr3, jArr6);
        return new C9035OoooOoO(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[5];
        C9034OoooOo0.OooO00o(i, this.R7N8DF4OVS, jArr);
        return new C9035OoooOoO(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        byte[] bArr = new byte[40];
        for (int i = 0; i < 5; i++) {
            long j = this.R7N8DF4OVS[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (4 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[9];
        long[] jArr2 = this.R7N8DF4OVS;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4]};
        for (int i = 1; i < 283; i += 2) {
            C9034OoooOo0.BsUTWEAMAI(jArr3, jArr);
            C9034OoooOo0.cWbN6pumKk(jArr, jArr3);
            C9034OoooOo0.BsUTWEAMAI(jArr3, jArr);
            C9034OoooOo0.cWbN6pumKk(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
        }
        return new C9035OoooOoO(jArr3);
    }

    public final int OooOOO() {
        long[] jArr = this.R7N8DF4OVS;
        return ((int) ((jArr[4] >>> 15) ^ jArr[0])) & 1;
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        long[] jArr = this.R7N8DF4OVS;
        for (int i = 0; i < 5; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final int R7N8DF4OVS() {
        return 283;
    }

    public final boolean SJowARcXwM() {
        long[] jArr = this.R7N8DF4OVS;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 5; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9035OoooOoO(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[5];
        long[] jArr2 = this.R7N8DF4OVS;
        for (int i = 0; i < 5; i++) {
            if (jArr2[i] != 0) {
                long[] jArr3 = new long[5];
                long[] jArr4 = new long[5];
                C9034OoooOo0.OyIbF7L6XB(jArr2, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr2, jArr3);
                C9034OoooOo0.OooO00o(2, jArr3, jArr4);
                C9034OoooOo0.R7N8DF4OVS(jArr4, jArr3, jArr4);
                C9034OoooOo0.OooO00o(4, jArr4, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr4, jArr3);
                C9034OoooOo0.OooO00o(8, jArr3, jArr4);
                C9034OoooOo0.R7N8DF4OVS(jArr4, jArr3, jArr4);
                C9034OoooOo0.OyIbF7L6XB(jArr4, jArr4);
                C9034OoooOo0.R7N8DF4OVS(jArr4, jArr2, jArr4);
                C9034OoooOo0.OooO00o(17, jArr4, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr4, jArr3);
                C9034OoooOo0.OyIbF7L6XB(jArr3, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr2, jArr3);
                C9034OoooOo0.OooO00o(35, jArr3, jArr4);
                C9034OoooOo0.R7N8DF4OVS(jArr4, jArr3, jArr4);
                C9034OoooOo0.OooO00o(70, jArr4, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr4, jArr3);
                C9034OoooOo0.OyIbF7L6XB(jArr3, jArr3);
                C9034OoooOo0.R7N8DF4OVS(jArr3, jArr2, jArr3);
                C9034OoooOo0.OooO00o(ModuleDescriptor.MODULE_VERSION, jArr3, jArr4);
                C9034OoooOo0.R7N8DF4OVS(jArr4, jArr3, jArr4);
                C9034OoooOo0.OyIbF7L6XB(jArr4, jArr);
                return new C9035OoooOoO(jArr);
            }
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9035OoooOoO)) {
            return false;
        }
        long[] jArr = ((C9035OoooOoO) obj).R7N8DF4OVS;
        for (int i = 4; i >= 0; i--) {
            if (this.R7N8DF4OVS[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 5) ^ 2831275;
    }

    public C9035OoooOoO(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
