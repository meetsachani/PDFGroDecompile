package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooO  reason: case insensitive filesystem */
public final class C1140OooO extends C1157OooOOo0 {
    private final float dx;

    public C1140OooO(float f) {
        super(3, false, false);
        this.dx = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1140OooO) && Float.valueOf(this.dx).equals(Float.valueOf(((C1140OooO) obj).dx));
    }

    public final float eyd3OXAZgV() {
        return this.dx;
    }

    public final int hashCode() {
        return Float.hashCode(this.dx);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("RelativeHorizontalTo(dx="), this.dx, ')');
    }
}
