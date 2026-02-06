package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOOOO  reason: case insensitive filesystem */
public final class C1154OooOOOO extends C1157OooOOo0 {
    private final float dy;

    public C1154OooOOOO(float f) {
        super(3, false, false);
        this.dy = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1154OooOOOO) && Float.valueOf(this.dy).equals(Float.valueOf(((C1154OooOOOO) obj).dy));
    }

    public final float eyd3OXAZgV() {
        return this.dy;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("RelativeVerticalTo(dy="), this.dy, ')');
    }
}
