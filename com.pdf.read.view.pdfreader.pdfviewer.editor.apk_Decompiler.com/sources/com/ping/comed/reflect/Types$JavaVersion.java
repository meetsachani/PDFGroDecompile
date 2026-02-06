package com.ping.comed.reflect;

import com.ping.comed.collect.ImmutableList;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import oOOO0O0O.oOo00Oo0.C9806Ooooo0o;

enum Types$JavaVersion {
    JAVA6 {
        public GenericArrayType newArrayType(Type type) {
            return new Types$GenericArrayTypeImpl(type);
        }

        public Type usedInGenericType(Type type) {
            type.getClass();
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new Types$GenericArrayTypeImpl(cls.getComponentType()) : type;
        }
    },
    JAVA7 {
        public Type newArrayType(Type type) {
            if (!(type instanceof Class)) {
                return new Types$GenericArrayTypeImpl(type);
            }
            int i = eyd3OXAZgV.HISPj7KHQ7;
            return Array.newInstance((Class) type, 0).getClass();
        }

        public Type usedInGenericType(Type type) {
            type.getClass();
            return type;
        }
    };
    
    static final Types$JavaVersion CURRENT = null;

    public abstract Type newArrayType(Type type);

    public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
        C9806Ooooo0o builder = ImmutableList.builder();
        for (Type usedInGenericType : typeArr) {
            builder.OooOo00(usedInGenericType(usedInGenericType));
        }
        return builder.OooOo0();
    }

    public abstract Type usedInGenericType(Type type);
}
