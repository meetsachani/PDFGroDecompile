package com.ping.comed.primitives;

import com.ping.comed.base.eyd3OXAZgV;
import java.io.Serializable;

final class Longs$LongConverter extends eyd3OXAZgV implements Serializable {
    static final Longs$LongConverter INSTANCE = new Longs$LongConverter();
    private static final long serialVersionUID = 1;

    private Longs$LongConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public Long doForward(String str) {
        return Long.decode(str);
    }

    public String toString() {
        return "Longs.stringConverter()";
    }

    public String doBackward(Long l) {
        return l.toString();
    }
}
