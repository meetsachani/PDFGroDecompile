package oOOO0O0O.oOO0OOO;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8818OooO0o0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO000oo.SJowARcXwM;
import oOOO0O0O.oOO00OOo.C8922OooO0o;

public abstract class DxDJysLV5r {
    private static final C8818OooO0o0 derNull = C8854OoooO.o0000OO0;

    public static String HISPj7KHQ7(C8812OooO oooO) {
        return oOOO0O0O.oOO000oo.DxDJysLV5r.Oooo0o.OooO0oO(oooO) ? SameMD5.TAG : C8897Wja3o2vx62.R7N8DF4OVS.OooO0oO(oooO) ? "SHA1" : Wja3o2vx62.DxDJysLV5r.OooO0oO(oooO) ? "SHA224" : Wja3o2vx62.HISPj7KHQ7.OooO0oO(oooO) ? "SHA256" : Wja3o2vx62.Wja3o2vx62.OooO0oO(oooO) ? "SHA384" : Wja3o2vx62.eyd3OXAZgV.OooO0oO(oooO) ? "SHA512" : oOOO0O0O.oOO00O0.Wja3o2vx62.Wja3o2vx62.OooO0oO(oooO) ? "RIPEMD128" : oOOO0O0O.oOO00O0.Wja3o2vx62.HISPj7KHQ7.OooO0oO(oooO) ? "RIPEMD160" : oOOO0O0O.oOO00O0.Wja3o2vx62.eyd3OXAZgV.OooO0oO(oooO) ? "RIPEMD256" : HISPj7KHQ7.HISPj7KHQ7.OooO0oO(oooO) ? "GOST3411" : oooO.OooOOO();
    }

    public static String Wja3o2vx62(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7) {
        C8877cWbN6pumKk OooO0OO = hISPj7KHQ7.OooO0OO();
        if (OooO0OO != null && !derNull.OooO0o(OooO0OO)) {
            if (hISPj7KHQ7.OooO00o().OooO0oO(oOOO0O0O.oOO000oo.DxDJysLV5r.OooOoO)) {
                SJowARcXwM OooO0O0 = SJowARcXwM.OooO0O0(OooO0OO);
                return HISPj7KHQ7(OooO0O0.OooO00o().OooO00o()) + "withRSAandMGF1";
            } else if (hISPj7KHQ7.OooO00o().OooO0oO(C8922OooO0o.Oooooo0)) {
                C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooO0OO);
                return HISPj7KHQ7(C8812OooO.OooOOOO(OooOOO0.OooOOOO(0))) + "withECDSA";
            }
        }
        return hISPj7KHQ7.OooO00o().OooOOO();
    }

    public static void eyd3OXAZgV(Signature signature, C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk != null && !derNull.OooO0o(cwbn6pumkk)) {
            AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(cwbn6pumkk.BsUTWEAMAI().getEncoded());
                if (signature.getAlgorithm().endsWith("MGF1")) {
                    try {
                        signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                    } catch (GeneralSecurityException e) {
                        throw new SignatureException("Exception extracting parameters: " + e.getMessage());
                    }
                }
            } catch (IOException e2) {
                throw new SignatureException(C2371HISPj7KHQ7.SJowARcXwM(e2, new StringBuilder("IOException decoding parameters: ")));
            }
        }
    }
}
