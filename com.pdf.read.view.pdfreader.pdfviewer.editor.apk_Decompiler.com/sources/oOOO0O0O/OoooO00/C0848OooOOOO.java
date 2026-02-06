package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.RepeatMode;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOOOO  reason: case insensitive filesystem */
public final class C0848OooOOOO implements C0832DxDJysLV5r {
    private final C0841OooO0oO animation;
    private final long initialStartOffset;
    private final RepeatMode repeatMode;

    public C0848OooOOOO(C0841OooO0oO oooO0oO, RepeatMode repeatMode2, long j) {
        this.animation = oooO0oO;
        this.repeatMode = repeatMode2;
        this.initialStartOffset = j;
    }

    public final C0868Oooo0OO HISPj7KHQ7(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "converter");
        return new C0876OoooO0O(this.animation.HISPj7KHQ7(oooo0), this.repeatMode, this.initialStartOffset);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0848OooOOOO)) {
            return false;
        }
        C0848OooOOOO oooOOOO = (C0848OooOOOO) obj;
        return C8255OooO0o0.OooO0o(oooOOOO.animation, this.animation) && oooOOOO.repeatMode == this.repeatMode && oooOOOO.initialStartOffset == this.initialStartOffset;
    }

    public final int hashCode() {
        int hashCode = this.repeatMode.hashCode();
        return Long.hashCode(this.initialStartOffset) + ((hashCode + (this.animation.hashCode() * 31)) * 31);
    }
}
