package com.google.common.primitives;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;

final class Ints$IntConverter extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Ints$IntConverter();
    private static final long serialVersionUID = 1;

    private Ints$IntConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Ints.stringConverter()";
    }

    public String doBackward(Integer num) {
        return num.toString();
    }

    public Integer doForward(String str) {
        return Integer.decode(str);
    }
}
