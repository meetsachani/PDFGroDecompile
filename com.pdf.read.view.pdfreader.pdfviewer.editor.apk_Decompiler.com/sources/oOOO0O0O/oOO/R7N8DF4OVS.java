package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0oO0.C9092eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class R7N8DF4OVS implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(C9092eyd3OXAZgV.o0000OO0);
        R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(C9092eyd3OXAZgV.o0000OO);
        R7N8DF4OVS r7n8df4ovs3 = new R7N8DF4OVS(C9092eyd3OXAZgV.o0000OOO);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("hqc128", r7n8df4ovs);
        parameters.put("hqc192", r7n8df4ovs2);
        parameters.put("hqc256", r7n8df4ovs3);
    }

    public R7N8DF4OVS(C9092eyd3OXAZgV eyd3oxazgv) {
        this.name = eyd3oxazgv.HISPj7KHQ7();
    }

    public static R7N8DF4OVS HISPj7KHQ7(String str) {
        return (R7N8DF4OVS) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
