package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class Converter$IdentityConverter<T> extends eyd3OXAZgV implements Serializable {
    static final Converter$IdentityConverter INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public <S> eyd3OXAZgV andThen(eyd3OXAZgV eyd3oxazgv) {
        C8368OooOo0o.OooOOo(eyd3oxazgv, "otherConverter");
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
