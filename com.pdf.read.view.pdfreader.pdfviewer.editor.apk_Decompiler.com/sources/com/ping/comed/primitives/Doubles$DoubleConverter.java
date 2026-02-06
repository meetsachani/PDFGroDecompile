package com.ping.comed.primitives;

import com.ping.comed.base.eyd3OXAZgV;
import java.io.Serializable;

final class Doubles$DoubleConverter extends eyd3OXAZgV implements Serializable {
    static final Doubles$DoubleConverter INSTANCE = new Doubles$DoubleConverter();
    private static final long serialVersionUID = 1;

    private Doubles$DoubleConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public Double doForward(String str) {
        return Double.valueOf(str);
    }

    public String toString() {
        return "Doubles.stringConverter()";
    }

    public String doBackward(Double d) {
        return d.toString();
    }
}
