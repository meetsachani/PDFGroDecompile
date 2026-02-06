package oOOO0O0O.oOOoOoOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: oOOO0O0O.oOOoOoOO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9600eyd3OXAZgV {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        C6887OooO0oo.OooOO0O(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
