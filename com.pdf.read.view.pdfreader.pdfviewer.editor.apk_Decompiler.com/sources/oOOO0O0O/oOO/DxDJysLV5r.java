package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0o0oo.C9084Wja3o2vx62;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class DxDJysLV5r implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(C9084Wja3o2vx62.o0000OO0);
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(C9084Wja3o2vx62.o0000OO);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("falcon-512", dxDJysLV5r);
        parameters.put("falcon-1024", dxDJysLV5r2);
    }

    public DxDJysLV5r(C9084Wja3o2vx62 wja3o2vx62) {
        this.name = wja3o2vx62.Wja3o2vx62();
    }

    public static DxDJysLV5r HISPj7KHQ7(String str) {
        return (DxDJysLV5r) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
