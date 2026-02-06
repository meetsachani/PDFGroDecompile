package oOOO0O0O.o000Ooo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Ooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C1490SJowARcXwM {
    private static final C1490SJowARcXwM Zero = new C1490SJowARcXwM(0, 0, 0, 0);
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public C1490SJowARcXwM(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public final int BsUTWEAMAI() {
        return this.top;
    }

    public final int DxDJysLV5r() {
        return this.right;
    }

    public final int HISPj7KHQ7() {
        return this.bottom;
    }

    public final int R7N8DF4OVS() {
        return this.right - this.left;
    }

    public final int Wja3o2vx62() {
        return this.bottom - this.top;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490SJowARcXwM)) {
            return false;
        }
        C1490SJowARcXwM sJowARcXwM = (C1490SJowARcXwM) obj;
        return this.left == sJowARcXwM.left && this.top == sJowARcXwM.top && this.right == sJowARcXwM.right && this.bottom == sJowARcXwM.bottom;
    }

    public final int eyd3OXAZgV() {
        return this.left;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottom) + C0810OooO0o.Wja3o2vx62(this.right, C0810OooO0o.Wja3o2vx62(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append(", ");
        sb.append(this.right);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.bottom, ')');
    }
}
