package oOOO0O0O.oOO00OOo;

import java.math.BigInteger;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8916DxDJysLV5r extends C8817OooO0o {
    private C8816OooO0Oo pgenCounter;
    private C8878eyd3OXAZgV seed;

    public C8916DxDJysLV5r(byte[] bArr, int i) {
        if (bArr != null) {
            this.seed = new C8878eyd3OXAZgV(bArr, 0);
            this.pgenCounter = new C8816OooO0Oo((long) i);
            return;
        }
        throw new IllegalArgumentException("'seed' cannot be null");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOO00OOo.DxDJysLV5r] */
    public static C8916DxDJysLV5r OooO00o(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        if (OooOOO0.size() == 2) {
            obj.seed = C8878eyd3OXAZgV.OooOOO0(OooOOO0.OooOOOO(0));
            obj.pgenCounter = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(1));
            return obj;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.seed);
        sJowARcXwM.HISPj7KHQ7(this.pgenCounter);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final BigInteger OooO0O0() {
        return this.pgenCounter.OooOO0o();
    }

    public final byte[] OooO0OO() {
        return this.seed.OooOO0o();
    }
}
