package oOOO0O0O.o0000o0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;

/* renamed from: oOOO0O0O.o0000o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1293DxDJysLV5r {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final C1293DxDJysLV5r Indeterminate = new C1293DxDJysLV5r(0.0f, new C8296DxDJysLV5r(0.0f, 0.0f), 0);
    private final float current;
    private final C8295BsUTWEAMAI range;
    private final int steps;

    public C1293DxDJysLV5r(float f, C8295BsUTWEAMAI bsUTWEAMAI, int i) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "range");
        this.current = f;
        this.range = bsUTWEAMAI;
        this.steps = i;
    }

    public final int DxDJysLV5r() {
        return this.steps;
    }

    public final float Wja3o2vx62() {
        return this.current;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293DxDJysLV5r)) {
            return false;
        }
        C1293DxDJysLV5r dxDJysLV5r = (C1293DxDJysLV5r) obj;
        return this.current == dxDJysLV5r.current && C8255OooO0o0.OooO0o(this.range, dxDJysLV5r.range) && this.steps == dxDJysLV5r.steps;
    }

    public final C8295BsUTWEAMAI eyd3OXAZgV() {
        return this.range;
    }

    public final int hashCode() {
        return ((this.range.hashCode() + (Float.hashCode(this.current) * 31)) * 31) + this.steps;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.current);
        sb.append(", range=");
        sb.append(this.range);
        sb.append(", steps=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.steps, ')');
    }
}
