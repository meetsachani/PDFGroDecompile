package oOOO0O0O.o00o0O00;

import android.graphics.Rect;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00o0O00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2796eyd3OXAZgV {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public C2796eyd3OXAZgV(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
        if (i > i3) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i3, "Left must be less than or equal to right, left: ", ", right: ").toString());
        } else if (i2 > i4) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final Rect HISPj7KHQ7() {
        return new Rect(this.left, this.top, this.right, this.bottom);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2796eyd3OXAZgV.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C2796eyd3OXAZgV eyd3oxazgv = (C2796eyd3OXAZgV) obj;
        return this.left == eyd3oxazgv.left && this.top == eyd3oxazgv.top && this.right == eyd3oxazgv.right && this.bottom == eyd3oxazgv.bottom;
    }

    public final int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C2796eyd3OXAZgV.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.left);
        sb.append(',');
        sb.append(this.top);
        sb.append(',');
        sb.append(this.right);
        sb.append(',');
        return C2371HISPj7KHQ7.OooO0o0(sb, this.bottom, "] }");
    }
}
