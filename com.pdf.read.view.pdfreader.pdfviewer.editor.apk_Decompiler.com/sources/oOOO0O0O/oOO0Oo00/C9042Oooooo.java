package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.Oooooo  reason: case insensitive filesystem */
public final class C9042Oooooo extends OyIbF7L6XB {
    public long[] R7N8DF4OVS;

    public C9042Oooooo(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(571, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[9];
        C9043Oooooo0.HISPj7KHQ7(this.R7N8DF4OVS, ((C9042Oooooo) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9042Oooooo(jArr);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[9];
        C9043Oooooo0.OyIbF7L6XB(this.R7N8DF4OVS, ((C9042Oooooo) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9042Oooooo(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9042Oooooo) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9042Oooooo) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9042Oooooo) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[18];
        C9043Oooooo0.OooO00o(this.R7N8DF4OVS, jArr, jArr4);
        C9043Oooooo0.OooO00o(jArr2, jArr3, jArr4);
        long[] jArr5 = new long[9];
        C9043Oooooo0.OooO0Oo(jArr4, jArr5);
        return new C9042Oooooo(jArr5);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[9];
        C9043Oooooo0.OooO0o(this.R7N8DF4OVS, jArr);
        return new C9042Oooooo(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = new long[9];
        C9043Oooooo0.OooO0o0(this.R7N8DF4OVS, jArr);
        return new C9042Oooooo(jArr);
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9042Oooooo) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9042Oooooo) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[18];
        long[] jArr4 = new long[18];
        C9043Oooooo0.SJowARcXwM(this.R7N8DF4OVS, jArr4);
        C9043Oooooo0.DxDJysLV5r(jArr3, jArr4, jArr3);
        C9043Oooooo0.OooO00o(jArr, jArr2, jArr3);
        long[] jArr5 = new long[9];
        C9043Oooooo0.OooO0Oo(jArr3, jArr5);
        return new C9042Oooooo(jArr5);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[9];
        C9043Oooooo0.OooO0oO(i, this.R7N8DF4OVS, jArr);
        return new C9042Oooooo(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        byte[] bArr = new byte[72];
        for (int i = 0; i < 9; i++) {
            long j = this.R7N8DF4OVS[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (8 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[18];
        long[] jArr2 = this.R7N8DF4OVS;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4], jArr2[5], jArr2[6], jArr2[7], jArr2[8]};
        for (int i = 1; i < 571; i += 2) {
            C9043Oooooo0.SJowARcXwM(jArr3, jArr);
            C9043Oooooo0.OooO0Oo(jArr, jArr3);
            C9043Oooooo0.SJowARcXwM(jArr3, jArr);
            C9043Oooooo0.OooO0Oo(jArr, jArr3);
            for (int i2 = 0; i2 < 9; i2++) {
                jArr3[i2] = jArr3[i2] ^ jArr2[i2];
            }
        }
        return new C9042Oooooo(jArr3);
    }

    public final int OooOOO() {
        long[] jArr = this.R7N8DF4OVS;
        long j = jArr[0];
        long j2 = jArr[8];
        return ((int) ((j2 >>> 57) ^ (j ^ (j2 >>> 49)))) & 1;
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return C5505OooOOO0.o0Oo0oo(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return 571;
    }

    public final boolean SJowARcXwM() {
        long[] jArr = this.R7N8DF4OVS;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 9; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = new long[9];
        long[] jArr2 = this.R7N8DF4OVS;
        jArr[0] = jArr2[0] ^ 1;
        for (int i = 1; i < 9; i++) {
            jArr[i] = jArr2[i];
        }
        return new C9042Oooooo(jArr);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[9];
        long[] jArr2 = this.R7N8DF4OVS;
        if (!C5505OooOOO0.o0Oo0oo(jArr2)) {
            long[] jArr3 = new long[9];
            long[] jArr4 = new long[9];
            long[] jArr5 = new long[9];
            C9043Oooooo0.OooO0o(jArr2, jArr5);
            C9043Oooooo0.OooO0o(jArr5, jArr3);
            C9043Oooooo0.OooO0o(jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(2, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr5, jArr3);
            C9043Oooooo0.OooO0oO(5, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(5, jArr4, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(15, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr5);
            C9043Oooooo0.OooO0oO(30, jArr5, jArr3);
            C9043Oooooo0.OooO0oO(30, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(60, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(60, jArr4, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(180, jArr3, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OooO0oO(180, jArr4, jArr4);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr4, jArr3);
            C9043Oooooo0.OyIbF7L6XB(jArr3, jArr5, jArr);
            return new C9042Oooooo(jArr);
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9042Oooooo)) {
            return false;
        }
        long[] jArr = ((C9042Oooooo) obj).R7N8DF4OVS;
        for (int i = 8; i >= 0; i--) {
            if (this.R7N8DF4OVS[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 9) ^ 5711052;
    }

    public C9042Oooooo(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
