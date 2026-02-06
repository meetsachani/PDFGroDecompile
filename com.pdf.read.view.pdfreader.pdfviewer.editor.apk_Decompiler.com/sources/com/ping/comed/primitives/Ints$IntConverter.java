package com.ping.comed.primitives;

import com.ping.comed.base.eyd3OXAZgV;
import java.io.Serializable;

final class Ints$IntConverter extends eyd3OXAZgV implements Serializable {
    static final Ints$IntConverter INSTANCE = new Ints$IntConverter();
    private static final long serialVersionUID = 1;

    private Ints$IntConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public Integer doForward(String str) {
        return Integer.decode(str);
    }

    public String toString() {
        return "Ints.stringConverter()";
    }

    public String doBackward(Integer num) {
        return num.toString();
    }
}
