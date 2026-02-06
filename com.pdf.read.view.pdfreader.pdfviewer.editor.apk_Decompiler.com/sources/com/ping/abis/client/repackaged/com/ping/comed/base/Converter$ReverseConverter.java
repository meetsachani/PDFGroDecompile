package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;

final class Converter$ReverseConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    final eyd3OXAZgV original;

    public Converter$ReverseConverter(eyd3OXAZgV eyd3oxazgv) {
        this.original = eyd3oxazgv;
    }

    public B correctedDoBackward(A a) {
        return this.original.correctedDoForward(a);
    }

    public A correctedDoForward(B b2) {
        return this.original.correctedDoBackward(b2);
    }

    public B doBackward(A a) {
        throw new AssertionError();
    }

    public A doForward(B b2) {
        throw new AssertionError();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Converter$ReverseConverter) {
            return this.original.equals(((Converter$ReverseConverter) obj).original);
        }
        return false;
    }

    public int hashCode() {
        return this.original.hashCode();
    }

    public eyd3OXAZgV reverse() {
        return this.original;
    }

    public String toString() {
        return this.original + ".reverse()";
    }
}
