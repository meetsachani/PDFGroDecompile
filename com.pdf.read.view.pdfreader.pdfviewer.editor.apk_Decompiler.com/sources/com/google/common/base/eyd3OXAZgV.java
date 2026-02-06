package com.google.common.base;

import com.google.j2objc.annotations.RetainedWith;
import oOOO0O0O.o0Ooo0oO.C5367OooO0Oo;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class eyd3OXAZgV implements C5368OooO0o {
    private final boolean handleNullAutomatically = true;
    @RetainedWith
    private transient eyd3OXAZgV reverse;

    public static <A, B> eyd3OXAZgV from(C5368OooO0o oooO0o, C5368OooO0o oooO0o2) {
        return new Converter$FunctionBasedConverter(oooO0o, oooO0o2, (C5367OooO0Oo) null);
    }

    public static <T> eyd3OXAZgV identity() {
        return (Converter$IdentityConverter) Converter$IdentityConverter.INSTANCE;
    }

    public final <C> eyd3OXAZgV andThen(eyd3OXAZgV eyd3oxazgv) {
        return doAndThen(eyd3oxazgv);
    }

    @Deprecated
    public final Object apply(Object obj) {
        return convert(obj);
    }

    public final Object convert(Object obj) {
        return correctedDoForward(obj);
    }

    public Iterable<Object> convertAll(Iterable<Object> iterable) {
        C5505OooOOO0.OoooO0O(iterable, "fromIterable");
        return new C5367OooO0Oo(this, iterable);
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

    public <C> eyd3OXAZgV doAndThen(eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.getClass();
        return new Converter$ConverterComposition(this, eyd3oxazgv);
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
