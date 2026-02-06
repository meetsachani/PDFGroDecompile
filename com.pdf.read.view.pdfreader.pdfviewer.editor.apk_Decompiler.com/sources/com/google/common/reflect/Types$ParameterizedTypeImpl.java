package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.o0OO00O;
import oOOO0O0O.o0Ooo0oO.C5372OooOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class Types$ParameterizedTypeImpl implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> argumentsList;
    private final Type ownerType;
    private final Class<?> rawType;

    public Types$ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
        cls.getClass();
        C5505OooOOO0.Oooo0o(typeArr.length == cls.getTypeParameters().length);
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
        return getRawType().equals(parameterizedType.getRawType()) && C4651Wja3o2vx62.OooOo00(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    public Type[] getActualTypeArguments() {
        ImmutableList<Type> immutableList = this.argumentsList;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[0]);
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
        if (this.ownerType != null) {
            Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
            if (types$JavaVersion.jdkTypeDuplicatesOwnerName()) {
                sb.append(types$JavaVersion.typeName(this.ownerType));
                sb.append('.');
            }
        }
        sb.append(this.rawType.getName());
        sb.append('<');
        C5372OooOO0 eyd3OXAZgV = eyd3OXAZgV.COMMA_JOINER;
        ImmutableList<Type> immutableList = this.argumentsList;
        Types$JavaVersion types$JavaVersion2 = Types$JavaVersion.CURRENT;
        Objects.requireNonNull(types$JavaVersion2);
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(types$JavaVersion2);
        immutableList.getClass();
        sb.append(eyd3OXAZgV.Wja3o2vx62(new o0OO00O(immutableList, wja3o2vx62, 1)));
        sb.append('>');
        return sb.toString();
    }
}
