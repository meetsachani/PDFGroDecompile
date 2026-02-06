package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Functions$SupplierFunction<F, T> implements C5368OooO0o, Serializable {
    private static final long serialVersionUID = 0;
    private final C5382OooOo supplier;

    public T apply(F f) {
        return this.supplier.get();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        return "Functions.forSupplier(" + this.supplier + ")";
    }

    private Functions$SupplierFunction(C5382OooOo oooOo) {
        oooOo.getClass();
        this.supplier = oooOo;
    }
}
