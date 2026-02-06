package com.google.common.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Ooo0oO.C5363OooO;
import oOOO0O0O.o0Ooo0oO.C5372OooOO0;
import oOOO0O0O.o0OoooOo.C5503OooOO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0OoooOo.C5507OooOOOo;
import oOOO0O0O.o0OoooOo.C5508OooOOo0;

public abstract class eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C5372OooOO0 COMMA_JOINER;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        C5372OooOO0 oooOO0 = new C5372OooOO0(", ");
        COMMA_JOINER = new C5363OooO(oooOO0, oooOO0);
    }

    public static Type BsUTWEAMAI(Type type) {
        if (!(type instanceof WildcardType)) {
            return Types$JavaVersion.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        C5505OooOOO0.Oooo0oO(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return new Types$WildcardTypeImpl(new Type[]{BsUTWEAMAI(lowerBounds[0])}, new Type[]{Object.class});
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        C5505OooOOO0.Oooo0oO(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return new Types$WildcardTypeImpl(new Type[0], new Type[]{BsUTWEAMAI(upperBounds[0])});
    }

    public static Type DxDJysLV5r(Type type) {
        type.getClass();
        AtomicReference atomicReference = new AtomicReference();
        new C5503OooOO0o(atomicReference).HISPj7KHQ7(type);
        return (Type) atomicReference.get();
    }

    public static Type HISPj7KHQ7(Type[] typeArr) {
        for (Type DxDJysLV5r : typeArr) {
            Type DxDJysLV5r2 = DxDJysLV5r(DxDJysLV5r);
            if (DxDJysLV5r2 != null) {
                if (DxDJysLV5r2 instanceof Class) {
                    Class cls = (Class) DxDJysLV5r2;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return new Types$WildcardTypeImpl(new Type[0], new Type[]{DxDJysLV5r2});
            }
        }
        return null;
    }

    public static TypeVariable R7N8DF4OVS(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        C5508OooOOo0 oooOOo0 = new C5508OooOOo0(new C5507OooOOOo(genericDeclaration, str, typeArr));
        Class<TypeVariable> cls = TypeVariable.class;
        C5505OooOOO0.Oooo0o0(cls, "%s is not an interface", cls.isInterface());
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, oooOOo0));
    }

    public static void Wja3o2vx62(Type[] typeArr, String str) {
        for (Class cls : typeArr) {
            if (cls instanceof Class) {
                Class cls2 = cls;
                C5505OooOOO0.OoooO00(!cls2.isPrimitive(), "Primitive type '%s' used as %s", cls2, str);
            }
        }
    }

    public static ParameterizedType cWbN6pumKk(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return new Types$ParameterizedTypeImpl(Types$ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
        }
        typeArr.getClass();
        C5505OooOOO0.Oooo0o0(cls, "Owner type for unenclosed %s", cls.getEnclosingClass() != null);
        return new Types$ParameterizedTypeImpl(type, cls, typeArr);
    }
}
