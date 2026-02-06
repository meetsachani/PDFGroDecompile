package oOOO0O0O.oOOoOoOO;

import com.ping.comed.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO00OOO.C7290OooO0oO;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO00o  reason: case insensitive filesystem */
public final class C9581OooO00o {
    private final AtomicInteger id = new AtomicInteger();

    public final Type HISPj7KHQ7(Type type) {
        type.getClass();
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return type;
        }
        if (type instanceof GenericArrayType) {
            return eyd3OXAZgV.R7N8DF4OVS(HISPj7KHQ7(((GenericArrayType) type).getGenericComponentType()));
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            Type HISPj7KHQ7 = ownerType == null ? null : HISPj7KHQ7(ownerType);
            Class cls = (Class) parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] typeArr = new Type[actualTypeArguments.length];
            for (int i = 0; i < actualTypeArguments.length; i++) {
                typeArr[i] = HISPj7KHQ7(actualTypeArguments[i]);
            }
            return eyd3OXAZgV.SJowARcXwM(HISPj7KHQ7, cls, typeArr);
        } else if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return type;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            return eyd3OXAZgV.cWbN6pumKk(C9581OooO00o.class, "capture#" + this.id.incrementAndGet() + "-of ? extends " + new C7290OooO0oO(String.valueOf('&')).eyd3OXAZgV(Arrays.asList(upperBounds)), wildcardType.getUpperBounds());
        } else {
            throw new AssertionError("must have been one of the known types");
        }
    }
}
