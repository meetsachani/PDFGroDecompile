package io.reactivex.internal.util;

import java.util.List;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;

public enum ListAddBiConsumer implements C7870eyd3OXAZgV {
    INSTANCE;

    public static <T> C7870eyd3OXAZgV instance() {
        return INSTANCE;
    }

    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
