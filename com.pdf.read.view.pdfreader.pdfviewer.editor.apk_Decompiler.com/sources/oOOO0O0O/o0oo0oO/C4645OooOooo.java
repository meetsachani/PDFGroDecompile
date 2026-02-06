package oOOO0O0O.o0Oo0Oo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOooo  reason: case insensitive filesystem */
public final class C4645OooOooo {
    public static final C4645OooOooo HISPj7KHQ7 = new C4645OooOooo(-1, -1);
    private final int height;
    private final int width;

    public C4645OooOooo(int i, int i2) {
        C3607eyd3OXAZgV.OooO00o((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.width = i;
        this.height = i2;
    }

    public final int HISPj7KHQ7() {
        return this.height;
    }

    public final int Wja3o2vx62() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4645OooOooo)) {
            return false;
        }
        C4645OooOooo oooOooo = (C4645OooOooo) obj;
        return this.width == oooOooo.width && this.height == oooOooo.height;
    }

    public final int hashCode() {
        int i = this.height;
        int i2 = this.width;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public final String toString() {
        return this.width + "x" + this.height;
    }
}
