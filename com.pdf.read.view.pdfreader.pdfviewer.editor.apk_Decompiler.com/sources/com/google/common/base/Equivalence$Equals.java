package com.google.common.base;

import java.io.Serializable;

final class Equivalence$Equals extends DxDJysLV5r implements Serializable {
    static final Equivalence$Equals INSTANCE = new Equivalence$Equals();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return INSTANCE;
    }

    public boolean doEquivalent(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public int doHash(Object obj) {
        return obj.hashCode();
    }
}
