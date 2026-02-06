package oOOO0O0O.o00O00O;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00O.OooOOo0  reason: case insensitive filesystem */
public final class C1915OooOOo0 {
    public static final C1915OooOOo0 HISPj7KHQ7 = new C1915OooOOo0(-1, -1);
    private final int height;
    private final int width;

    static {
        new C1915OooOOo0(0, 0);
    }

    public C1915OooOOo0(int i, int i2) {
        C8253OooO0Oo.OooO0oo((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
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
        if (!(obj instanceof C1915OooOOo0)) {
            return false;
        }
        C1915OooOOo0 oooOOo0 = (C1915OooOOo0) obj;
        return this.width == oooOOo0.width && this.height == oooOOo0.height;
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
