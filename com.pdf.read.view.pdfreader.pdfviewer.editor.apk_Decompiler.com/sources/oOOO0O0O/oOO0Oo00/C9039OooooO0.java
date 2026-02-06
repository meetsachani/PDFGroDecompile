package oOOO0O0O.oOO0Oo00;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.OooooO0  reason: case insensitive filesystem */
public final class C9039OooooO0 extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public C9039OooooO0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(409, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((C9039OooooO0) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new C9039OooooO0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4], jArr2[5] ^ jArr[5], jArr2[6] ^ jArr[6]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[7];
        C9038Ooooo0o.BsUTWEAMAI(this.R7N8DF4OVS, ((C9039OooooO0) oooO0Oo).R7N8DF4OVS, jArr);
        return new C9039OooooO0(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((C9039OooooO0) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9039OooooO0) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((C9039OooooO0) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[13];
        long[] jArr5 = new long[14];
        C9038Ooooo0o.Wja3o2vx62(this.R7N8DF4OVS, jArr, jArr5);
        for (int i = 0; i < 13; i++) {
            jArr4[i] = jArr4[i] ^ jArr5[i];
        }
        long[] jArr6 = new long[14];
        C9038Ooooo0o.Wja3o2vx62(jArr2, jArr3, jArr6);
        for (int i2 = 0; i2 < 13; i2++) {
            jArr4[i2] = jArr4[i2] ^ jArr6[i2];
        }
        long[] jArr7 = new long[7];
        C9038Ooooo0o.R7N8DF4OVS(jArr4, jArr7);
        return new C9039OooooO0(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[7];
        long[] jArr2 = new long[13];
        C9038Ooooo0o.DxDJysLV5r(this.R7N8DF4OVS, jArr2);
        C9038Ooooo0o.R7N8DF4OVS(jArr2, jArr);
        return new C9039OooooO0(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = this.R7N8DF4OVS;
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        long j = (eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32);
        long j2 = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[2]);
        long eyd3OXAZgV4 = HISPj7KHQ7.eyd3OXAZgV(jArr[3]);
        long j3 = (eyd3OXAZgV3 & 4294967295L) | (eyd3OXAZgV4 << 32);
        long j4 = (eyd3OXAZgV3 >>> 32) | (eyd3OXAZgV4 & -4294967296L);
        long eyd3OXAZgV5 = HISPj7KHQ7.eyd3OXAZgV(jArr[4]);
        long eyd3OXAZgV6 = HISPj7KHQ7.eyd3OXAZgV(jArr[5]);
        long j5 = (eyd3OXAZgV5 & 4294967295L) | (eyd3OXAZgV6 << 32);
        long j6 = (eyd3OXAZgV5 >>> 32) | (eyd3OXAZgV6 & -4294967296L);
        long eyd3OXAZgV7 = HISPj7KHQ7.eyd3OXAZgV(jArr[6]);
        long j7 = eyd3OXAZgV7 >>> 32;
        return new C9039OooooO0(new long[]{j ^ (j2 << 44), (j3 ^ (j4 << 44)) ^ (j2 >>> 20), (j5 ^ (j6 << 44)) ^ (j4 >>> 20), (((eyd3OXAZgV7 & 4294967295L) ^ (j7 << 44)) ^ (j6 >>> 20)) ^ (j2 << 13), ((eyd3OXAZgV7 >>> 52) ^ (j4 << 13)) ^ (j2 >>> 51), (j6 << 13) ^ (j4 >>> 51), (j7 << 13) ^ (j6 >>> 51)});
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((C9039OooooO0) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((C9039OooooO0) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[13];
        long[] jArr4 = new long[13];
        C9038Ooooo0o.DxDJysLV5r(this.R7N8DF4OVS, jArr4);
        for (int i = 0; i < 13; i++) {
            jArr3[i] = jArr3[i] ^ jArr4[i];
        }
        long[] jArr5 = new long[14];
        C9038Ooooo0o.Wja3o2vx62(jArr, jArr2, jArr5);
        for (int i2 = 0; i2 < 13; i2++) {
            jArr3[i2] = jArr3[i2] ^ jArr5[i2];
        }
        long[] jArr6 = new long[7];
        C9038Ooooo0o.R7N8DF4OVS(jArr3, jArr6);
        return new C9039OooooO0(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[7];
        C9038Ooooo0o.cWbN6pumKk(i, this.R7N8DF4OVS, jArr);
        return new C9039OooooO0(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        byte[] bArr = new byte[56];
        for (int i = 0; i < 7; i++) {
            long j = this.R7N8DF4OVS[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (6 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[13];
        long[] jArr2 = this.R7N8DF4OVS;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4], jArr2[5], jArr2[6]};
        for (int i = 1; i < 409; i += 2) {
            C9038Ooooo0o.DxDJysLV5r(jArr3, jArr);
            C9038Ooooo0o.R7N8DF4OVS(jArr, jArr3);
            C9038Ooooo0o.DxDJysLV5r(jArr3, jArr);
            C9038Ooooo0o.R7N8DF4OVS(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
            jArr3[5] = jArr3[5] ^ jArr2[5];
            jArr3[6] = jArr3[6] ^ jArr2[6];
        }
        return new C9039OooooO0(jArr3);
    }

    public final int OooOOO() {
        return ((int) this.R7N8DF4OVS[0]) & 1;
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        long[] jArr = this.R7N8DF4OVS;
        for (int i = 0; i < 7; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final int R7N8DF4OVS() {
        return 409;
    }

    public final boolean SJowARcXwM() {
        long[] jArr = this.R7N8DF4OVS;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 7; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new C9039OooooO0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[7];
        long[] jArr2 = this.R7N8DF4OVS;
        for (int i = 0; i < 7; i++) {
            if (jArr2[i] != 0) {
                long[] jArr3 = new long[7];
                long[] jArr4 = new long[7];
                long[] jArr5 = new long[7];
                long[] jArr6 = new long[13];
                C9038Ooooo0o.DxDJysLV5r(jArr2, jArr6);
                C9038Ooooo0o.R7N8DF4OVS(jArr6, jArr3);
                C9038Ooooo0o.cWbN6pumKk(1, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(1, jArr4, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(3, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(6, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(12, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr5);
                C9038Ooooo0o.cWbN6pumKk(24, jArr5, jArr3);
                C9038Ooooo0o.cWbN6pumKk(24, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(48, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(96, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.cWbN6pumKk(PsExtractor.AUDIO_STREAM, jArr3, jArr4);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr4, jArr3);
                C9038Ooooo0o.BsUTWEAMAI(jArr3, jArr5, jArr);
                return new C9039OooooO0(jArr);
            }
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9039OooooO0)) {
            return false;
        }
        long[] jArr = ((C9039OooooO0) obj).R7N8DF4OVS;
        for (int i = 6; i >= 0; i--) {
            if (this.R7N8DF4OVS[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 7) ^ 4090087;
    }

    public C9039OooooO0(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
