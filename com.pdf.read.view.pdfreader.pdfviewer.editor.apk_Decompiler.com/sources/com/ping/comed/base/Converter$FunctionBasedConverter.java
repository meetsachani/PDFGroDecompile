package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OyIbF7L6XB;

final class Converter$FunctionBasedConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private final OooO0OO backwardFunction;
    private final OooO0OO forwardFunction;

    private Converter$FunctionBasedConverter(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
        oooO0OO.getClass();
        this.forwardFunction = oooO0OO;
        oooO0OO2.getClass();
        this.backwardFunction = oooO0OO2;
    }

    public A doBackward(B b2) {
        return this.backwardFunction.apply(b2);
    }

    public B doForward(A a) {
        return this.forwardFunction.apply(a);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Converter$FunctionBasedConverter) {
            Converter$FunctionBasedConverter converter$FunctionBasedConverter = (Converter$FunctionBasedConverter) obj;
            return this.forwardFunction.equals(converter$FunctionBasedConverter.forwardFunction) && this.backwardFunction.equals(converter$FunctionBasedConverter.backwardFunction);
        }
    }

    public int hashCode() {
        return this.backwardFunction.hashCode() + (this.forwardFunction.hashCode() * 31);
    }

    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }

    public /* synthetic */ Converter$FunctionBasedConverter(OooO0OO oooO0OO, OooO0OO oooO0OO2, OyIbF7L6XB oyIbF7L6XB) {
        this(oooO0OO, oooO0OO2);
    }
}
