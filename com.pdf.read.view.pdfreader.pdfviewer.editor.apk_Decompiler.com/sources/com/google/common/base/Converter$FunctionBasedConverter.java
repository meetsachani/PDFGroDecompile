package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5367OooO0Oo;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

final class Converter$FunctionBasedConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private final C5368OooO0o backwardFunction;
    private final C5368OooO0o forwardFunction;

    public /* synthetic */ Converter$FunctionBasedConverter(C5368OooO0o oooO0o, C5368OooO0o oooO0o2, C5367OooO0Oo oooO0Oo) {
        this(oooO0o, oooO0o2);
    }

    public A doBackward(B b2) {
        return this.backwardFunction.apply(b2);
    }

    public B doForward(A a) {
        return this.forwardFunction.apply(a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Converter$FunctionBasedConverter)) {
            return false;
        }
        Converter$FunctionBasedConverter converter$FunctionBasedConverter = (Converter$FunctionBasedConverter) obj;
        return this.forwardFunction.equals(converter$FunctionBasedConverter.forwardFunction) && this.backwardFunction.equals(converter$FunctionBasedConverter.backwardFunction);
    }

    public int hashCode() {
        return this.backwardFunction.hashCode() + (this.forwardFunction.hashCode() * 31);
    }

    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }

    private Converter$FunctionBasedConverter(C5368OooO0o oooO0o, C5368OooO0o oooO0o2) {
        oooO0o.getClass();
        this.forwardFunction = oooO0o;
        oooO0o2.getClass();
        this.backwardFunction = oooO0o2;
    }
}
