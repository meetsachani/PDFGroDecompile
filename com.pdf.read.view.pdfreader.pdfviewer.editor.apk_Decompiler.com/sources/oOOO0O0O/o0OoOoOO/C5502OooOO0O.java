package oOOO0O0O.o0OoooOo;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashSet;
import java.util.Set;

/* renamed from: oOOO0O0O.o0OoooOo.OooOO0O  reason: case insensitive filesystem */
public abstract class C5502OooOO0O {
    private final Set<Type> visited = new HashSet();

    public abstract void BsUTWEAMAI(TypeVariable typeVariable);

    public void DxDJysLV5r(ParameterizedType parameterizedType) {
    }

    public final void HISPj7KHQ7(Type... typeArr) {
        for (TypeVariable typeVariable : typeArr) {
            if (typeVariable != null && this.visited.add(typeVariable)) {
                try {
                    if (typeVariable instanceof TypeVariable) {
                        BsUTWEAMAI(typeVariable);
                    } else if (typeVariable instanceof WildcardType) {
                        R7N8DF4OVS((WildcardType) typeVariable);
                    } else if (typeVariable instanceof ParameterizedType) {
                        DxDJysLV5r(typeVariable);
                    } else if (typeVariable instanceof Class) {
                        Wja3o2vx62(typeVariable);
                    } else if (typeVariable instanceof GenericArrayType) {
                        eyd3OXAZgV(typeVariable);
                    } else {
                        throw new AssertionError("Unknown type: " + typeVariable);
                    }
                } catch (Throwable th) {
                    this.visited.remove(typeVariable);
                    throw th;
                }
            }
        }
    }

    public abstract void R7N8DF4OVS(WildcardType wildcardType);

    public void Wja3o2vx62(Class cls) {
    }

    public void eyd3OXAZgV(GenericArrayType genericArrayType) {
    }
}
