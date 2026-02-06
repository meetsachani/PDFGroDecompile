package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class GenericArrayTypeImpl implements GenericArrayType, TypeImpl {
    @NotNull
    private final Type elementType;

    public GenericArrayTypeImpl(@NotNull Type type) {
        C8255OooO0o0.OooOOO0(type, "elementType");
        this.elementType = type;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof GenericArrayType) && C8255OooO0o0.OooO0o(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @NotNull
    public Type getGenericComponentType() {
        return this.elementType;
    }

    @NotNull
    public String getTypeName() {
        return TypesJVMKt.typeToString(this.elementType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
