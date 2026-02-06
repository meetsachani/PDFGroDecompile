package com.ping.comed.reflect;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import okhttp3.HttpUrl;

final class Types$GenericArrayTypeImpl implements Serializable, GenericArrayType {
    private static final long serialVersionUID = 0;
    private final Type componentType;

    public Types$GenericArrayTypeImpl(Type type) {
        this.componentType = Types$JavaVersion.CURRENT.usedInGenericType(type);
    }

    public boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return C9591OooOO0o.OooO0oo(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    public Type getGenericComponentType() {
        return this.componentType;
    }

    public int hashCode() {
        return this.componentType.hashCode();
    }

    public String toString() {
        return eyd3OXAZgV.OyIbF7L6XB(this.componentType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }
}
