package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0oOO0.C9115R7N8DF4OVS;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oOO.OooO0oO  reason: case insensitive filesystem */
public final class C8891OooO0oO implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        C8891OooO0oO oooO0oO = new C8891OooO0oO(C9115R7N8DF4OVS.o0000OO0);
        C8891OooO0oO oooO0oO2 = new C8891OooO0oO(C9115R7N8DF4OVS.o0000OO);
        C8891OooO0oO oooO0oO3 = new C8891OooO0oO(C9115R7N8DF4OVS.o0000OOO);
        C8891OooO0oO oooO0oO4 = new C8891OooO0oO(C9115R7N8DF4OVS.o0000OOo);
        C8891OooO0oO oooO0oO5 = new C8891OooO0oO(C9115R7N8DF4OVS.o0000Oo0);
        C8891OooO0oO oooO0oO6 = new C8891OooO0oO(C9115R7N8DF4OVS.o0000Oo);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("sntrup653", oooO0oO);
        parameters.put("sntrup761", oooO0oO2);
        parameters.put("sntrup857", oooO0oO3);
        parameters.put("sntrup953", oooO0oO4);
        parameters.put("sntrup1013", oooO0oO5);
        parameters.put("sntrup1277", oooO0oO6);
    }

    public C8891OooO0oO(C9115R7N8DF4OVS r7n8df4ovs) {
        this.name = r7n8df4ovs.HISPj7KHQ7();
    }

    public static C8891OooO0oO HISPj7KHQ7(String str) {
        return (C8891OooO0oO) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
