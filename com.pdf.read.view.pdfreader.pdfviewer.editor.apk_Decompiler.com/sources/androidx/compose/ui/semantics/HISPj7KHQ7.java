package androidx.compose.ui.semantics;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.R7N8DF4OVS;
import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class HISPj7KHQ7 implements Comparable {
    /* access modifiers changed from: private */
    public static NodeLocationHolder$ComparisonStrategy comparisonStrategy = NodeLocationHolder$ComparisonStrategy.Stripe;
    public static final /* synthetic */ int o0000OO0 = 0;
    private final LayoutDirection layoutDirection;
    private final DxDJysLV5r location;
    private final BsUTWEAMAI node;
    private final BsUTWEAMAI subtreeRoot;

    public HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "subtreeRoot");
        this.subtreeRoot = bsUTWEAMAI;
        this.node = bsUTWEAMAI2;
        this.layoutDirection = bsUTWEAMAI.OooOoo();
        R7N8DF4OVS OooOoO0 = bsUTWEAMAI.OooOoO0();
        R7N8DF4OVS OooOo00 = C8258OooOO0.OooOo00(bsUTWEAMAI2);
        this.location = (!OooOoO0.o00000Oo() || !OooOo00.o00000Oo()) ? null : OooOoO0.o00000oO(OooOo00, true);
    }

    /* renamed from: Wja3o2vx62 */
    public final int compareTo(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "other");
        DxDJysLV5r dxDJysLV5r = this.location;
        if (dxDJysLV5r == null) {
            return 1;
        }
        if (hISPj7KHQ7.location == null) {
            return -1;
        }
        if (comparisonStrategy == NodeLocationHolder$ComparisonStrategy.Stripe) {
            if (dxDJysLV5r.DxDJysLV5r() - hISPj7KHQ7.location.OooO0O0() <= 0.0f) {
                return -1;
            }
            if (this.location.OooO0O0() - hISPj7KHQ7.location.DxDJysLV5r() >= 0.0f) {
                return 1;
            }
        }
        if (this.layoutDirection == LayoutDirection.Ltr) {
            int i = ((this.location.OyIbF7L6XB() - hISPj7KHQ7.location.OyIbF7L6XB()) > 0.0f ? 1 : ((this.location.OyIbF7L6XB() - hISPj7KHQ7.location.OyIbF7L6XB()) == 0.0f ? 0 : -1));
            if (i != 0) {
                return i < 0 ? -1 : 1;
            }
        } else {
            int i2 = ((this.location.OooO00o() - hISPj7KHQ7.location.OooO00o()) > 0.0f ? 1 : ((this.location.OooO00o() - hISPj7KHQ7.location.OooO00o()) == 0.0f ? 0 : -1));
            if (i2 != 0) {
                return i2 < 0 ? 1 : -1;
            }
        }
        int i3 = ((this.location.OooO0O0() - hISPj7KHQ7.location.OooO0O0()) > 0.0f ? 1 : ((this.location.OooO0O0() - hISPj7KHQ7.location.OooO0O0()) == 0.0f ? 0 : -1));
        if (i3 != 0) {
            return i3 < 0 ? -1 : 1;
        }
        int i4 = ((this.location.SJowARcXwM() - hISPj7KHQ7.location.SJowARcXwM()) > 0.0f ? 1 : ((this.location.SJowARcXwM() - hISPj7KHQ7.location.SJowARcXwM()) == 0.0f ? 0 : -1));
        if (i4 != 0) {
            return i4 < 0 ? 1 : -1;
        }
        int i5 = ((this.location.OooO0o0() - hISPj7KHQ7.location.OooO0o0()) > 0.0f ? 1 : ((this.location.OooO0o0() - hISPj7KHQ7.location.OooO0o0()) == 0.0f ? 0 : -1));
        if (i5 != 0) {
            return i5 < 0 ? 1 : -1;
        }
        DxDJysLV5r OooO0OO = Wja3o2vx62.OooO0OO(C8258OooOO0.OooOo00(this.node));
        DxDJysLV5r OooO0OO2 = Wja3o2vx62.OooO0OO(C8258OooOO0.OooOo00(hISPj7KHQ7.node));
        BsUTWEAMAI OooOOo = C8258OooOO0.OooOOo(this.node, new NodeLocationHolder$compareTo$child1$1(OooO0OO));
        BsUTWEAMAI OooOOo2 = C8258OooOO0.OooOOo(hISPj7KHQ7.node, new NodeLocationHolder$compareTo$child2$1(OooO0OO2));
        return (OooOOo == null || OooOOo2 == null) ? OooOOo != null ? 1 : -1 : new HISPj7KHQ7(this.subtreeRoot, OooOOo).compareTo(new HISPj7KHQ7(hISPj7KHQ7.subtreeRoot, OooOOo2));
    }

    public final BsUTWEAMAI eyd3OXAZgV() {
        return this.node;
    }
}
