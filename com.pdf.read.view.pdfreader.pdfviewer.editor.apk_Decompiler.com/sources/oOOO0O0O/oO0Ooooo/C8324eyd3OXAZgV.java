package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8324eyd3OXAZgV implements C8310OooO00o, C8307DxDJysLV5r {
    /* access modifiers changed from: private */
    public final int count;
    /* access modifiers changed from: private */
    @NotNull
    public final C8310OooO00o sequence;

    public C8324eyd3OXAZgV(C8310OooO00o oooO00o, int i) {
        C8255OooO0o0.OooOOO0(oooO00o, "sequence");
        this.sequence = oooO00o;
        this.count = i;
        if (i < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0Oo("count must be non-negative, but was ", i, '.').toString());
        }
    }

    public final C8310OooO00o HISPj7KHQ7(int i) {
        int i2 = this.count + i;
        return i2 < 0 ? new C8324eyd3OXAZgV(this, i) : new C8324eyd3OXAZgV(this.sequence, i2);
    }

    public final Iterator iterator() {
        return new C8322Wja3o2vx62(this);
    }
}
