package oOOO0O0O.OoooOoo;

import androidx.compose.animation.core.HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.OooOOO0  reason: case insensitive filesystem */
public final class C0818OooOOO0 {
    private final HISPj7KHQ7 anim;
    private long startSize;

    public C0818OooOOO0(HISPj7KHQ7 hISPj7KHQ7, long j) {
        this.anim = hISPj7KHQ7;
        this.startSize = j;
    }

    public final HISPj7KHQ7 HISPj7KHQ7() {
        return this.anim;
    }

    public final long Wja3o2vx62() {
        return this.startSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0818OooOOO0)) {
            return false;
        }
        C0818OooOOO0 oooOOO0 = (C0818OooOOO0) obj;
        return C8255OooO0o0.OooO0o(this.anim, oooOOO0.anim) && C1488OyIbF7L6XB.Wja3o2vx62(this.startSize, oooOOO0.startSize);
    }

    public final void eyd3OXAZgV(long j) {
        this.startSize = j;
    }

    public final int hashCode() {
        return Long.hashCode(this.startSize) + (this.anim.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.anim + ", startSize=" + C1488OyIbF7L6XB.eyd3OXAZgV(this.startSize) + ')';
    }
}
