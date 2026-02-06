package oOOO0O0O.oOO0Oo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OyIbF7L6XB;
import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

public final class Oooo000 extends OyIbF7L6XB {
    public final long[] R7N8DF4OVS;

    public Oooo000(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.R7N8DF4OVS = SJowARcXwM.OooO0OO(Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, bigInteger);
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return OooO00o(oooO0Oo.cWbN6pumKk());
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        long[] jArr = ((Oooo000) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = this.R7N8DF4OVS;
        return new Oooo000(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2]});
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        long[] jArr = new long[3];
        C9017OooOooo.BsUTWEAMAI(this.R7N8DF4OVS, ((Oooo000) oooO0Oo).R7N8DF4OVS, jArr);
        return new Oooo000(jArr);
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return OooO0OO(oooO0Oo, oooO0Oo2, oooO0Oo3);
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        long[] jArr = ((Oooo000) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((Oooo000) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = ((Oooo000) oooO0Oo3).R7N8DF4OVS;
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[8];
        C9017OooOooo.Wja3o2vx62(this.R7N8DF4OVS, jArr, jArr5);
        C9017OooOooo.HISPj7KHQ7(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        C9017OooOooo.Wja3o2vx62(jArr2, jArr3, jArr6);
        C9017OooOooo.HISPj7KHQ7(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[3];
        C9017OooOooo.R7N8DF4OVS(jArr4, jArr7);
        return new Oooo000(jArr7);
    }

    public final C8982OooO0Oo OooO0Oo() {
        return this;
    }

    public final C8982OooO0Oo OooO0o() {
        long[] jArr = new long[3];
        long[] jArr2 = new long[5];
        C9017OooOooo.DxDJysLV5r(this.R7N8DF4OVS, jArr2);
        C9017OooOooo.R7N8DF4OVS(jArr2, jArr);
        return new Oooo000(jArr);
    }

    public final C8982OooO0Oo OooO0o0() {
        long[] jArr = new long[3];
        C9017OooOooo.cWbN6pumKk(this.R7N8DF4OVS, jArr);
        return new Oooo000(jArr);
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        long[] jArr = ((Oooo000) oooO0Oo).R7N8DF4OVS;
        long[] jArr2 = ((Oooo000) oooO0Oo2).R7N8DF4OVS;
        long[] jArr3 = new long[5];
        long[] jArr4 = new long[5];
        C9017OooOooo.DxDJysLV5r(this.R7N8DF4OVS, jArr4);
        C9017OooOooo.HISPj7KHQ7(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        C9017OooOooo.Wja3o2vx62(jArr, jArr2, jArr5);
        C9017OooOooo.HISPj7KHQ7(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[3];
        C9017OooOooo.R7N8DF4OVS(jArr3, jArr6);
        return new Oooo000(jArr6);
    }

    public final C8982OooO0Oo OooO0oo(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[3];
        C9017OooOooo.SJowARcXwM(i, this.R7N8DF4OVS, jArr);
        return new Oooo000(jArr);
    }

    public final boolean OooOO0() {
        return (this.R7N8DF4OVS[0] & 1) != 0;
    }

    public final BigInteger OooOO0O() {
        return BsUTWEAMAI.OooOOO(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo OooOO0o() {
        long[] jArr = new long[5];
        long[] jArr2 = this.R7N8DF4OVS;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2]};
        for (int i = 1; i < 131; i += 2) {
            C9017OooOooo.DxDJysLV5r(jArr3, jArr);
            C9017OooOooo.R7N8DF4OVS(jArr, jArr3);
            C9017OooOooo.DxDJysLV5r(jArr3, jArr);
            C9017OooOooo.R7N8DF4OVS(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
        }
        return new Oooo000(jArr3);
    }

    public final int OooOOO() {
        long[] jArr = this.R7N8DF4OVS;
        return 1 & ((int) ((jArr[0] ^ (jArr[1] >>> 59)) ^ (jArr[2] >>> 1)));
    }

    public final boolean OooOOO0() {
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return BsUTWEAMAI.OooO0o(this.R7N8DF4OVS);
    }

    public final int R7N8DF4OVS() {
        return Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE;
    }

    public final boolean SJowARcXwM() {
        return BsUTWEAMAI.OooO0Oo(this.R7N8DF4OVS);
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        long[] jArr = this.R7N8DF4OVS;
        return new Oooo000(new long[]{jArr[0] ^ 1, jArr[1], jArr[2]});
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        long[] jArr = new long[3];
        long[] jArr2 = this.R7N8DF4OVS;
        if (!BsUTWEAMAI.OooO0o(jArr2)) {
            long[] jArr3 = new long[3];
            long[] jArr4 = new long[3];
            long[] jArr5 = new long[5];
            C9017OooOooo.DxDJysLV5r(jArr2, jArr5);
            C9017OooOooo.R7N8DF4OVS(jArr5, jArr3);
            C9017OooOooo.BsUTWEAMAI(jArr3, jArr2, jArr3);
            C9017OooOooo.SJowARcXwM(2, jArr3, jArr4);
            C9017OooOooo.BsUTWEAMAI(jArr4, jArr3, jArr4);
            C9017OooOooo.SJowARcXwM(4, jArr4, jArr3);
            C9017OooOooo.BsUTWEAMAI(jArr3, jArr4, jArr3);
            C9017OooOooo.SJowARcXwM(8, jArr3, jArr4);
            C9017OooOooo.BsUTWEAMAI(jArr4, jArr3, jArr4);
            C9017OooOooo.SJowARcXwM(16, jArr4, jArr3);
            C9017OooOooo.BsUTWEAMAI(jArr3, jArr4, jArr3);
            C9017OooOooo.SJowARcXwM(32, jArr3, jArr4);
            C9017OooOooo.BsUTWEAMAI(jArr4, jArr3, jArr4);
            long[] jArr6 = new long[5];
            C9017OooOooo.DxDJysLV5r(jArr4, jArr6);
            C9017OooOooo.R7N8DF4OVS(jArr6, jArr4);
            C9017OooOooo.BsUTWEAMAI(jArr4, jArr2, jArr4);
            C9017OooOooo.SJowARcXwM(65, jArr4, jArr3);
            C9017OooOooo.BsUTWEAMAI(jArr3, jArr4, jArr3);
            long[] jArr7 = new long[5];
            C9017OooOooo.DxDJysLV5r(jArr3, jArr7);
            C9017OooOooo.R7N8DF4OVS(jArr7, jArr);
            return new Oooo000(jArr);
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Oooo000)) {
            return false;
        }
        long[] jArr = this.R7N8DF4OVS;
        long[] jArr2 = ((Oooo000) obj).R7N8DF4OVS;
        for (int i = 2; i >= 0; i--) {
            if (jArr[i] != jArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoo(this.R7N8DF4OVS, 3) ^ 131832;
    }

    public Oooo000(long[] jArr) {
        this.R7N8DF4OVS = jArr;
    }
}
