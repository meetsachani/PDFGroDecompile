package oOOO0O0O.oOOoOoOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.reflect.HISPj7KHQ7;
import com.ping.comed.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;

/* renamed from: oOOO0O0O.oOOoOoOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9577BsUTWEAMAI extends C9589OooOO0 {
    public final /* synthetic */ Map HISPj7KHQ7;
    public final /* synthetic */ Type Wja3o2vx62;

    public C9577BsUTWEAMAI(Map map, Type type) {
        this.HISPj7KHQ7 = map;
        this.Wja3o2vx62 = type;
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        this.HISPj7KHQ7.put(new C9595OyIbF7L6XB(typeVariable), this.Wja3o2vx62);
    }

    public final void DxDJysLV5r(ParameterizedType parameterizedType) {
        Type type = this.Wja3o2vx62;
        ParameterizedType parameterizedType2 = (ParameterizedType) HISPj7KHQ7.HISPj7KHQ7(ParameterizedType.class, type);
        C6887OooO0oo.OooOO0O(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        C6887OooO0oo.OooOO0O(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
        for (int i = 0; i < actualTypeArguments.length; i++) {
            HISPj7KHQ7.Wja3o2vx62(actualTypeArguments[i], actualTypeArguments2[i], this.HISPj7KHQ7);
        }
    }

    public final void R7N8DF4OVS(WildcardType wildcardType) {
        Map map;
        Type type = this.Wja3o2vx62;
        WildcardType wildcardType2 = (WildcardType) HISPj7KHQ7.HISPj7KHQ7(WildcardType.class, type);
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] upperBounds2 = wildcardType2.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Type[] lowerBounds2 = wildcardType2.getLowerBounds();
        C6887OooO0oo.OooOO0O(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
        int i = 0;
        while (true) {
            int length = upperBounds.length;
            map = this.HISPj7KHQ7;
            if (i >= length) {
                break;
            }
            HISPj7KHQ7.Wja3o2vx62(upperBounds[i], upperBounds2[i], map);
            i++;
        }
        for (int i2 = 0; i2 < lowerBounds.length; i2++) {
            HISPj7KHQ7.Wja3o2vx62(lowerBounds[i2], lowerBounds2[i2], map);
        }
    }

    public final void Wja3o2vx62(Class cls) {
        throw new IllegalArgumentException("No type mapping from " + cls);
    }

    public final void eyd3OXAZgV(GenericArrayType genericArrayType) {
        Type type = this.Wja3o2vx62;
        Type BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(type);
        C6887OooO0oo.OooOO0O(BsUTWEAMAI != null, "%s is not an array type.", type);
        HISPj7KHQ7.Wja3o2vx62(genericArrayType.getGenericComponentType(), BsUTWEAMAI, this.HISPj7KHQ7);
    }
}
