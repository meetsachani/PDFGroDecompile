package com.ping.comed.reflect;

import java.lang.reflect.ParameterizedType;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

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
        Class<C9591OooOO0o> cls = C9591OooOO0o.class;
        ParameterizedType parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
        for (Types$ClassOwnership types$ClassOwnership : values()) {
            if (types$ClassOwnership.getOwnerType(cls) == parameterizedType.getOwnerType()) {
                return types$ClassOwnership;
            }
        }
        throw new AssertionError();
    }

    public abstract Class<?> getOwnerType(Class<?> cls);
}
