package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;
import oOOO0O0O.o0OoooOo.C5490DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5510R7N8DF4OVS;
import oOOO0O0O.o0OoooOo.C5513cWbN6pumKk;

public final class HISPj7KHQ7 {
    private final C5513cWbN6pumKk typeTable;

    public HISPj7KHQ7() {
        this.typeTable = new C5513cWbN6pumKk();
    }

    public static void HISPj7KHQ7(Type type, Type type2, Map map) {
        if (!type.equals(type2)) {
            new C5490DxDJysLV5r(map, type2).HISPj7KHQ7(type);
        }
    }

    public final HISPj7KHQ7 DxDJysLV5r(Map map) {
        return new HISPj7KHQ7(this.typeTable.Wja3o2vx62(map));
    }

    public final Type Wja3o2vx62(Type type) {
        type.getClass();
        if (type instanceof TypeVariable) {
            C5513cWbN6pumKk cwbn6pumkk = this.typeTable;
            TypeVariable typeVariable = (TypeVariable) type;
            cwbn6pumkk.getClass();
            return cwbn6pumkk.HISPj7KHQ7(typeVariable, new C5510R7N8DF4OVS(typeVariable, cwbn6pumkk));
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            return eyd3OXAZgV.cWbN6pumKk(ownerType == null ? null : Wja3o2vx62(ownerType), (Class) Wja3o2vx62(parameterizedType.getRawType()), eyd3OXAZgV(parameterizedType.getActualTypeArguments()));
        } else if (type instanceof GenericArrayType) {
            return eyd3OXAZgV.BsUTWEAMAI(Wja3o2vx62(((GenericArrayType) type).getGenericComponentType()));
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new Types$WildcardTypeImpl(eyd3OXAZgV(wildcardType.getLowerBounds()), eyd3OXAZgV(wildcardType.getUpperBounds()));
        }
    }

    public final Type[] eyd3OXAZgV(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = Wja3o2vx62(typeArr[i]);
        }
        return typeArr2;
    }

    public HISPj7KHQ7(C5513cWbN6pumKk cwbn6pumkk) {
        this.typeTable = cwbn6pumkk;
    }
}
