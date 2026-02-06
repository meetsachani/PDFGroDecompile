package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0oO00.C9093BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class BsUTWEAMAI implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000OO0);
        BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000OO);
        BsUTWEAMAI bsUTWEAMAI3 = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000OOO);
        BsUTWEAMAI bsUTWEAMAI4 = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000OOo);
        BsUTWEAMAI bsUTWEAMAI5 = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000Oo0);
        BsUTWEAMAI bsUTWEAMAI6 = new BsUTWEAMAI(C9093BsUTWEAMAI.o0000Oo);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("frodokem19888r3", bsUTWEAMAI);
        parameters.put("frodokem19888shaker3", bsUTWEAMAI2);
        parameters.put("frodokem31296r3", bsUTWEAMAI3);
        parameters.put("frodokem31296shaker3", bsUTWEAMAI4);
        parameters.put("frodokem43088r3", bsUTWEAMAI5);
        parameters.put("frodokem43088shaker3", bsUTWEAMAI6);
        parameters.put("frodokem640aes", bsUTWEAMAI);
        parameters.put("frodokem640shake", bsUTWEAMAI2);
        parameters.put("frodokem976aes", bsUTWEAMAI3);
        parameters.put("frodokem976shake", bsUTWEAMAI4);
        parameters.put("frodokem1344aes", bsUTWEAMAI5);
        parameters.put("frodokem1344shake", bsUTWEAMAI6);
    }

    public BsUTWEAMAI(C9093BsUTWEAMAI bsUTWEAMAI) {
        this.name = bsUTWEAMAI.HISPj7KHQ7();
    }

    public static BsUTWEAMAI HISPj7KHQ7(String str) {
        return (BsUTWEAMAI) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
