package com.ping.comed.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;

class Suppliers$SupplierComposition<F, T> implements OooOOOO, Serializable {
    private static final long serialVersionUID = 0;
    final OooO0OO function;
    final OooOOOO supplier;

    public Suppliers$SupplierComposition(OooO0OO oooO0OO, OooOOOO oooOOOO) {
        this.function = oooO0OO;
        this.supplier = oooOOOO;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierComposition) {
            Suppliers$SupplierComposition suppliers$SupplierComposition = (Suppliers$SupplierComposition) obj;
            return this.function.equals(suppliers$SupplierComposition.function) && this.supplier.equals(suppliers$SupplierComposition.supplier);
        }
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
