package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;

final class Converter$IdentityConverter<T> extends eyd3OXAZgV implements Serializable {
    static final Converter$IdentityConverter INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public <S> eyd3OXAZgV andThen(eyd3OXAZgV eyd3oxazgv) {
        C6887OooO0oo.OooOOO(eyd3oxazgv, "otherConverter");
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
