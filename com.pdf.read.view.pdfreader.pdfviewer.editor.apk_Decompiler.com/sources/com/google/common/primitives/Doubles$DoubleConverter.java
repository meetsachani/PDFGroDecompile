package com.google.common.primitives;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;

final class Doubles$DoubleConverter extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Doubles$DoubleConverter();
    private static final long serialVersionUID = 1;

    private Doubles$DoubleConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Doubles.stringConverter()";
    }

    public String doBackward(Double d) {
        return d.toString();
    }

    public Double doForward(String str) {
        return Double.valueOf(str);
    }
}
