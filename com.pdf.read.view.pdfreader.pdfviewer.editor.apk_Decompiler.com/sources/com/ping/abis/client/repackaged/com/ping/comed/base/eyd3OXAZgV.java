package com.ping.abis.client.repackaged.com.ping.comed.base;

import oOOO0O0O.oO00O0oo.C7277DxDJysLV5r;
import oOOO0O0O.oO00O0oo.C7280Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public abstract class eyd3OXAZgV implements C7277DxDJysLV5r {
    private final boolean handleNullAutomatically = true;
    private transient eyd3OXAZgV reverse;

    public static <A, B> eyd3OXAZgV from(C7277DxDJysLV5r dxDJysLV5r, C7277DxDJysLV5r dxDJysLV5r2) {
        return new Converter$FunctionBasedConverter(dxDJysLV5r, dxDJysLV5r2, (C7280Wja3o2vx62) null);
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
        C8368OooOo0o.OooOOo(iterable, "fromIterable");
        return new C7280Wja3o2vx62(this, iterable);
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
