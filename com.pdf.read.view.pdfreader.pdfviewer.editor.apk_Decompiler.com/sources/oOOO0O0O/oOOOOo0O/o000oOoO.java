package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

public final class o000oOoO implements ParameterizedType {
    private final Type ownerType;
    private final Type rawType;
    private final Type[] typeArguments;

    public o000oOoO(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() != null ? false : true)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            C9298OoooOOo.HISPj7KHQ7(type3);
        }
        this.ownerType = type;
        this.rawType = type2;
        this.typeArguments = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && C9298OoooOOo.Wja3o2vx62(this, (ParameterizedType) obj);
    }

    public final Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    public final Type getOwnerType() {
        return this.ownerType;
    }

    public final Type getRawType() {
        return this.rawType;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode();
        Type type = this.ownerType;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.typeArguments;
        if (typeArr.length == 0) {
            return C9298OoooOOo.OooO0o0(this.rawType);
        }
        StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
        sb.append(C9298OoooOOo.OooO0o0(this.rawType));
        sb.append("<");
        sb.append(C9298OoooOOo.OooO0o0(this.typeArguments[0]));
        for (int i = 1; i < this.typeArguments.length; i++) {
            sb.append(", ");
            sb.append(C9298OoooOOo.OooO0o0(this.typeArguments[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
