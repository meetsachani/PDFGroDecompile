package oOOO0O0O.oO0oOoO0;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9865HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOo00  reason: case insensitive filesystem */
public final class C8366OooOo00 extends C9865HISPj7KHQ7 {
    public static final C8362OooOOo0 o0000OO0 = new Object();
    @NotNull
    private final String name;

    public C8366OooOo00(String str) {
        super(o0000OO0);
        this.name = str;
    }

    public final String OooO0O0() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8366OooOo00) && C8255OooO0o0.OooO0o(this.name, ((C8366OooOo00) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("CoroutineName("), this.name, ')');
    }
}
