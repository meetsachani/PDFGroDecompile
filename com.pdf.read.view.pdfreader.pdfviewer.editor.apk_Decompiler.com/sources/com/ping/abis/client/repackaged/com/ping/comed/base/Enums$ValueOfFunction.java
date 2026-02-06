package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;
import java.lang.Enum;
import oOOO0O0O.oO00O0oo.C7277DxDJysLV5r;

final class Enums$ValueOfFunction<T extends Enum<T>> implements C7277DxDJysLV5r, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<T> enumClass;

    private Enums$ValueOfFunction(Class<T> cls) {
        cls.getClass();
        this.enumClass = cls;
    }

    public T apply(String str) {
        try {
            return Enum.valueOf(this.enumClass, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof Enums$ValueOfFunction) && this.enumClass.equals(((Enums$ValueOfFunction) obj).enumClass);
    }

    public int hashCode() {
        return this.enumClass.hashCode();
    }

    public String toString() {
        return "Enums.valueOf(" + this.enumClass + ")";
    }
}
