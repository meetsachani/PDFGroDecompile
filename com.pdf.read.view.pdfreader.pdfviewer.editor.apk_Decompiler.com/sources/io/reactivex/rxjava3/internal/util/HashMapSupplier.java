package io.reactivex.rxjava3.internal.util;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0o0O00.OooO00o;

public enum HashMapSupplier implements OooO00o {
    INSTANCE;

    public static <K, V> OooO00o asSupplier() {
        return INSTANCE;
    }

    public Map<Object, Object> get() {
        return new HashMap();
    }
}
