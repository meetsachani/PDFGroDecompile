package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.io.Serializable;
import java.lang.Enum;

final class Enums$StringConverter<T extends Enum<T>> extends eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class<T> enumClass;

    public Enums$StringConverter(Class<T> cls) {
        cls.getClass();
        this.enumClass = cls;
    }

    public T doForward(String str) {
        return Enum.valueOf(this.enumClass, str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Enums$StringConverter) {
            return this.enumClass.equals(((Enums$StringConverter) obj).enumClass);
        }
        return false;
    }

    public int hashCode() {
        return this.enumClass.hashCode();
    }

    public String toString() {
        return "Enums.stringConverter(" + this.enumClass.getName() + ".class)";
    }

    public String doBackward(T t) {
        return t.name();
    }
}
