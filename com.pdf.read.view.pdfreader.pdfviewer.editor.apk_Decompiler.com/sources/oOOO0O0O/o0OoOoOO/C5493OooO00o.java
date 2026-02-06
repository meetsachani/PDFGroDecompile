package oOOO0O0O.o0OoooOo;

import com.google.common.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Ooo0oO.C5372OooOO0;

/* renamed from: oOOO0O0O.o0OoooOo.OooO00o  reason: case insensitive filesystem */
public class C5493OooO00o {
    public static final C5493OooO00o HISPj7KHQ7 = new C5493OooO00o(new AtomicInteger());
    private final AtomicInteger id;

    public C5493OooO00o(AtomicInteger atomicInteger) {
        this.id = atomicInteger;
    }

    public final Type HISPj7KHQ7(Type type) {
        type.getClass();
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return type;
        }
        if (type instanceof GenericArrayType) {
            return eyd3OXAZgV.BsUTWEAMAI(new C5493OooO00o(this.id).HISPj7KHQ7(((GenericArrayType) type).getGenericComponentType()));
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                actualTypeArguments[i] = new C5509OyIbF7L6XB(this.id, typeParameters[i]).HISPj7KHQ7(actualTypeArguments[i]);
            }
            C5493OooO00o oooO00o = new C5493OooO00o(this.id);
            Type ownerType = parameterizedType.getOwnerType();
            return eyd3OXAZgV.cWbN6pumKk(ownerType == null ? null : oooO00o.HISPj7KHQ7(ownerType), cls, actualTypeArguments);
        } else if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            return wildcardType.getLowerBounds().length == 0 ? Wja3o2vx62(wildcardType.getUpperBounds()) : type;
        } else {
            throw new AssertionError("must have been one of the known types");
        }
    }

    public TypeVariable Wja3o2vx62(Type[] typeArr) {
        return eyd3OXAZgV.R7N8DF4OVS(C5493OooO00o.class, "capture#" + this.id.incrementAndGet() + "-of ? extends " + C5372OooOO0.eyd3OXAZgV('&').Wja3o2vx62(Arrays.asList(typeArr)), typeArr);
    }
}
