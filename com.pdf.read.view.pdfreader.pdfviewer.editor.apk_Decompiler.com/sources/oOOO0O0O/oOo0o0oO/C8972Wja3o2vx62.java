package oOOO0O0O.oOO0O0Oo;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8818OooO0o0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO0000.HISPj7KHQ7;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO000oo.SJowARcXwM;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO0OO0O.DxDJysLV5r;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* renamed from: oOOO0O0O.oOO0O0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8972Wja3o2vx62 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Map<C8812OooO, String> algNames;
    private static final C8818OooO0o0 derNull = C8854OoooO.o0000OO0;

    static {
        HashMap hashMap = new HashMap();
        algNames = hashMap;
        hashMap.put(HISPj7KHQ7.eyd3OXAZgV, "Ed25519");
        hashMap.put(HISPj7KHQ7.DxDJysLV5r, "Ed448");
        hashMap.put(C8897Wja3o2vx62.cWbN6pumKk, "SHA1withDSA");
        hashMap.put(C8922OooO0o.o00000OO, "SHA1withDSA");
    }

    public static void DxDJysLV5r(Signature signature, C8877cWbN6pumKk cwbn6pumkk) {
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

    public static String HISPj7KHQ7(C8812OooO oooO) {
        String Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(oooO);
        int indexOf = Wja3o2vx62.indexOf(45);
        if (indexOf <= 0 || Wja3o2vx62.startsWith("SHA3")) {
            return Wja3o2vx62;
        }
        return Wja3o2vx62.substring(0, indexOf) + Wja3o2vx62.substring(indexOf + 1);
    }

    public static String Wja3o2vx62(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7) {
        String eyd3OXAZgV;
        String eyd3OXAZgV2;
        StringBuilder sb;
        String str;
        C8877cWbN6pumKk OooO0OO = hISPj7KHQ7.OooO0OO();
        if (OooO0OO != null && !derNull.OooO0o(OooO0OO)) {
            if (hISPj7KHQ7.OooO00o().OooO0oO(oOOO0O0O.oOO000oo.DxDJysLV5r.OooOoO)) {
                SJowARcXwM OooO0O0 = SJowARcXwM.OooO0O0(OooO0OO);
                sb = new StringBuilder();
                sb.append(HISPj7KHQ7(OooO0O0.OooO00o().OooO00o()));
                str = "withRSAandMGF1";
            } else if (hISPj7KHQ7.OooO00o().OooO0oO(C8922OooO0o.Oooooo0)) {
                C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooO0OO);
                sb = new StringBuilder();
                sb.append(HISPj7KHQ7((C8812OooO) OooOOO0.OooOOOO(0)));
                str = "withECDSA";
            }
            sb.append(str);
            return sb.toString();
        }
        String str2 = algNames.get(hISPj7KHQ7.OooO00o());
        if (str2 != null) {
            return str2;
        }
        C8812OooO OooO00o = hISPj7KHQ7.OooO00o();
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null && (eyd3OXAZgV2 = eyd3OXAZgV(provider, OooO00o)) != null) {
            return eyd3OXAZgV2;
        }
        Provider[] providers = Security.getProviders();
        for (int i = 0; i != providers.length; i++) {
            Provider provider2 = providers[i];
            if (provider != provider2 && (eyd3OXAZgV = eyd3OXAZgV(provider2, OooO00o)) != null) {
                return eyd3OXAZgV;
            }
        }
        return OooO00o.OooOOO();
    }

    public static String eyd3OXAZgV(Provider provider, C8812OooO oooO) {
        String property = provider.getProperty("Alg.Alias.Signature." + oooO);
        if (property != null) {
            return property;
        }
        String property2 = provider.getProperty("Alg.Alias.Signature.OID." + oooO);
        if (property2 != null) {
            return property2;
        }
        return null;
    }
}
