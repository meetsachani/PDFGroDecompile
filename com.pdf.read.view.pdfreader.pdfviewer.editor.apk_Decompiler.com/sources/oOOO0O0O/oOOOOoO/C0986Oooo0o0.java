package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.Oooo0o0  reason: case insensitive filesystem */
public final class C0986Oooo0o0 implements C0988Oooo0oo {
    private final C0988Oooo0oo first;
    private final C0988Oooo0oo second;

    public C0986Oooo0o0(C0988Oooo0oo oooo0oo, C0988Oooo0oo oooo0oo2) {
        C8255OooO0o0.OooOOO0(oooo0oo2, "second");
        this.first = oooo0oo;
        this.second = oooo0oo2;
    }

    public final int DxDJysLV5r(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return Math.max(this.first.DxDJysLV5r(wja3o2vx62), this.second.DxDJysLV5r(wja3o2vx62));
    }

    public final int HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return Math.max(this.first.HISPj7KHQ7(wja3o2vx62, layoutDirection), this.second.HISPj7KHQ7(wja3o2vx62, layoutDirection));
    }

    public final int Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return Math.max(this.first.Wja3o2vx62(wja3o2vx62, layoutDirection), this.second.Wja3o2vx62(wja3o2vx62, layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0986Oooo0o0)) {
            return false;
        }
        C0986Oooo0o0 oooo0o0 = (C0986Oooo0o0) obj;
        return C8255OooO0o0.OooO0o(oooo0o0.first, this.first) && C8255OooO0o0.OooO0o(oooo0o0.second, this.second);
    }

    public final int eyd3OXAZgV(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return Math.max(this.first.eyd3OXAZgV(wja3o2vx62), this.second.eyd3OXAZgV(wja3o2vx62));
    }

    public final int hashCode() {
        return (this.second.hashCode() * 31) + this.first.hashCode();
    }

    public final String toString() {
        return "(" + this.first + " ∪ " + this.second + ')';
    }
}
