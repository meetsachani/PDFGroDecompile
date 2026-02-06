package oOOO0O0O.o0OoooOo;

import com.google.common.collect.ImmutableMap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0OoooOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5489BsUTWEAMAI extends C5502OooOO0O {
    private final Map<C5511SJowARcXwM, Type> mappings = new HashMap();

    public static ImmutableMap cWbN6pumKk(Type type) {
        type.getClass();
        C5489BsUTWEAMAI bsUTWEAMAI = new C5489BsUTWEAMAI();
        bsUTWEAMAI.HISPj7KHQ7(type);
        return ImmutableMap.copyOf(bsUTWEAMAI.mappings);
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        HISPj7KHQ7(typeVariable.getBounds());
    }

    public final void DxDJysLV5r(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        C5505OooOOO0.OoooOo0(typeParameters.length == actualTypeArguments.length);
        for (int i = 0; i < typeParameters.length; i++) {
            C5511SJowARcXwM sJowARcXwM = new C5511SJowARcXwM(typeParameters[i]);
            Type type = actualTypeArguments[i];
            if (!this.mappings.containsKey(sJowARcXwM)) {
                Type type2 = type;
                while (true) {
                    if (type2 == null) {
                        this.mappings.put(sJowARcXwM, type);
                        break;
                    }
                    boolean z = type2 instanceof TypeVariable;
                    C5511SJowARcXwM sJowARcXwM2 = null;
                    if (z ? sJowARcXwM.HISPj7KHQ7((TypeVariable) type2) : false) {
                        while (type != null) {
                            type = this.mappings.remove(type instanceof TypeVariable ? new C5511SJowARcXwM((TypeVariable) type) : null);
                        }
                    } else {
                        Map<C5511SJowARcXwM, Type> map = this.mappings;
                        if (z) {
                            sJowARcXwM2 = new C5511SJowARcXwM((TypeVariable) type2);
                        }
                        type2 = map.get(sJowARcXwM2);
                    }
                }
            }
        }
        HISPj7KHQ7(cls);
        HISPj7KHQ7(parameterizedType.getOwnerType());
    }

    public final void R7N8DF4OVS(WildcardType wildcardType) {
        HISPj7KHQ7(wildcardType.getUpperBounds());
    }

    public final void Wja3o2vx62(Class cls) {
        HISPj7KHQ7(cls.getGenericSuperclass());
        HISPj7KHQ7(cls.getGenericInterfaces());
    }
}
