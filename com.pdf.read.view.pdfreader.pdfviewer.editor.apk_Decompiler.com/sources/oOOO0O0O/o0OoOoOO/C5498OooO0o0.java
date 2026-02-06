package oOOO0O0O.o0OoooOo;

import com.google.common.reflect.TypeToken;
import java.lang.reflect.Type;

/* renamed from: oOOO0O0O.o0OoooOo.OooO0o0  reason: case insensitive filesystem */
public final class C5498OooO0o0 {
    private final Type[] bounds;
    private final boolean target;

    public C5498OooO0o0(Type[] typeArr, boolean z) {
        this.bounds = typeArr;
        this.target = z;
    }

    public final boolean HISPj7KHQ7(Type type) {
        for (Type of : this.bounds) {
            boolean isSubtypeOf = TypeToken.of(of).isSubtypeOf(type);
            boolean z = this.target;
            if (isSubtypeOf == z) {
                return z;
            }
        }
        return !this.target;
    }

    public final boolean Wja3o2vx62(Type type) {
        TypeToken<?> of = TypeToken.of(type);
        for (Type isSubtypeOf : this.bounds) {
            boolean isSubtypeOf2 = of.isSubtypeOf(isSubtypeOf);
            boolean z = this.target;
            if (isSubtypeOf2 == z) {
                return z;
            }
        }
        return !this.target;
    }
}
