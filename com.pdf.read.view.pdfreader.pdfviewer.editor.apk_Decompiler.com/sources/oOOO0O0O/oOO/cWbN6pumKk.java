package oOOO0O0O.oOO;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO0o0oO.C9080Wja3o2vx62;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class cWbN6pumKk implements AlgorithmParameterSpec {
    private static Map parameters;
    private final String name;

    static {
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(C9080Wja3o2vx62.HISPj7KHQ7);
        cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(C9080Wja3o2vx62.Wja3o2vx62);
        cWbN6pumKk cwbn6pumkk3 = new cWbN6pumKk(C9080Wja3o2vx62.eyd3OXAZgV);
        cWbN6pumKk cwbn6pumkk4 = new cWbN6pumKk(C9080Wja3o2vx62.DxDJysLV5r);
        cWbN6pumKk cwbn6pumkk5 = new cWbN6pumKk(C9080Wja3o2vx62.BsUTWEAMAI);
        cWbN6pumKk cwbn6pumkk6 = new cWbN6pumKk(C9080Wja3o2vx62.R7N8DF4OVS);
        HashMap hashMap = new HashMap();
        parameters = hashMap;
        hashMap.put("kyber512", cwbn6pumkk);
        parameters.put("kyber768", cwbn6pumkk2);
        parameters.put("kyber1024", cwbn6pumkk3);
        parameters.put("kyber512-aes", cwbn6pumkk4);
        parameters.put("kyber768-aes", cwbn6pumkk5);
        parameters.put("kyber1024-aes", cwbn6pumkk6);
    }

    public cWbN6pumKk(C9080Wja3o2vx62 wja3o2vx62) {
        this.name = wja3o2vx62.HISPj7KHQ7();
    }

    public static cWbN6pumKk HISPj7KHQ7(String str) {
        return (cWbN6pumKk) parameters.get(OooO00o.DxDJysLV5r(str));
    }
}
