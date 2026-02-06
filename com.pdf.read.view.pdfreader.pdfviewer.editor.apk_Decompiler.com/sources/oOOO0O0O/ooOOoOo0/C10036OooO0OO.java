package oOOO0O0O.ooooOOo0;

import com.ironsource.dc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;

/* renamed from: oOOO0O0O.ooooOOo0.OooO0OO  reason: case insensitive filesystem */
public class C10036OooO0OO implements C8981HISPj7KHQ7 {
    private final OooO G;
    private final SJowARcXwM curve;
    private final BigInteger h;
    private BigInteger hInv = null;
    private final BigInteger n;
    private final byte[] seed;

    public C10036OooO0OO(SJowARcXwM sJowARcXwM, OooO oooO, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        if (sJowARcXwM == null) {
            throw new NullPointerException("curve");
        } else if (bigInteger != null) {
            this.curve = sJowARcXwM;
            this.G = R7N8DF4OVS(sJowARcXwM, oooO);
            this.n = bigInteger;
            this.h = bigInteger2;
            this.seed = C3607eyd3OXAZgV.OooO0o(bArr);
        } else {
            throw new NullPointerException(dc.q);
        }
    }

    public static OooO R7N8DF4OVS(SJowARcXwM sJowARcXwM, OooO oooO) {
        if (oooO == null) {
            throw new NullPointerException("Point cannot be null");
        } else if (sJowARcXwM.cWbN6pumKk(oooO.HISPj7KHQ7)) {
            OooO OooO0o = sJowARcXwM.OooO0O0(oooO).OooO0o();
            if (OooO0o.OooO0OO()) {
                throw new IllegalArgumentException("Point at infinity");
            } else if (OooO0o.OooO0O0(false, true)) {
                return OooO0o;
            } else {
                throw new IllegalArgumentException("Point not on curve");
            }
        } else {
            throw new IllegalArgumentException("Point must be on the same curve");
        }
    }

    public final byte[] BsUTWEAMAI() {
        return C3607eyd3OXAZgV.OooO0o(this.seed);
    }

    public final BigInteger DxDJysLV5r() {
        return this.n;
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return this.curve;
    }

    public final OooO Wja3o2vx62() {
        return this.G;
    }

    public final OooO cWbN6pumKk(OooO oooO) {
        return R7N8DF4OVS(this.curve, oooO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10036OooO0OO)) {
            return false;
        }
        C10036OooO0OO oooO0OO = (C10036OooO0OO) obj;
        return this.curve.cWbN6pumKk(oooO0OO.curve) && this.G.DxDJysLV5r(oooO0OO.G) && this.n.equals(oooO0OO.n);
    }

    public final BigInteger eyd3OXAZgV() {
        return this.h;
    }

    public final int hashCode() {
        return ((((this.curve.hashCode() ^ IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED) * 257) ^ this.G.hashCode()) * 257) ^ this.n.hashCode();
    }
}
