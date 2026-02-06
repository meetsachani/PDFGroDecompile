package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Suppliers$SupplierComposition<F, T> implements C5382OooOo, Serializable {
    private static final long serialVersionUID = 0;
    final C5368OooO0o function;
    final C5382OooOo supplier;

    public Suppliers$SupplierComposition(C5368OooO0o oooO0o, C5382OooOo oooOo) {
        oooO0o.getClass();
        this.function = oooO0o;
        oooOo.getClass();
        this.supplier = oooOo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Suppliers$SupplierComposition)) {
            return false;
        }
        Suppliers$SupplierComposition suppliers$SupplierComposition = (Suppliers$SupplierComposition) obj;
        return this.function.equals(suppliers$SupplierComposition.function) && this.supplier.equals(suppliers$SupplierComposition.supplier);
    }

    public T get() {
        return this.function.apply(this.supplier.get());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.supplier});
    }

    public String toString() {
        return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
    }
}
