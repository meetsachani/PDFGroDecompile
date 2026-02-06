package oOOO0O0O.oOo0000O;

import androidx.core.app.NotificationCompat;
import com.google.common.base.BsUTWEAMAI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.o000OOo;

/* renamed from: oOOO0O0O.oOo0000O.o000O0o  reason: case insensitive filesystem */
public final class C9671o000O0o {
    private final o000O000 defaultMethodConfig;
    private final Map<String, ?> healthCheckingConfig;
    private final Object loadBalancingConfig;
    private final o00O0000 retryThrottling;
    private final Map<String, o000O000> serviceMap;
    private final Map<String, o000O000> serviceMethodMap;

    public C9671o000O0o(o000O000 o000o000, HashMap hashMap, HashMap hashMap2, o00O0000 o00o0000, Object obj, Map map) {
        this.defaultMethodConfig = o000o000;
        this.serviceMethodMap = Collections.unmodifiableMap(new HashMap(hashMap));
        this.serviceMap = Collections.unmodifiableMap(new HashMap(hashMap2));
        this.retryThrottling = o00o0000;
        this.loadBalancingConfig = obj;
        this.healthCheckingConfig = map != null ? Collections.unmodifiableMap(new HashMap(map)) : null;
    }

    public static C9671o000O0o HISPj7KHQ7(Map map, boolean z, int i, int i2, Object obj) {
        o00O0000 o00o0000;
        o00O0000 o00o00002;
        Map cWbN6pumKk;
        Map map2 = map;
        boolean z2 = z;
        if (z2) {
            if (map2 == null || (cWbN6pumKk = C9659o0000Ooo.cWbN6pumKk("retryThrottling", map2)) == null) {
                o00o00002 = null;
            } else {
                float floatValue = C9659o0000Ooo.BsUTWEAMAI("maxTokens", cWbN6pumKk).floatValue();
                float floatValue2 = C9659o0000Ooo.BsUTWEAMAI("tokenRatio", cWbN6pumKk).floatValue();
                C5505OooOOO0.OoooOoO(floatValue > 0.0f, "maxToken should be greater than zero");
                C5505OooOOO0.OoooOoO(floatValue2 > 0.0f, "tokenRatio should be greater than zero");
                o00o00002 = new o00O0000(floatValue, floatValue2);
            }
            o00o0000 = o00o00002;
        } else {
            o00o0000 = null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Map cWbN6pumKk2 = map2 == null ? null : C9659o0000Ooo.cWbN6pumKk("healthCheckConfig", map2);
        List<Map> eyd3OXAZgV = C9659o0000Ooo.eyd3OXAZgV("methodConfig", map2);
        if (eyd3OXAZgV == null) {
            eyd3OXAZgV = null;
        } else {
            C9659o0000Ooo.HISPj7KHQ7(eyd3OXAZgV);
        }
        if (eyd3OXAZgV == null) {
            return new C9671o000O0o((o000O000) null, hashMap, hashMap2, o00o0000, obj, cWbN6pumKk2);
        }
        o000O000 o000o000 = null;
        for (Map map3 : eyd3OXAZgV) {
            o000O000 o000o0002 = new o000O000(map3, z2, i, i2);
            List<Map> eyd3OXAZgV2 = C9659o0000Ooo.eyd3OXAZgV("name", map3);
            if (eyd3OXAZgV2 == null) {
                eyd3OXAZgV2 = null;
            } else {
                C9659o0000Ooo.HISPj7KHQ7(eyd3OXAZgV2);
            }
            if (eyd3OXAZgV2 != null && !eyd3OXAZgV2.isEmpty()) {
                for (Map map4 : eyd3OXAZgV2) {
                    String SJowARcXwM = C9659o0000Ooo.SJowARcXwM(NotificationCompat.CATEGORY_SERVICE, map4);
                    String SJowARcXwM2 = C9659o0000Ooo.SJowARcXwM("method", map4);
                    if (BsUTWEAMAI.eyd3OXAZgV(SJowARcXwM)) {
                        C5505OooOOO0.Oooo0o0(SJowARcXwM2, "missing service name for method %s", BsUTWEAMAI.eyd3OXAZgV(SJowARcXwM2));
                        C5505OooOOO0.Oooo0o0(map2, "Duplicate default method config in service config %s", o000o000 == null);
                        o000o000 = o000o0002;
                    } else if (BsUTWEAMAI.eyd3OXAZgV(SJowARcXwM2)) {
                        C5505OooOOO0.Oooo0o0(SJowARcXwM, "Duplicate service %s", !hashMap2.containsKey(SJowARcXwM));
                        hashMap2.put(SJowARcXwM, o000o0002);
                    } else {
                        String HISPj7KHQ7 = o000OOo.HISPj7KHQ7(SJowARcXwM, SJowARcXwM2);
                        C5505OooOOO0.Oooo0o0(HISPj7KHQ7, "Duplicate method name %s", !hashMap.containsKey(HISPj7KHQ7));
                        hashMap.put(HISPj7KHQ7, o000o0002);
                    }
                }
            }
        }
        return new C9671o000O0o(o000o000, hashMap, hashMap2, o00o0000, obj, cWbN6pumKk2);
    }

    public final o000O000 BsUTWEAMAI(o000OOo o000ooo) {
        o000O000 o000o000 = this.serviceMethodMap.get(o000ooo.Wja3o2vx62());
        if (o000o000 == null) {
            o000o000 = this.serviceMap.get(o000ooo.eyd3OXAZgV());
        }
        return o000o000 == null ? this.defaultMethodConfig : o000o000;
    }

    public final Object DxDJysLV5r() {
        return this.loadBalancingConfig;
    }

    public final o00O0000 R7N8DF4OVS() {
        return this.retryThrottling;
    }

    public final C9681o000OoO Wja3o2vx62() {
        if (!this.serviceMap.isEmpty() || !this.serviceMethodMap.isEmpty() || this.defaultMethodConfig != null) {
            return new C9681o000OoO(this);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9671o000O0o.class != obj.getClass()) {
            return false;
        }
        C9671o000O0o o000o0o = (C9671o000O0o) obj;
        return C4651Wja3o2vx62.OooOo00(this.defaultMethodConfig, o000o0o.defaultMethodConfig) && C4651Wja3o2vx62.OooOo00(this.serviceMethodMap, o000o0o.serviceMethodMap) && C4651Wja3o2vx62.OooOo00(this.serviceMap, o000o0o.serviceMap) && C4651Wja3o2vx62.OooOo00(this.retryThrottling, o000o0o.retryThrottling) && C4651Wja3o2vx62.OooOo00(this.loadBalancingConfig, o000o0o.loadBalancingConfig);
    }

    public final Map eyd3OXAZgV() {
        return this.healthCheckingConfig;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.defaultMethodConfig, this.serviceMethodMap, this.serviceMap, this.retryThrottling, this.loadBalancingConfig});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.defaultMethodConfig, "defaultMethodConfig");
        o000oOoO.eyd3OXAZgV(this.serviceMethodMap, "serviceMethodMap");
        o000oOoO.eyd3OXAZgV(this.serviceMap, "serviceMap");
        o000oOoO.eyd3OXAZgV(this.retryThrottling, "retryThrottling");
        o000oOoO.eyd3OXAZgV(this.loadBalancingConfig, "loadBalancingConfig");
        return o000oOoO.toString();
    }
}
