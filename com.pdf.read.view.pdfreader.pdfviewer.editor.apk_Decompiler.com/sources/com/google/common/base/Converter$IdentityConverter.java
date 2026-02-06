package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class Converter$IdentityConverter<T> extends eyd3OXAZgV implements Serializable {
    static final eyd3OXAZgV INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public <S> eyd3OXAZgV doAndThen(eyd3OXAZgV eyd3oxazgv) {
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "otherConverter");
        return eyd3oxazgv;
    }

    public T doBackward(T t) {
        return t;
    }

    public T doForward(T t) {
        return t;
    }

    public Converter$IdentityConverter<T> reverse() {
        return this;
    }

    public String toString() {
        return "Converter.identity()";
    }
}
