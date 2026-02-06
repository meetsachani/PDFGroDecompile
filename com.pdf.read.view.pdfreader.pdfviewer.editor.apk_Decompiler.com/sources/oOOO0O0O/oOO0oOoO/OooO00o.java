package oOOO0O0O.oOO0OOOO;

import java.security.spec.AlgorithmParameterSpec;
import oOOO0O0O.oO.BsUTWEAMAI;
import oOOO0O0O.oO.DxDJysLV5r;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO0OO.HISPj7KHQ7;

public final class OooO00o implements AlgorithmParameterSpec, HISPj7KHQ7 {
    private String digestParamSetOID;
    private String encryptionParamSetOID;
    private String keyParamSetOID;
    private OooO0OO keyParameters;

    public OooO00o(String str, String str2, String str3) {
        BsUTWEAMAI bsUTWEAMAI;
        try {
            bsUTWEAMAI = (BsUTWEAMAI) DxDJysLV5r.Wja3o2vx62.get(new C8812OooO(str));
        } catch (IllegalArgumentException unused) {
            C8812OooO oooO = (C8812OooO) DxDJysLV5r.HISPj7KHQ7.get(str);
            if (oooO != null) {
                str = oooO.OooOOO();
                bsUTWEAMAI = (BsUTWEAMAI) DxDJysLV5r.Wja3o2vx62.get(oooO);
            } else {
                bsUTWEAMAI = null;
            }
        }
        if (bsUTWEAMAI != null) {
            this.keyParameters = new OooO0OO(bsUTWEAMAI.o0000OO0.OooOO0o(), bsUTWEAMAI.o0000OO.OooOO0o(), bsUTWEAMAI.o0000OOO.OooOO0o());
            this.keyParamSetOID = str;
            this.digestParamSetOID = str2;
            this.encryptionParamSetOID = str3;
            return;
        }
        throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
    }

    public static OooO00o HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        return r7n8df4ovs.OooO0O0() != null ? new OooO00o(r7n8df4ovs.OooO0Oo().OooOOO(), r7n8df4ovs.OooO00o().OooOOO(), r7n8df4ovs.OooO0O0().OooOOO()) : new OooO00o(r7n8df4ovs.OooO0Oo().OooOOO(), r7n8df4ovs.OooO00o().OooOOO(), (String) null);
    }

    public final OooO0OO BsUTWEAMAI() {
        return this.keyParameters;
    }

    public final String DxDJysLV5r() {
        return this.keyParamSetOID;
    }

    public final String Wja3o2vx62() {
        return this.digestParamSetOID;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        if (!this.keyParameters.equals(oooO00o.keyParameters) || !this.digestParamSetOID.equals(oooO00o.digestParamSetOID)) {
            return false;
        }
        String str = this.encryptionParamSetOID;
        String str2 = oooO00o.encryptionParamSetOID;
        return str == str2 || (str != null && str.equals(str2));
    }

    public final String eyd3OXAZgV() {
        return this.encryptionParamSetOID;
    }

    public final int hashCode() {
        int hashCode = this.keyParameters.hashCode() ^ this.digestParamSetOID.hashCode();
        String str = this.encryptionParamSetOID;
        return hashCode ^ (str != null ? str.hashCode() : 0);
    }

    public OooO00o(OooO0OO oooO0OO) {
        this.keyParameters = oooO0OO;
        this.digestParamSetOID = oOOO0O0O.oO.HISPj7KHQ7.OooO0Oo.OooOOO();
        this.encryptionParamSetOID = null;
    }
}
