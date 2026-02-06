package com.ping.comed.reflect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.C7290OooO0oO;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oOOoOoOO.C9584OooO0Oo;
import oOOO0O0O.oOOoOoOO.C9594OooOOOO;

public abstract class eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C7290OooO0oO COMMA_JOINER;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final OooO0OO TYPE_TO_STRING = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOO.OooO0OO, java.lang.Object] */
    static {
        C7290OooO0oO oooO0oO = new C7290OooO0oO(", ");
        COMMA_JOINER = new C7289OooO0o0(oooO0oO, oooO0oO);
    }

    public static Type BsUTWEAMAI(Type type) {
        type.getClass();
        AtomicReference atomicReference = new AtomicReference();
        new C9584OooO0Oo(atomicReference, 2).HISPj7KHQ7(type);
        return (Type) atomicReference.get();
    }

    public static Type HISPj7KHQ7(Type[] typeArr) {
        for (Type BsUTWEAMAI : typeArr) {
            Type BsUTWEAMAI2 = BsUTWEAMAI(BsUTWEAMAI);
            if (BsUTWEAMAI2 != null) {
                if (BsUTWEAMAI2 instanceof Class) {
                    Class cls = (Class) BsUTWEAMAI2;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return new Types$WildcardTypeImpl(new Type[0], new Type[]{BsUTWEAMAI2});
            }
        }
        return null;
    }

    public static String OyIbF7L6XB(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Type R7N8DF4OVS(Type type) {
        if (!(type instanceof WildcardType)) {
            return Types$JavaVersion.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        C6887OooO0oo.OooOO0(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return new Types$WildcardTypeImpl(new Type[]{R7N8DF4OVS(lowerBounds[0])}, new Type[]{Object.class});
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        C6887OooO0oo.OooOO0(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return new Types$WildcardTypeImpl(new Type[0], new Type[]{R7N8DF4OVS(upperBounds[0])});
    }

    public static ParameterizedType SJowARcXwM(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return new Types$ParameterizedTypeImpl(Types$ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
        }
        typeArr.getClass();
        C6887OooO0oo.OooOO0O(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new Types$ParameterizedTypeImpl(type, cls, typeArr);
    }

    public static void Wja3o2vx62(Type[] typeArr, String str) {
        for (Class cls : typeArr) {
            if (cls instanceof Class) {
                Class cls2 = cls;
                C6887OooO0oo.OooOO0O(!cls2.isPrimitive(), "Primitive type '%s' used as %s", cls2, str);
            }
        }
    }

    public static C9594OooOOOO cWbN6pumKk(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return new C9594OooOOOO(genericDeclaration, str, typeArr);
    }
}
