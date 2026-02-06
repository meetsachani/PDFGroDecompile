package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import oOOO0O0O.o0Ooo.o00O0O;

enum Types$JavaVersion {
    JAVA6 {
        public Type usedInGenericType(Type type) {
            type.getClass();
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new Types$GenericArrayTypeImpl(cls.getComponentType()) : type;
        }

        public GenericArrayType newArrayType(Type type) {
            return new Types$GenericArrayTypeImpl(type);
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
    },
    JAVA8 {
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA7.newArrayType(type);
        }

        public String typeName(Type type) {
            try {
                return (String) Type.class.getMethod("getTypeName", (Class[]) null).invoke(type, (Object[]) null);
            } catch (NoSuchMethodException unused) {
                throw new AssertionError("Type.getTypeName should be available in Java 8");
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            }
        }

        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA7.usedInGenericType(type);
        }
    },
    JAVA9 {
        public boolean jdkTypeDuplicatesOwnerName() {
            return false;
        }

        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA8.newArrayType(type);
        }

        public String typeName(Type type) {
            return Types$JavaVersion.JAVA8.typeName(type);
        }

        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA8.usedInGenericType(type);
        }
    };
    
    static final Types$JavaVersion CURRENT = null;

    public boolean jdkTypeDuplicatesOwnerName() {
        return true;
    }

    public abstract Type newArrayType(Type type);

    public String typeName(Type type) {
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
        o00O0O builder = ImmutableList.builder();
        for (Type usedInGenericType : typeArr) {
            builder.Ooooo0o(usedInGenericType(usedInGenericType));
        }
        return builder.OoooooO();
    }

    public abstract Type usedInGenericType(Type type);
}
