package com.ping.comed.primitives;

import com.ping.comed.base.eyd3OXAZgV;
import java.io.Serializable;

final class Floats$FloatConverter extends eyd3OXAZgV implements Serializable {
    static final Floats$FloatConverter INSTANCE = new Floats$FloatConverter();
    private static final long serialVersionUID = 1;

    private Floats$FloatConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public Float doForward(String str) {
        return Float.valueOf(str);
    }

    public String toString() {
        return "Floats.stringConverter()";
    }

    public String doBackward(Float f) {
        return f.toString();
    }
}
