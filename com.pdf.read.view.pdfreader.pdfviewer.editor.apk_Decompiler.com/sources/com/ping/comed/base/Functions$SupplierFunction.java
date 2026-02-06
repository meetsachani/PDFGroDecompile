package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;

class Functions$SupplierFunction<T> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    private final OooOOOO supplier;

    private Functions$SupplierFunction(OooOOOO oooOOOO) {
        oooOOOO.getClass();
        this.supplier = oooOOOO;
    }

    public T apply(Object obj) {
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
        return "forSupplier(" + this.supplier + ")";
    }
}
