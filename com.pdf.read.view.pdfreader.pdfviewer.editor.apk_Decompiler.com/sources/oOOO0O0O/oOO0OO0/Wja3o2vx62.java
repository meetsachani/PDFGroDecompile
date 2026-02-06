package oOOO0O0O.oOO0OO0;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00o0O.C8957eyd3OXAZgV;

public final class Wja3o2vx62 implements AlgorithmParameterSpec {
    private static Map oidMappings;
    private byte[] sBox;
    private byte[] ukm;

    static {
        HashMap hashMap = new HashMap();
        oidMappings = hashMap;
        hashMap.put(HISPj7KHQ7.BsUTWEAMAI, "E-A");
        oidMappings.put(HISPj7KHQ7.R7N8DF4OVS, "E-B");
        oidMappings.put(HISPj7KHQ7.cWbN6pumKk, "E-C");
        oidMappings.put(HISPj7KHQ7.SJowARcXwM, "E-D");
        oidMappings.put(oOOO0O0O.oOO00.HISPj7KHQ7.OooO0Oo, "Param-Z");
    }

    public Wja3o2vx62(C8812OooO oooO, byte[] bArr) {
        String str = (String) oidMappings.get(oooO);
        if (str != null) {
            this.ukm = null;
            this.sBox = null;
            this.sBox = C8957eyd3OXAZgV.BsUTWEAMAI(str);
            this.ukm = C3607eyd3OXAZgV.OooO0o(bArr);
            return;
        }
        throw new IllegalArgumentException("unknown OID: " + oooO);
    }
}
