package oOOO0O0O.oOo0000O;

import io.grpc.internal.Wja3o2vx62;
import java.util.Map;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7618o00000Oo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public final class oOO00O extends C7618o00000Oo {
    private final Wja3o2vx62 autoLoadBalancerFactory;
    private final int maxHedgedAttemptsLimit;
    private final int maxRetryAttemptsLimit;
    private final boolean retryEnabled;

    public oOO00O(boolean z, int i, int i2, Wja3o2vx62 wja3o2vx62) {
        this.retryEnabled = z;
        this.maxRetryAttemptsLimit = i;
        this.maxHedgedAttemptsLimit = i2;
        this.autoLoadBalancerFactory = wja3o2vx62;
    }

    public final C7617o000000o HISPj7KHQ7(Map map) {
        Object obj;
        try {
            C7617o000000o DxDJysLV5r = this.autoLoadBalancerFactory.DxDJysLV5r(map);
            if (DxDJysLV5r == null) {
                obj = null;
            } else if (DxDJysLV5r.Wja3o2vx62() != null) {
                return new C7617o000000o(DxDJysLV5r.Wja3o2vx62());
            } else {
                obj = DxDJysLV5r.HISPj7KHQ7();
            }
            return new C7617o000000o((Object) C9671o000O0o.HISPj7KHQ7(map, this.retryEnabled, this.maxRetryAttemptsLimit, this.maxHedgedAttemptsLimit, obj));
        } catch (RuntimeException e) {
            return new C7617o000000o(C7622o0000oO.eyd3OXAZgV.OooO0OO("failed to parse service config").OooO0O0(e));
        }
    }
}
