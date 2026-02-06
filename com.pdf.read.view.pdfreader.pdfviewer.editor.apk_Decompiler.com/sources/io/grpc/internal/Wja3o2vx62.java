package io.grpc.internal;

import java.util.List;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00O0O;
import oOOO0O0O.oO00ooOo.o00Oo0;
import oOOO0O0O.oOo0000O.o00O0O00;

public final class Wja3o2vx62 {
    /* access modifiers changed from: private */
    public final String defaultPolicy;
    /* access modifiers changed from: private */
    public final o00Oo0 registry;

    public Wja3o2vx62(String str) {
        o00Oo0 HISPj7KHQ7 = o00Oo0.HISPj7KHQ7();
        C5505OooOOO0.OoooO0O(HISPj7KHQ7, "registry");
        this.registry = HISPj7KHQ7;
        C5505OooOOO0.OoooO0O(str, "defaultPolicy");
        this.defaultPolicy = str;
    }

    public static o00O0O eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, String str) {
        o00O0O Wja3o2vx62 = wja3o2vx62.registry.Wja3o2vx62(str);
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62;
        }
        throw new AutoConfiguredLoadBalancerFactory$PolicyException(OooOOO0.OooO00o("Trying to load '", str, "' because using default policy, but it's unavailable"));
    }

    public final C7617o000000o DxDJysLV5r(Map map) {
        List list;
        if (map != null) {
            try {
                list = o00O0O00.OooO0o(o00O0O00.OyIbF7L6XB(map));
            } catch (RuntimeException e) {
                return new C7617o000000o(C7622o0000oO.eyd3OXAZgV.OooO0OO("can't parse load balancer configuration").OooO0O0(e));
            }
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return o00O0O00.OooO0Oo(list, this.registry);
    }
}
