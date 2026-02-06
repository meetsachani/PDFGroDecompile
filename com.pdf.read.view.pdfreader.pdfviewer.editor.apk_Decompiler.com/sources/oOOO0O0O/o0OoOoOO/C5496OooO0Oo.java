package oOOO0O0O.o0OoooOo;

import com.google.common.collect.C4918OoooO00;
import com.google.common.reflect.TypeToken;
import com.google.common.reflect.eyd3OXAZgV;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* renamed from: oOOO0O0O.o0OoooOo.OooO0Oo  reason: case insensitive filesystem */
public final class C5496OooO0Oo extends C5502OooOO0O {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C5496OooO0Oo(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        switch (this.HISPj7KHQ7) {
            case 0:
                throw new IllegalArgumentException(((TypeToken) this.Wja3o2vx62).runtimeType + "contains a type variable and is not safe for the operation");
            default:
                HISPj7KHQ7(typeVariable.getBounds());
                return;
        }
    }

    public final void DxDJysLV5r(ParameterizedType parameterizedType) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(parameterizedType.getActualTypeArguments());
                HISPj7KHQ7(parameterizedType.getOwnerType());
                return;
            default:
                ((C4918OoooO00) this.Wja3o2vx62).OooO00o((Class) parameterizedType.getRawType());
                return;
        }
    }

    public final void R7N8DF4OVS(WildcardType wildcardType) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(wildcardType.getLowerBounds());
                HISPj7KHQ7(wildcardType.getUpperBounds());
                return;
            default:
                HISPj7KHQ7(wildcardType.getUpperBounds());
                return;
        }
    }

    public void Wja3o2vx62(Class cls) {
        switch (this.HISPj7KHQ7) {
            case 1:
                ((C4918OoooO00) this.Wja3o2vx62).OooO00o(cls);
                return;
            default:
                return;
        }
    }

    public final void eyd3OXAZgV(GenericArrayType genericArrayType) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(genericArrayType.getGenericComponentType());
                return;
            default:
                Class<? super Object> rawType = TypeToken.of(genericArrayType.getGenericComponentType()).getRawType();
                int i = eyd3OXAZgV.HISPj7KHQ7;
                ((C4918OoooO00) this.Wja3o2vx62).OooO00o(Array.newInstance(rawType, 0).getClass());
                return;
        }
    }
}
