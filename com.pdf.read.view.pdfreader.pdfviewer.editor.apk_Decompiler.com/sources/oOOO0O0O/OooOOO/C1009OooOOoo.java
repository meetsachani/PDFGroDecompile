package oOOO0O0O.Oooooo;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

/* renamed from: oOOO0O0O.Oooooo.OooOOoo  reason: case insensitive filesystem */
public final class C1009OooOOoo {
    private final HISPj7KHQ7 animatedOffset;
    private final C3036Oooo0oO inProgress$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, C3031Oooo00o.o0000Oo);
    private int mainAxisSize;
    private long targetOffset;

    public C1009OooOOoo(long j, int i) {
        this.mainAxisSize = i;
        this.animatedOffset = new HISPj7KHQ7(new C1492cWbN6pumKk(j), SJowARcXwM.OyIbF7L6XB(), (Object) null);
        this.targetOffset = j;
    }

    public final void BsUTWEAMAI(boolean z) {
        this.inProgress$delegate.setValue(Boolean.valueOf(z));
    }

    public final long DxDJysLV5r() {
        return this.targetOffset;
    }

    public final HISPj7KHQ7 HISPj7KHQ7() {
        return this.animatedOffset;
    }

    public final void R7N8DF4OVS(int i) {
        this.mainAxisSize = i;
    }

    public final boolean Wja3o2vx62() {
        return ((Boolean) this.inProgress$delegate.getValue()).booleanValue();
    }

    public final void cWbN6pumKk(long j) {
        this.targetOffset = j;
    }

    public final int eyd3OXAZgV() {
        return this.mainAxisSize;
    }
}
