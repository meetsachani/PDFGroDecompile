package oOOO0O0O.oOO00OOO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;

public final class OooOO0 extends C8817OooO0o {
    private C8878eyd3OXAZgV bitString;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOO0] */
    public static OooOO0 OooO00o(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8878eyd3OXAZgV OooOOO0 = C8878eyd3OXAZgV.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.bitString = OooOOO0;
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.bitString;
    }

    public final String toString() {
        StringBuilder sb;
        byte b2;
        byte[] OooOO0o = this.bitString.OooOO0o();
        if (OooOO0o.length == 1) {
            sb = new StringBuilder("KeyUsage: 0x");
            b2 = OooOO0o[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } else {
            sb = new StringBuilder("KeyUsage: 0x");
            b2 = (OooOO0o[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((OooOO0o[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        }
        return C0810OooO0o.OyIbF7L6XB(b2, sb);
    }
}
