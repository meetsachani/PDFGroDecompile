package oOOO0O0O.o00oOo0O;

import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo0O.OooO0oo  reason: case insensitive filesystem */
public final class C3138OooO0oo {
    public static final C3138OooO0oo HISPj7KHQ7 = new C3138OooO0oo(HISPj7KHQ7.BsUTWEAMAI());
    private final Map<Class<?>, Object> tags;

    public C3138OooO0oo(Map map) {
        this.tags = map;
    }

    public final Map HISPj7KHQ7() {
        return this.tags;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3138OooO0oo) && C8255OooO0o0.OooO0o(this.tags, ((C3138OooO0oo) obj).tags);
    }

    public final int hashCode() {
        return this.tags.hashCode();
    }

    public final String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("Tags(tags="), this.tags, ')');
    }
}
