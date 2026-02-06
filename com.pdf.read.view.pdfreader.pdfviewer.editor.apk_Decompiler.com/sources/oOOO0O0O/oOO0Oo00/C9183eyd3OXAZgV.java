package oOOO0O0O.oOO0oo00;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOO00o0.OooO0O0;
import oOOO0O0O.oOO00o0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0oo00.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9183eyd3OXAZgV {
    private static Map<String, C8812OooO> nameToOid = new HashMap();
    private static Map<C8812OooO, String> oidToName = new HashMap();

    static {
        Map<String, C8812OooO> map = nameToOid;
        C8812OooO oooO = Wja3o2vx62.HISPj7KHQ7;
        map.put("SHA-256", oooO);
        Map<String, C8812OooO> map2 = nameToOid;
        C8812OooO oooO2 = Wja3o2vx62.eyd3OXAZgV;
        map2.put("SHA-512", oooO2);
        Map<String, C8812OooO> map3 = nameToOid;
        C8812OooO oooO3 = Wja3o2vx62.OooO0O0;
        map3.put("SHAKE128", oooO3);
        Map<String, C8812OooO> map4 = nameToOid;
        C8812OooO oooO4 = Wja3o2vx62.OooO0OO;
        map4.put("SHAKE256", oooO4);
        oidToName.put(oooO, "SHA-256");
        oidToName.put(oooO2, "SHA-512");
        oidToName.put(oooO3, "SHAKE128");
        oidToName.put(oooO4, "SHAKE256");
    }

    public static C8940OooO0O0 HISPj7KHQ7(C8812OooO oooO) {
        if (oooO.OooO0oO(Wja3o2vx62.HISPj7KHQ7)) {
            return new cWbN6pumKk();
        }
        if (oooO.OooO0oO(Wja3o2vx62.eyd3OXAZgV)) {
            return new OooO00o();
        }
        if (oooO.OooO0oO(Wja3o2vx62.OooO0O0)) {
            return new OooO0O0(128);
        }
        if (oooO.OooO0oO(Wja3o2vx62.OooO0OO)) {
            return new OooO0O0(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + oooO);
    }

    public static String Wja3o2vx62(C8812OooO oooO) {
        String str = oidToName.get(oooO);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + oooO);
    }

    public static C8812OooO eyd3OXAZgV(String str) {
        C8812OooO oooO = nameToOid.get(str);
        if (oooO != null) {
            return oooO;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("unrecognized digest name: ", str));
    }
}
