package oOOO0O0O.OooooOo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooooOo.OooOo00  reason: case insensitive filesystem */
public final class C0968OooOo00 {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public C0968OooOo00(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public final int DxDJysLV5r() {
        return this.top;
    }

    public final int HISPj7KHQ7() {
        return this.bottom;
    }

    public final int Wja3o2vx62() {
        return this.left;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0968OooOo00)) {
            return false;
        }
        C0968OooOo00 oooOo00 = (C0968OooOo00) obj;
        return this.left == oooOo00.left && this.top == oooOo00.top && this.right == oooOo00.right && this.bottom == oooOo00.bottom;
    }

    public final int eyd3OXAZgV() {
        return this.right;
    }

    public final int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", bottom=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.bottom, ')');
    }
}
