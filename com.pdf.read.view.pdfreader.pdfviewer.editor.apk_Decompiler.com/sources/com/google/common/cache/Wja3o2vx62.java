package com.google.common.cache;

import java.util.Map;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0Ooo0oo.C5434cWbN6pumKk;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.OooOo;

public abstract class Wja3o2vx62 {
    public static <K, V> Wja3o2vx62 asyncReloading(Wja3o2vx62 wja3o2vx62, Executor executor) {
        wja3o2vx62.getClass();
        executor.getClass();
        return new C5434cWbN6pumKk(wja3o2vx62, executor);
    }

    public static <K, V> Wja3o2vx62 from(C5368OooO0o oooO0o) {
        return new CacheLoader$FunctionToCacheLoader(oooO0o);
    }

    public abstract Object load(Object obj);

    public Map<Object, Object> loadAll(Iterable<Object> iterable) throws Exception {
        throw new CacheLoader$UnsupportedLoadingOperationException();
    }

    public C5537OooOoOO reload(Object obj, Object obj2) throws Exception {
        obj.getClass();
        obj2.getClass();
        Object load = load(obj);
        return load == null ? OooOo.o0000OO0 : new OooOo(load);
    }

    public static <V> Wja3o2vx62 from(C5382OooOo oooOo) {
        return new CacheLoader$SupplierToCacheLoader(oooOo);
    }
}
