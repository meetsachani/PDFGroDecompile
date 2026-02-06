package io.reactivex.rxjava3.internal.util;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;

public enum ArrayListSupplier implements OooO00o, SJowARcXwM {
    INSTANCE;

    public static <T, O> SJowARcXwM asFunction() {
        return INSTANCE;
    }

    public static <T> OooO00o asSupplier() {
        return INSTANCE;
    }

    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    public List<Object> get() {
        return new ArrayList();
    }
}
