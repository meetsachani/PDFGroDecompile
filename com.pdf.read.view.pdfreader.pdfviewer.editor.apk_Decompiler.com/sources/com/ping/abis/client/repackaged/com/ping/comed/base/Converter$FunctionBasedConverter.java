package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00O0oo.C7277DxDJysLV5r;
import oOOO0O0O.oO00O0oo.C7280Wja3o2vx62;

final class Converter$FunctionBasedConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private final C7277DxDJysLV5r backwardFunction;
    private final C7277DxDJysLV5r forwardFunction;

    private Converter$FunctionBasedConverter(C7277DxDJysLV5r dxDJysLV5r, C7277DxDJysLV5r dxDJysLV5r2) {
        dxDJysLV5r.getClass();
        this.forwardFunction = dxDJysLV5r;
        dxDJysLV5r2.getClass();
        this.backwardFunction = dxDJysLV5r2;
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

    public /* synthetic */ Converter$FunctionBasedConverter(C7277DxDJysLV5r dxDJysLV5r, C7277DxDJysLV5r dxDJysLV5r2, C7280Wja3o2vx62 wja3o2vx62) {
        this(dxDJysLV5r, dxDJysLV5r2);
    }
}
