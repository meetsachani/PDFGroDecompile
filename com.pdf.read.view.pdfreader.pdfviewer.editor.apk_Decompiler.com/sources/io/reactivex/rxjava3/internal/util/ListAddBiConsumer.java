package io.reactivex.rxjava3.internal.util;

import java.util.List;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;

public enum ListAddBiConsumer implements C8096eyd3OXAZgV {
    INSTANCE;

    public static <T> C8096eyd3OXAZgV instance() {
        return INSTANCE;
    }

    public List apply(List list, Object obj) {
        list.add(obj);
        return list;
    }
}
