package oOOO0O0O.o0000o0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0O.OooO0oO  reason: case insensitive filesystem */
public final class C1301OooO0oO {
    private final C1299OooO0Oo paragraphStyle;
    private final C1300OooO0o0 spanStyle;

    public C1301OooO0oO(C1300OooO0o0 oooO0o0, C1299OooO0Oo oooO0Oo) {
        this.spanStyle = oooO0o0;
        this.paragraphStyle = oooO0Oo;
    }

    public final C1299OooO0Oo HISPj7KHQ7() {
        return this.paragraphStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1301OooO0oO)) {
            return false;
        }
        C1301OooO0oO oooO0oO = (C1301OooO0oO) obj;
        return C8255OooO0o0.OooO0o(this.paragraphStyle, oooO0oO.paragraphStyle) && C8255OooO0o0.OooO0o(this.spanStyle, oooO0oO.spanStyle);
    }

    public final int hashCode() {
        C1300OooO0o0 oooO0o0 = this.spanStyle;
        int i = 0;
        int hashCode = (oooO0o0 != null ? oooO0o0.hashCode() : 0) * 31;
        C1299OooO0Oo oooO0Oo = this.paragraphStyle;
        if (oooO0Oo != null) {
            i = oooO0Oo.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.spanStyle + ", paragraphSyle=" + this.paragraphStyle + ')';
    }
}
