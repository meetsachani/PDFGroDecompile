package com.google.common.primitives;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;

final class Floats$FloatConverter extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Floats$FloatConverter();
    private static final long serialVersionUID = 1;

    private Floats$FloatConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Floats.stringConverter()";
    }

    public String doBackward(Float f) {
        return f.toString();
    }

    public Float doForward(String str) {
        return Float.valueOf(str);
    }
}
