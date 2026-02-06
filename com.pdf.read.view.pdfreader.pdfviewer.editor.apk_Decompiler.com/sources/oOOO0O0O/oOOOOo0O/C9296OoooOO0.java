package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooOO0  reason: case insensitive filesystem */
public final class C9296OoooOO0 implements GenericArrayType {
    private final Type componentType;

    public C9296OoooOO0(Type type) {
        this.componentType = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && C9298OoooOOo.Wja3o2vx62(this, (GenericArrayType) obj);
    }

    public final Type getGenericComponentType() {
        return this.componentType;
    }

    public final int hashCode() {
        return this.componentType.hashCode();
    }

    public final String toString() {
        return C9298OoooOOo.OooO0o0(this.componentType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }
}
