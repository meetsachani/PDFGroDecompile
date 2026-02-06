package oOOO0O0O.o00000oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooO00o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1137BsUTWEAMAI {
    private final boolean autoMirror;
    private final float defaultHeight;
    private final float defaultWidth;
    private final String name;
    private final C1165OooOoO0 root;
    private final int tintBlendMode;
    private final long tintColor;
    private final float viewportHeight;
    private final float viewportWidth;

    public C1137BsUTWEAMAI(String str, float f, float f2, float f3, float f4, C1165OooOoO0 oooOoO0, long j, int i, boolean z) {
        this.name = str;
        this.defaultWidth = f;
        this.defaultHeight = f2;
        this.viewportWidth = f3;
        this.viewportHeight = f4;
        this.root = oooOoO0;
        this.tintColor = j;
        this.tintBlendMode = i;
        this.autoMirror = z;
    }

    public final C1165OooOoO0 BsUTWEAMAI() {
        return this.root;
    }

    public final String DxDJysLV5r() {
        return this.name;
    }

    public final boolean HISPj7KHQ7() {
        return this.autoMirror;
    }

    public final float OyIbF7L6XB() {
        return this.viewportWidth;
    }

    public final int R7N8DF4OVS() {
        return this.tintBlendMode;
    }

    public final float SJowARcXwM() {
        return this.viewportHeight;
    }

    public final float Wja3o2vx62() {
        return this.defaultHeight;
    }

    public final long cWbN6pumKk() {
        return this.tintColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137BsUTWEAMAI)) {
            return false;
        }
        C1137BsUTWEAMAI bsUTWEAMAI = (C1137BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.name, bsUTWEAMAI.name) && C1482DxDJysLV5r.eyd3OXAZgV(this.defaultWidth, bsUTWEAMAI.defaultWidth) && C1482DxDJysLV5r.eyd3OXAZgV(this.defaultHeight, bsUTWEAMAI.defaultHeight) && this.viewportWidth == bsUTWEAMAI.viewportWidth && this.viewportHeight == bsUTWEAMAI.viewportHeight && C8255OooO0o0.OooO0o(this.root, bsUTWEAMAI.root) && OooOO0O.OooO00o(this.tintColor, bsUTWEAMAI.tintColor) && OooO00o.OooOo0(this.tintBlendMode, bsUTWEAMAI.tintBlendMode) && this.autoMirror == bsUTWEAMAI.autoMirror;
    }

    public final float eyd3OXAZgV() {
        return this.defaultWidth;
    }

    public final int hashCode() {
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.viewportHeight, C0810OooO0o.HISPj7KHQ7(this.viewportWidth, C0810OooO0o.HISPj7KHQ7(this.defaultHeight, C0810OooO0o.HISPj7KHQ7(this.defaultWidth, this.name.hashCode() * 31, 31), 31), 31), 31);
        long j = this.tintColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Boolean.hashCode(this.autoMirror) + C0810OooO0o.Wja3o2vx62(this.tintBlendMode, C0810OooO0o.DxDJysLV5r((this.root.hashCode() + HISPj7KHQ7) * 31, 31, j), 31);
    }
}
