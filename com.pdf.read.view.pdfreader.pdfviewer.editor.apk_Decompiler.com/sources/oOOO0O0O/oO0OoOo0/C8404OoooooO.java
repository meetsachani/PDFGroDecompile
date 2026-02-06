package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.OyIbF7L6XB;
import kotlinx.coroutines.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo00O.C8557OooO0OO;
import oOOO0O0O.oO0oo00O.C8579Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0oOoO0.OoooooO  reason: case insensitive filesystem */
public final class C8404OoooooO extends C8579Wja3o2vx62 {
    public final /* synthetic */ Object DxDJysLV5r;
    public final HISPj7KHQ7 HISPj7KHQ7;
    public HISPj7KHQ7 Wja3o2vx62;
    public final /* synthetic */ OyIbF7L6XB eyd3OXAZgV;

    public C8404OoooooO(HISPj7KHQ7 hISPj7KHQ7, OyIbF7L6XB oyIbF7L6XB, C8391OoooOO0 ooooOO0) {
        this.eyd3OXAZgV = oyIbF7L6XB;
        this.DxDJysLV5r = ooooOO0;
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final void Wja3o2vx62(Object obj, Object obj2) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        boolean z = obj2 == null;
        HISPj7KHQ7 hISPj7KHQ72 = this.HISPj7KHQ7;
        HISPj7KHQ7 hISPj7KHQ73 = z ? hISPj7KHQ72 : this.Wja3o2vx62;
        if (hISPj7KHQ73 != null) {
            AtomicReferenceFieldUpdater eyd3OXAZgV2 = HISPj7KHQ7._next$volatile$FU;
            while (!eyd3OXAZgV2.compareAndSet(hISPj7KHQ7, this, hISPj7KHQ73)) {
                if (eyd3OXAZgV2.get(hISPj7KHQ7) != this) {
                    return;
                }
            }
            if (z) {
                HISPj7KHQ7 hISPj7KHQ74 = this.Wja3o2vx62;
                C8255OooO0o0.OooOO0(hISPj7KHQ74);
                hISPj7KHQ72.R7N8DF4OVS(hISPj7KHQ74);
            }
        }
    }

    public final Object eyd3OXAZgV(Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        if (this.eyd3OXAZgV.Oooo0oo() == this.DxDJysLV5r) {
            return null;
        }
        return C8557OooO0OO.HISPj7KHQ7();
    }
}
