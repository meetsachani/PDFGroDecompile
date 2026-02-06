package androidx.compose.ui.node;

import java.util.Comparator;
import java.util.Map;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o0000OOo.C1203OooOOOo;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    private final Comparator<BsUTWEAMAI> DepthComparator;
    private final boolean extraAssertions;
    private final C8218SJowARcXwM mapOfOriginalDepth$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, DepthSortedSet$mapOfOriginalDepth$2.INSTANCE);
    private final TreeSet<BsUTWEAMAI> set;

    public Wja3o2vx62(boolean z) {
        this.extraAssertions = z;
        C1203OooOOOo oooOOOo = new C1203OooOOOo(1);
        this.DepthComparator = oooOOOo;
        this.set = new TreeSet<>(oooOOOo);
    }

    public final boolean BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        if (bsUTWEAMAI.OooooO0()) {
            boolean remove = this.set.remove(bsUTWEAMAI);
            if (this.extraAssertions) {
                Integer num = (Integer) ((Map) this.mapOfOriginalDepth$delegate.getValue()).remove(bsUTWEAMAI);
                if (remove) {
                    int OooOo0O = bsUTWEAMAI.OooOo0O();
                    if (num == null || num.intValue() != OooOo0O) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else if (num != null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
            return remove;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final BsUTWEAMAI DxDJysLV5r() {
        BsUTWEAMAI first = this.set.first();
        C8255OooO0o0.OooOO0o(first, "node");
        BsUTWEAMAI(first);
        return first;
    }

    public final void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        if (bsUTWEAMAI.OooooO0()) {
            if (this.extraAssertions) {
                Integer num = (Integer) ((Map) this.mapOfOriginalDepth$delegate.getValue()).get(bsUTWEAMAI);
                if (num == null) {
                    ((Map) this.mapOfOriginalDepth$delegate.getValue()).put(bsUTWEAMAI, Integer.valueOf(bsUTWEAMAI.OooOo0O()));
                } else {
                    if (num.intValue() != bsUTWEAMAI.OooOo0O()) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                }
            }
            this.set.add(bsUTWEAMAI);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final boolean Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        boolean contains = this.set.contains(bsUTWEAMAI);
        if (!this.extraAssertions || contains == ((Map) this.mapOfOriginalDepth$delegate.getValue()).containsKey(bsUTWEAMAI)) {
            return contains;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final boolean eyd3OXAZgV() {
        return this.set.isEmpty();
    }

    public final String toString() {
        String obj = this.set.toString();
        C8255OooO0o0.OooOO0o(obj, "set.toString()");
        return obj;
    }
}
