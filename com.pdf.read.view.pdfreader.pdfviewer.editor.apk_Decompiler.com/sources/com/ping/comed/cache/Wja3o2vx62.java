package com.ping.comed.cache;

import java.util.Map;
import java.util.concurrent.Executor;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oO00OOOo.R7N8DF4OVS;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00OOoo.C7329OyIbF7L6XB;
import oOOO0O0O.oO00OOoo.C7331SJowARcXwM;

public abstract class Wja3o2vx62 {
    public static <K, V> Wja3o2vx62 asyncReloading(Wja3o2vx62 wja3o2vx62, Executor executor) {
        wja3o2vx62.getClass();
        executor.getClass();
        return new R7N8DF4OVS(wja3o2vx62, executor);
    }

    public static <K, V> Wja3o2vx62 from(OooO0OO oooO0OO) {
        return new CacheLoader$FunctionToCacheLoader(oooO0OO);
    }

    public abstract Object load(Object obj);

    public Map<Object, Object> loadAll(Iterable<Object> iterable) throws Exception {
        throw new CacheLoader$UnsupportedLoadingOperationException();
    }

    public C7323OooO00o reload(Object obj, Object obj2) throws Exception {
        obj.getClass();
        obj2.getClass();
        Object load = load(obj);
        int i = C7329OyIbF7L6XB.HISPj7KHQ7;
        return new C7331SJowARcXwM(load);
    }

    public static <V> Wja3o2vx62 from(OooOOOO oooOOOO) {
        return new CacheLoader$SupplierToCacheLoader(oooOOOO);
    }
}
