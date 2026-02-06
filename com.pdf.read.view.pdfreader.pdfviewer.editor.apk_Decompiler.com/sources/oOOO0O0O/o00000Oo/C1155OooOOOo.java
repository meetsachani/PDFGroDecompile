package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOOOo  reason: case insensitive filesystem */
public final class C1155OooOOOo extends C1157OooOOo0 {
    private final float y;

    public C1155OooOOOo(float f) {
        super(3, false, false);
        this.y = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1155OooOOOo) && Float.valueOf(this.y).equals(Float.valueOf(((C1155OooOOOo) obj).y));
    }

    public final float eyd3OXAZgV() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.y);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("VerticalTo(y="), this.y, ')');
    }
}
