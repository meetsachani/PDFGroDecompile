package oOOO0O0O.o00000Oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

/* renamed from: oOOO0O0O.o00000Oo.Oooo0o0  reason: case insensitive filesystem */
public final class C1114Oooo0o0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final C1114Oooo0o0 None = new C1114Oooo0o0();
    private final float blurRadius;
    private final long color;
    private final long offset;

    public C1114Oooo0o0(long j, float f, long j2) {
        this.color = j;
        this.offset = j2;
        this.blurRadius = f;
    }

    public final long DxDJysLV5r() {
        return this.offset;
    }

    public final float Wja3o2vx62() {
        return this.blurRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1114Oooo0o0)) {
            return false;
        }
        C1114Oooo0o0 oooo0o0 = (C1114Oooo0o0) obj;
        return OooOO0O.OooO00o(this.color, oooo0o0.color) && eyd3OXAZgV.DxDJysLV5r(this.offset, oooo0o0.offset) && this.blurRadius == oooo0o0.blurRadius;
    }

    public final long eyd3OXAZgV() {
        return this.color;
    }

    public final int hashCode() {
        long j = this.color;
        int i = OooOO0O.HISPj7KHQ7;
        long j2 = this.offset;
        int i2 = eyd3OXAZgV.HISPj7KHQ7;
        return Float.hashCode(this.blurRadius) + C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, j2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        sb.append(OooOO0O.OooO0oO(this.color));
        sb.append(", offset=");
        sb.append(eyd3OXAZgV.OooO0O0(this.offset));
        sb.append(", blurRadius=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.blurRadius, ')');
    }

    public C1114Oooo0o0() {
        this(C6676OooO0o.OooOoO(4278190080L), 0.0f, eyd3OXAZgV.Zero);
    }
}
