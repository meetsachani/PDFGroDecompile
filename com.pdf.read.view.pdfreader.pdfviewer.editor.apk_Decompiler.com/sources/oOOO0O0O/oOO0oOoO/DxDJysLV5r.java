package oOOO0O0O.oOO0OOOO;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.R7N8DF4OVS;
import oOOO0O0O.oOO0OOo.SJowARcXwM;

public class DxDJysLV5r implements AlgorithmParameterSpec {
    private OooO G;
    private SJowARcXwM curve;
    private BigInteger h;
    private BigInteger n;
    private byte[] seed;

    public DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, OooO oooO, BigInteger bigInteger) {
        this.curve = r7n8df4ovs;
        this.G = oooO.OooO0o();
        this.n = bigInteger;
        this.h = BigInteger.valueOf(1);
        this.seed = null;
    }

    public final byte[] BsUTWEAMAI() {
        return this.seed;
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

    public final boolean equals(Object obj) {
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return this.curve.cWbN6pumKk(dxDJysLV5r.curve) && this.G.DxDJysLV5r(dxDJysLV5r.G);
    }

    public final BigInteger eyd3OXAZgV() {
        return this.h;
    }

    public final int hashCode() {
        return this.curve.hashCode() ^ this.G.hashCode();
    }

    public DxDJysLV5r(SJowARcXwM sJowARcXwM, OooO oooO, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = sJowARcXwM;
        this.G = oooO.OooO0o();
        this.n = bigInteger;
        this.h = bigInteger2;
        this.seed = bArr;
    }
}
