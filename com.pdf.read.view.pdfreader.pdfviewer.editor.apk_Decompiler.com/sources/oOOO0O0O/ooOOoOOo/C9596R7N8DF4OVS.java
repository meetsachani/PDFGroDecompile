package oOOO0O0O.oOOoOoOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.ImmutableMap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;

/* renamed from: oOOO0O0O.oOOoOoOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9596R7N8DF4OVS extends C9589OooOO0 {
    private static final C9581OooO00o wildcardCapturer = new C9581OooO00o();
    private final Map<C9595OyIbF7L6XB, Type> mappings = new HashMap();

    public C9596R7N8DF4OVS() {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
    }

    public static ImmutableMap cWbN6pumKk(Type type) {
        C9596R7N8DF4OVS r7n8df4ovs = new C9596R7N8DF4OVS();
        r7n8df4ovs.HISPj7KHQ7(wildcardCapturer.HISPj7KHQ7(type));
        return ImmutableMap.copyOf(r7n8df4ovs.mappings);
    }

    public final void BsUTWEAMAI(TypeVariable typeVariable) {
        HISPj7KHQ7(typeVariable.getBounds());
    }

    public final void DxDJysLV5r(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        C6887OooO0oo.OooOOo0(typeParameters.length == actualTypeArguments.length);
        for (int i = 0; i < typeParameters.length; i++) {
            C9595OyIbF7L6XB oyIbF7L6XB = new C9595OyIbF7L6XB(typeParameters[i]);
            Type type = actualTypeArguments[i];
            if (!this.mappings.containsKey(oyIbF7L6XB)) {
                Type type2 = type;
                while (true) {
                    if (type2 == null) {
                        this.mappings.put(oyIbF7L6XB, type);
                        break;
                    }
                    boolean z = type2 instanceof TypeVariable;
                    C9595OyIbF7L6XB oyIbF7L6XB2 = null;
                    if (z ? oyIbF7L6XB.HISPj7KHQ7((TypeVariable) type2) : false) {
                        while (type != null) {
                            type = this.mappings.remove(type instanceof TypeVariable ? new C9595OyIbF7L6XB((TypeVariable) type) : null);
                        }
                    } else {
                        Map<C9595OyIbF7L6XB, Type> map = this.mappings;
                        if (z) {
                            oyIbF7L6XB2 = new C9595OyIbF7L6XB((TypeVariable) type2);
                        }
                        type2 = map.get(oyIbF7L6XB2);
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
