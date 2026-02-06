package com.ping.comed.reflect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.ImmutableList;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import oOOO0O0O.oO00OOO.C7290OooO0oO;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.o00Ooo;

final class Types$ParameterizedTypeImpl implements Serializable, ParameterizedType {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> argumentsList;
    private final Type ownerType;
    private final Class<?> rawType;

    public Types$ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
        cls.getClass();
        C6887OooO0oo.OooO(typeArr.length == cls.getTypeParameters().length);
        eyd3OXAZgV.Wja3o2vx62(typeArr, "type parameter");
        this.ownerType = type;
        this.rawType = cls;
        this.argumentsList = Types$JavaVersion.CURRENT.usedInGenericType(typeArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return getRawType().equals(parameterizedType.getRawType()) && C9591OooOO0o.OooO0oo(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    public Type[] getActualTypeArguments() {
        ImmutableList<Type> immutableList = this.argumentsList;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
    }

    public Type getOwnerType() {
        return this.ownerType;
    }

    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        Type type = this.ownerType;
        return ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Type type = this.ownerType;
        if (type != null) {
            sb.append(eyd3OXAZgV.OyIbF7L6XB(type));
            sb.append('.');
        }
        sb.append(this.rawType.getName());
        sb.append('<');
        C7290OooO0oO DxDJysLV5r = eyd3OXAZgV.COMMA_JOINER;
        ImmutableList<Type> immutableList = this.argumentsList;
        OooO0OO eyd3OXAZgV = eyd3OXAZgV.TYPE_TO_STRING;
        immutableList.getClass();
        eyd3OXAZgV.getClass();
        sb.append(DxDJysLV5r.eyd3OXAZgV(new o00Ooo(immutableList, eyd3OXAZgV, 1)));
        sb.append('>');
        return sb.toString();
    }
}
