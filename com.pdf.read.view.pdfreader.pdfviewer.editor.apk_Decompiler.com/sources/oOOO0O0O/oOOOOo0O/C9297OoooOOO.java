package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooOOO  reason: case insensitive filesystem */
public final class C9297OoooOOO implements WildcardType {
    private final Type lowerBound;
    private final Type upperBound;

    public C9297OoooOOO(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        } else if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        } else if (typeArr2.length == 1) {
            typeArr2[0].getClass();
            C9298OoooOOo.HISPj7KHQ7(typeArr2[0]);
            Class<Object> cls = Object.class;
            if (typeArr[0] == cls) {
                this.lowerBound = typeArr2[0];
                this.upperBound = cls;
                return;
            }
            throw new IllegalArgumentException();
        } else {
            typeArr[0].getClass();
            C9298OoooOOo.HISPj7KHQ7(typeArr[0]);
            this.lowerBound = null;
            this.upperBound = typeArr[0];
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && C9298OoooOOo.Wja3o2vx62(this, (WildcardType) obj);
    }

    public final Type[] getLowerBounds() {
        Type type = this.lowerBound;
        if (type == null) {
            return C9298OoooOOo.HISPj7KHQ7;
        }
        return new Type[]{type};
    }

    public final Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    public final int hashCode() {
        Type type = this.lowerBound;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
    }

    public final String toString() {
        if (this.lowerBound != null) {
            return "? super " + C9298OoooOOo.OooO0o0(this.lowerBound);
        } else if (this.upperBound == Object.class) {
            return "?";
        } else {
            return "? extends " + C9298OoooOOo.OooO0o0(this.upperBound);
        }
    }
}
