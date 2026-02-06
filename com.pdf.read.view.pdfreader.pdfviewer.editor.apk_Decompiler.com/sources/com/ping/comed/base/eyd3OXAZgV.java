package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OyIbF7L6XB;

public abstract class eyd3OXAZgV implements OooO0OO {
    private final boolean handleNullAutomatically = true;
    private transient eyd3OXAZgV reverse;

    public static <A, B> eyd3OXAZgV from(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
        return new Converter$FunctionBasedConverter(oooO0OO, oooO0OO2, (OyIbF7L6XB) null);
    }

    public static <T> eyd3OXAZgV identity() {
        return Converter$IdentityConverter.INSTANCE;
    }

    public <C> eyd3OXAZgV andThen(eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.getClass();
        return new Converter$ConverterComposition(this, eyd3oxazgv);
    }

    @Deprecated
    public final Object apply(Object obj) {
        return convert(obj);
    }

    public final Object convert(Object obj) {
        return correctedDoForward(obj);
    }

    public Iterable<Object> convertAll(Iterable<Object> iterable) {
        C6887OooO0oo.OooOOO(iterable, "fromIterable");
        return new OyIbF7L6XB(this, iterable);
    }

    public Object correctedDoBackward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doBackward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object doBackward = doBackward(obj);
        doBackward.getClass();
        return doBackward;
    }

    public Object correctedDoForward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doForward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object doForward = doForward(obj);
        doForward.getClass();
        return doForward;
    }

    public abstract Object doBackward(Object obj);

    public abstract Object doForward(Object obj);

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public eyd3OXAZgV reverse() {
        eyd3OXAZgV eyd3oxazgv = this.reverse;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        Converter$ReverseConverter converter$ReverseConverter = new Converter$ReverseConverter(this);
        this.reverse = converter$ReverseConverter;
        return converter$ReverseConverter;
    }
}
