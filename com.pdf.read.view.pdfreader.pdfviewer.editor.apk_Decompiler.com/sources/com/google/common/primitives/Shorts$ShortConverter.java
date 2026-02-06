package com.google.common.primitives;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;

final class Shorts$ShortConverter extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Shorts$ShortConverter();
    private static final long serialVersionUID = 1;

    private Shorts$ShortConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Shorts.stringConverter()";
    }

    public String doBackward(Short sh) {
        return sh.toString();
    }

    public Short doForward(String str) {
        return Short.decode(str);
    }
}
