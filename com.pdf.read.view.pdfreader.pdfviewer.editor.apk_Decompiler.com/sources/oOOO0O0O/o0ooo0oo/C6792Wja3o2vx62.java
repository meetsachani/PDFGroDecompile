package oOOO0O0O.o0ooO0oO;

import java.util.HashMap;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;

/* renamed from: oOOO0O0O.o0ooO0oO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6792Wja3o2vx62 {
    private static final HashMap<String, Object> cacheByteCid = new HashMap<>();
    private static final HashMap<String, C6793eyd3OXAZgV> cacheCidByte = new HashMap<>();
    private static final HashMap<String, C6789DxDJysLV5r> cacheCidUni = new HashMap<>();
    private static final HashMap<String, C6791R7N8DF4OVS> cacheUniCid = new HashMap<>();

    public static C6793eyd3OXAZgV HISPj7KHQ7(String str) {
        C6793eyd3OXAZgV eyd3oxazgv;
        HashMap<String, C6793eyd3OXAZgV> hashMap = cacheCidByte;
        synchronized (hashMap) {
            eyd3oxazgv = hashMap.get(str);
        }
        if (eyd3oxazgv == null) {
            eyd3oxazgv = new C6793eyd3OXAZgV();
            C6788BsUTWEAMAI.HISPj7KHQ7(str, eyd3oxazgv, new C6668Wja3o2vx62(14), 0);
            synchronized (hashMap) {
                hashMap.put(str, eyd3oxazgv);
            }
        }
        return eyd3oxazgv;
    }

    public static C6789DxDJysLV5r Wja3o2vx62(String str) {
        C6789DxDJysLV5r dxDJysLV5r;
        HashMap<String, C6789DxDJysLV5r> hashMap = cacheCidUni;
        synchronized (hashMap) {
            dxDJysLV5r = hashMap.get(str);
        }
        if (dxDJysLV5r == null) {
            dxDJysLV5r = new C6789DxDJysLV5r();
            C6788BsUTWEAMAI.HISPj7KHQ7(str, dxDJysLV5r, new C6668Wja3o2vx62(14), 0);
            synchronized (hashMap) {
                hashMap.put(str, dxDJysLV5r);
            }
        }
        return dxDJysLV5r;
    }

    public static C6791R7N8DF4OVS eyd3OXAZgV(String str) {
        C6791R7N8DF4OVS r7n8df4ovs;
        HashMap<String, C6791R7N8DF4OVS> hashMap = cacheUniCid;
        synchronized (hashMap) {
            r7n8df4ovs = hashMap.get(str);
        }
        if (r7n8df4ovs == null) {
            r7n8df4ovs = new C6791R7N8DF4OVS();
            C6788BsUTWEAMAI.HISPj7KHQ7(str, r7n8df4ovs, new C6668Wja3o2vx62(14), 0);
            synchronized (hashMap) {
                hashMap.put(str, r7n8df4ovs);
            }
        }
        return r7n8df4ovs;
    }
}
