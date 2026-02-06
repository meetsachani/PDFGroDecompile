package oOOO0O0O.o0OoooOo;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: oOOO0O0O.o0OoooOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C5512Wja3o2vx62 {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        C5505OooOOO0.Oooo0o0(genericSuperclass, "%s isn't parameterized", genericSuperclass instanceof ParameterizedType);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
