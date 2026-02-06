package com.ping.comed.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;
import oOOO0O0O.oOOoOoOO.C9577BsUTWEAMAI;
import oOOO0O0O.oOOoOoOO.C9597SJowARcXwM;
import oOOO0O0O.oOOoOoOO.C9599cWbN6pumKk;

public final class HISPj7KHQ7 {
    private final C9597SJowARcXwM typeTable;

    public HISPj7KHQ7() {
        this.typeTable = new C9597SJowARcXwM();
    }

    public static Object HISPj7KHQ7(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(obj + " is not a " + cls.getSimpleName());
        }
    }

    public static void Wja3o2vx62(Type type, Type type2, Map map) {
        if (!type.equals(type2)) {
            new C9577BsUTWEAMAI(map, type2).HISPj7KHQ7(type);
        }
    }

    public final HISPj7KHQ7 BsUTWEAMAI(Map map) {
        return new HISPj7KHQ7(this.typeTable.Wja3o2vx62(map));
    }

    public final Type[] DxDJysLV5r(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = eyd3OXAZgV(typeArr[i]);
        }
        return typeArr2;
    }

    public final Type eyd3OXAZgV(Type type) {
        type.getClass();
        if (type instanceof TypeVariable) {
            C9597SJowARcXwM sJowARcXwM = this.typeTable;
            TypeVariable typeVariable = (TypeVariable) type;
            sJowARcXwM.getClass();
            return sJowARcXwM.HISPj7KHQ7(typeVariable, new C9599cWbN6pumKk(typeVariable, sJowARcXwM));
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            return eyd3OXAZgV.SJowARcXwM(ownerType == null ? null : eyd3OXAZgV(ownerType), (Class) eyd3OXAZgV(parameterizedType.getRawType()), DxDJysLV5r(parameterizedType.getActualTypeArguments()));
        } else if (type instanceof GenericArrayType) {
            return eyd3OXAZgV.R7N8DF4OVS(eyd3OXAZgV(((GenericArrayType) type).getGenericComponentType()));
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new Types$WildcardTypeImpl(DxDJysLV5r(wildcardType.getLowerBounds()), DxDJysLV5r(wildcardType.getUpperBounds()));
        }
    }

    public HISPj7KHQ7(C9597SJowARcXwM sJowARcXwM) {
        this.typeTable = sJowARcXwM;
    }
}
