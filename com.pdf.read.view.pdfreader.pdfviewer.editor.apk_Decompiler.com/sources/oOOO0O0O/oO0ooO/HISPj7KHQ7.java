package oOOO0O0O.oO0OOO;

import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OooO0.C8019HISPj7KHQ7;
import oOOO0O0O.oO0OooO0.C8020R7N8DF4OVS;
import oOOO0O0O.oO0OooO0.C8021Wja3o2vx62;

public abstract class HISPj7KHQ7 {
    private static volatile C7867SJowARcXwM onInitMainThreadHandler;
    private static volatile C7867SJowARcXwM onMainThreadHandler;

    public static C7793OooOOO HISPj7KHQ7(C8019HISPj7KHQ7 hISPj7KHQ7) {
        C7867SJowARcXwM sJowARcXwM = onInitMainThreadHandler;
        if (sJowARcXwM == null) {
            try {
                C8020R7N8DF4OVS r7n8df4ovs = C8021Wja3o2vx62.HISPj7KHQ7;
                if (r7n8df4ovs != null) {
                    return r7n8df4ovs;
                }
                throw new NullPointerException("Scheduler Callable returned null");
            } catch (Throwable th) {
                throw io.reactivex.internal.util.HISPj7KHQ7.DxDJysLV5r(th);
            }
        } else {
            try {
                C7793OooOOO oooOOO = (C7793OooOOO) sJowARcXwM.apply(hISPj7KHQ7);
                if (oooOOO != null) {
                    return oooOOO;
                }
                throw new NullPointerException("Scheduler Callable returned null");
            } catch (Throwable th2) {
                throw io.reactivex.internal.util.HISPj7KHQ7.DxDJysLV5r(th2);
            }
        }
    }

    public static C7793OooOOO Wja3o2vx62(C7793OooOOO oooOOO) {
        if (oooOOO != null) {
            C7867SJowARcXwM sJowARcXwM = onMainThreadHandler;
            if (sJowARcXwM == null) {
                return oooOOO;
            }
            try {
                return (C7793OooOOO) sJowARcXwM.apply(oooOOO);
            } catch (Throwable th) {
                throw io.reactivex.internal.util.HISPj7KHQ7.DxDJysLV5r(th);
            }
        } else {
            throw new NullPointerException("scheduler == null");
        }
    }
}
