package oOOO0O0O.o0000Ooo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1103OooOoOO;
import oOOO0O0O.o00000Oo.C1108Oooo;
import oOOO0O0O.o00000Oo.C1116Oooo0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Ooo.OooO0Oo  reason: case insensitive filesystem */
public final class C1283OooO0Oo extends C1284OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static final int DefaultCap = C1116Oooo0oo.Butt;
    private static final int DefaultJoin = C1108Oooo.Miter;
    private final int cap;
    private final int join;
    private final float miter;
    private final C1103OooOoOO pathEffect;
    private final float width;

    public C1283OooO0Oo(int i, int i2, float f, float f2, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? C1116Oooo0oo.Butt : i;
        i2 = (i3 & 8) != 0 ? C1108Oooo.Miter : i2;
        this.width = f;
        this.miter = f2;
        this.cap = i;
        this.join = i2;
    }

    public final float BsUTWEAMAI() {
        return this.width;
    }

    public final float DxDJysLV5r() {
        return this.miter;
    }

    public final int Wja3o2vx62() {
        return this.cap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1283OooO0Oo)) {
            return false;
        }
        C1283OooO0Oo oooO0Oo = (C1283OooO0Oo) obj;
        if (this.width != oooO0Oo.width || this.miter != oooO0Oo.miter || !C1116Oooo0oo.DxDJysLV5r(this.cap, oooO0Oo.cap) || !C1108Oooo.DxDJysLV5r(this.join, oooO0Oo.join)) {
            return false;
        }
        oooO0Oo.getClass();
        return C8255OooO0o0.OooO0o((Object) null, (Object) null);
    }

    public final int eyd3OXAZgV() {
        return this.join;
    }

    public final int hashCode() {
        return C0810OooO0o.Wja3o2vx62(this.join, C0810OooO0o.Wja3o2vx62(this.cap, C0810OooO0o.HISPj7KHQ7(this.miter, Float.hashCode(this.width) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Stroke(width=" + this.width + ", miter=" + this.miter + ", cap=" + C1116Oooo0oo.BsUTWEAMAI(this.cap) + ", join=" + C1108Oooo.BsUTWEAMAI(this.join) + ", pathEffect=null)";
    }
}
