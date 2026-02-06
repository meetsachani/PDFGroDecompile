package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;

final class Converter$ConverterComposition<A, B, C> extends eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    final eyd3OXAZgV first;
    final eyd3OXAZgV second;

    public Converter$ConverterComposition(eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        this.first = eyd3oxazgv;
        this.second = eyd3oxazgv2;
    }

    public A correctedDoBackward(C c) {
        return this.first.correctedDoBackward(this.second.correctedDoBackward(c));
    }

    public C correctedDoForward(A a) {
        return this.second.correctedDoForward(this.first.correctedDoForward(a));
    }

    public A doBackward(C c) {
        throw new AssertionError();
    }

    public C doForward(A a) {
        throw new AssertionError();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Converter$ConverterComposition) {
            Converter$ConverterComposition converter$ConverterComposition = (Converter$ConverterComposition) obj;
            return this.first.equals(converter$ConverterComposition.first) && this.second.equals(converter$ConverterComposition.second);
        }
    }

    public int hashCode() {
        return this.second.hashCode() + (this.first.hashCode() * 31);
    }

    public String toString() {
        return this.first + ".andThen(" + this.second + ")";
    }
}
