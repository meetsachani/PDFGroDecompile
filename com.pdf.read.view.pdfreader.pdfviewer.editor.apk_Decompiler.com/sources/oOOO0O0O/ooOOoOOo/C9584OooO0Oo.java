package oOOO0O0O.oOOoOoOO;

import com.ping.comed.reflect.TypeToken;
import com.ping.comed.reflect.eyd3OXAZgV;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oOo00Oo0.C9813Ooooooo;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO0Oo  reason: case insensitive filesystem */
public final class C9584OooO0Oo extends C9589OooOO0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C9584OooO0Oo(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        switch (this.HISPj7KHQ7) {
            case 0:
                throw new IllegalArgumentException(((TypeToken) this.Wja3o2vx62).runtimeType + "contains a type variable and is not safe for the operation");
            case 1:
                HISPj7KHQ7(typeVariable.getBounds());
                return;
            default:
                ((AtomicReference) this.Wja3o2vx62).set(eyd3OXAZgV.HISPj7KHQ7(typeVariable.getBounds()));
                return;
        }
    }

    public void DxDJysLV5r(ParameterizedType parameterizedType) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(parameterizedType.getActualTypeArguments());
                HISPj7KHQ7(parameterizedType.getOwnerType());
                return;
            case 1:
                ((C9813Ooooooo) this.Wja3o2vx62).eyd3OXAZgV((Class) parameterizedType.getRawType());
                return;
            default:
                return;
        }
    }

    public final void R7N8DF4OVS(WildcardType wildcardType) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(wildcardType.getLowerBounds());
                HISPj7KHQ7(wildcardType.getUpperBounds());
                return;
            case 1:
                HISPj7KHQ7(wildcardType.getUpperBounds());
                return;
            default:
                ((AtomicReference) this.Wja3o2vx62).set(eyd3OXAZgV.HISPj7KHQ7(wildcardType.getUpperBounds()));
                return;
        }
    }

    public void Wja3o2vx62(Class cls) {
        switch (this.HISPj7KHQ7) {
            case 1:
                ((C9813Ooooooo) this.Wja3o2vx62).eyd3OXAZgV(cls);
                return;
            case 2:
                ((AtomicReference) this.Wja3o2vx62).set(cls.getComponentType());
                return;
            default:
                return;
        }
    }

    public final void eyd3OXAZgV(GenericArrayType genericArrayType) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(genericArrayType.getGenericComponentType());
                return;
            case 1:
                Class<?> rawType = TypeToken.getRawType(genericArrayType.getGenericComponentType());
                int i = eyd3OXAZgV.HISPj7KHQ7;
                ((C9813Ooooooo) obj).eyd3OXAZgV(Array.newInstance(rawType, 0).getClass());
                return;
            default:
                ((AtomicReference) obj).set(genericArrayType.getGenericComponentType());
                return;
        }
    }
}
