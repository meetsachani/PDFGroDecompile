package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0o0o.C9075Wja3o2vx62;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class eyd3OXAZgV implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(C9075Wja3o2vx62.HISPj7KHQ7);
        eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(C9075Wja3o2vx62.eyd3OXAZgV);
        eyd3OXAZgV eyd3oxazgv3 = new eyd3OXAZgV(C9075Wja3o2vx62.BsUTWEAMAI);
        eyd3OXAZgV eyd3oxazgv4 = new eyd3OXAZgV(C9075Wja3o2vx62.Wja3o2vx62);
        eyd3OXAZgV eyd3oxazgv5 = new eyd3OXAZgV(C9075Wja3o2vx62.DxDJysLV5r);
        eyd3OXAZgV eyd3oxazgv6 = new eyd3OXAZgV(C9075Wja3o2vx62.R7N8DF4OVS);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("dilithium2", eyd3oxazgv);
        parameters.put("dilithium3", eyd3oxazgv2);
        parameters.put("dilithium5", eyd3oxazgv3);
        parameters.put("dilithium2-aes", eyd3oxazgv4);
        parameters.put("dilithium3-aes", eyd3oxazgv5);
        parameters.put("dilithium5-aes", eyd3oxazgv6);
    }

    public eyd3OXAZgV(C9075Wja3o2vx62 wja3o2vx62) {
        this.name = wja3o2vx62.HISPj7KHQ7();
    }

    public static eyd3OXAZgV HISPj7KHQ7(String str) {
        return (eyd3OXAZgV) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
