package oOOO0O0O.o0OoooOo;

import com.google.common.reflect.HISPj7KHQ7;
import com.google.common.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;

/* renamed from: oOOO0O0O.o0OoooOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5490DxDJysLV5r extends C5502OooOO0O {
    public final /* synthetic */ Map HISPj7KHQ7;
    public final /* synthetic */ Type Wja3o2vx62;

    public C5490DxDJysLV5r(Map map, Type type) {
        this.HISPj7KHQ7 = map;
        this.Wja3o2vx62 = type;
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        this.HISPj7KHQ7.put(new C5511SJowARcXwM(typeVariable), this.Wja3o2vx62);
    }

    public final void DxDJysLV5r(ParameterizedType parameterizedType) {
        Type type = this.Wja3o2vx62;
        if (!(type instanceof WildcardType)) {
            try {
                ParameterizedType cast = ParameterizedType.class.cast(type);
                Type ownerType = parameterizedType.getOwnerType();
                Map map = this.HISPj7KHQ7;
                if (!(ownerType == null || cast.getOwnerType() == null)) {
                    HISPj7KHQ7.HISPj7KHQ7(parameterizedType.getOwnerType(), cast.getOwnerType(), map);
                }
                C5505OooOOO0.OoooO00(parameterizedType.getRawType().equals(cast.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Type[] actualTypeArguments2 = cast.getActualTypeArguments();
                C5505OooOOO0.OoooO00(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, cast);
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    HISPj7KHQ7.HISPj7KHQ7(actualTypeArguments[i], actualTypeArguments2[i], map);
                }
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(type + " is not a ParameterizedType");
            }
        }
    }

    public final void R7N8DF4OVS(WildcardType wildcardType) {
        Map map;
        Type type = this.Wja3o2vx62;
        if (type instanceof WildcardType) {
            WildcardType wildcardType2 = (WildcardType) type;
            Type[] upperBounds = wildcardType.getUpperBounds();
            Type[] upperBounds2 = wildcardType2.getUpperBounds();
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] lowerBounds2 = wildcardType2.getLowerBounds();
            C5505OooOOO0.OoooO00(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
            int i = 0;
            while (true) {
                int length = upperBounds.length;
                map = this.HISPj7KHQ7;
                if (i >= length) {
                    break;
                }
                HISPj7KHQ7.HISPj7KHQ7(upperBounds[i], upperBounds2[i], map);
                i++;
            }
            for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                HISPj7KHQ7.HISPj7KHQ7(lowerBounds[i2], lowerBounds2[i2], map);
            }
        }
    }

    public final void Wja3o2vx62(Class cls) {
        Type type = this.Wja3o2vx62;
        if (!(type instanceof WildcardType)) {
            throw new IllegalArgumentException("No type mapping from " + cls + " to " + type);
        }
    }

    public final void eyd3OXAZgV(GenericArrayType genericArrayType) {
        Type type = this.Wja3o2vx62;
        if (!(type instanceof WildcardType)) {
            Type DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(type);
            C5505OooOOO0.Oooo0o0(type, "%s is not an array type.", DxDJysLV5r != null);
            HISPj7KHQ7.HISPj7KHQ7(genericArrayType.getGenericComponentType(), DxDJysLV5r, this.HISPj7KHQ7);
        }
    }
}
