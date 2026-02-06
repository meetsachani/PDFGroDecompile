package com.google.common.primitives;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;

final class Longs$LongConverter extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Longs$LongConverter();
    private static final long serialVersionUID = 1;

    private Longs$LongConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Longs.stringConverter()";
    }

    public String doBackward(Long l) {
        return l.toString();
    }

    public Long doForward(String str) {
        return Long.decode(str);
    }
}
