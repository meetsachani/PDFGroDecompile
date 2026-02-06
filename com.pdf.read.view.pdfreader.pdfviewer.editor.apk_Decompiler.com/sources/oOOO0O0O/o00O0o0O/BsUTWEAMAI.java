package oOOO0O0O.o00o0O0O;

import android.graphics.Rect;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00o0O00.C2796eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI {
    private final C2796eyd3OXAZgV _bounds;
    private final oo0o0Oo _windowInsetsCompat;

    public BsUTWEAMAI(C2796eyd3OXAZgV eyd3oxazgv, oo0o0Oo oo0o0oo) {
        C8255OooO0o0.OooOOO0(oo0o0oo, "_windowInsetsCompat");
        this._bounds = eyd3oxazgv;
        this._windowInsetsCompat = oo0o0oo;
    }

    public final Rect HISPj7KHQ7() {
        return this._bounds.HISPj7KHQ7();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!BsUTWEAMAI.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this._bounds, bsUTWEAMAI._bounds) && C8255OooO0o0.OooO0o(this._windowInsetsCompat, bsUTWEAMAI._windowInsetsCompat);
    }

    public final int hashCode() {
        return this._windowInsetsCompat.hashCode() + (this._bounds.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this._bounds + ", windowInsetsCompat=" + this._windowInsetsCompat + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(Rect rect, oo0o0Oo oo0o0oo) {
        this(new C2796eyd3OXAZgV(rect), oo0o0oo);
        C8255OooO0o0.OooOOO0(oo0o0oo, "insets");
    }
}
