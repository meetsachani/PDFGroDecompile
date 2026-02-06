package com.google.common.reflect;

import java.lang.reflect.ParameterizedType;
import java.util.Objects;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

enum Types$ClassOwnership {
    OWNED_BY_ENCLOSING_CLASS {
        public Class<?> getOwnerType(Class<?> cls) {
            return cls.getEnclosingClass();
        }
    },
    LOCAL_CLASS_HAS_NO_OWNER {
        public Class<?> getOwnerType(Class<?> cls) {
            if (cls.isLocalClass()) {
                return null;
            }
            return cls.getEnclosingClass();
        }
    };
    
    static final Types$ClassOwnership JVM_BEHAVIOR = null;

    static {
        JVM_BEHAVIOR = detectJvmBehavior();
    }

    private static Types$ClassOwnership detectJvmBehavior() {
        Class<C5505OooOOO0> cls = C5505OooOOO0.class;
        ParameterizedType parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
        Objects.requireNonNull(parameterizedType);
        ParameterizedType parameterizedType2 = parameterizedType;
        for (Types$ClassOwnership types$ClassOwnership : values()) {
            if (types$ClassOwnership.getOwnerType(cls) == parameterizedType2.getOwnerType()) {
                return types$ClassOwnership;
            }
        }
        throw new AssertionError();
    }

    public abstract Class<?> getOwnerType(Class<?> cls);
}
