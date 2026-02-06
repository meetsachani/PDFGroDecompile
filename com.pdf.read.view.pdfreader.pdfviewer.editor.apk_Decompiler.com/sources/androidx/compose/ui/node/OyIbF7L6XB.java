package androidx.compose.ui.node;

import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.HISPj7KHQ7;
import oOOO0O0O.o0000OO.OooOo;
import oOOO0O0O.o0000OOo.C1204OooOOo;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class OyIbF7L6XB extends C1186OooOoO implements C1178OooOO0o {
    private boolean duringAlignmentLinesQuery;
    private Function1<? super OooOOOO, Unit> lastLayerBlock;
    private long lastPosition = C1492cWbN6pumKk.Zero;
    private float lastZIndex;
    private final BsUTWEAMAI layoutNode;
    private boolean measuredOnce;
    private R7N8DF4OVS outerWrapper;
    private Object parentData;
    private boolean placedOnce;

    public OyIbF7L6XB(BsUTWEAMAI bsUTWEAMAI, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.layoutNode = bsUTWEAMAI;
        this.outerWrapper = dxDJysLV5r;
    }

    public final int BsUTWEAMAI(int i) {
        Oooooo();
        return this.outerWrapper.BsUTWEAMAI(i);
    }

    public final int DxDJysLV5r(int i) {
        Oooooo();
        return this.outerWrapper.DxDJysLV5r(i);
    }

    public final int HISPj7KHQ7(int i) {
        Oooooo();
        return this.outerWrapper.HISPj7KHQ7(i);
    }

    public final int OooO00o(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "alignmentLine");
        BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        LayoutNode$LayoutState layoutNode$LayoutState = null;
        if ((Oooo != null ? Oooo.OooOooo() : null) == LayoutNode$LayoutState.Measuring) {
            this.layoutNode.OooOOo0().OooOO0(true);
        } else {
            BsUTWEAMAI Oooo2 = this.layoutNode.Oooo();
            if (Oooo2 != null) {
                layoutNode$LayoutState = Oooo2.OooOooo();
            }
            if (layoutNode$LayoutState == LayoutNode$LayoutState.LayingOut) {
                this.layoutNode.OooOOo0().OooO(true);
            }
        }
        this.duringAlignmentLinesQuery = true;
        int OooO00o = this.outerWrapper.OooO00o(hISPj7KHQ7);
        this.duringAlignmentLinesQuery = false;
        return OooO00o;
    }

    public final int OooO0oo() {
        return this.outerWrapper.OooO0oo();
    }

    public final int OooOO0o() {
        return this.outerWrapper.OooOO0o();
    }

    public final void Oooo00O(long j, float f, Function1 function1) {
        this.lastPosition = j;
        this.lastZIndex = f;
        this.lastLayerBlock = function1;
        R7N8DF4OVS o000000O = this.outerWrapper.o000000O();
        if (o000000O == null || !o000000O.o00000o0()) {
            this.placedOnce = true;
            this.layoutNode.OooOOo0().OooO0oO(false);
            ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).getSnapshotObserver().Wja3o2vx62(this.layoutNode, new OuterMeasurablePlaceable$placeAt$1(this, j, f, function1));
            return;
        }
        OoooooO(j, f, function1);
    }

    public final boolean OooooO0() {
        return this.duringAlignmentLinesQuery;
    }

    public final C1483HISPj7KHQ7 OooooOO() {
        if (this.measuredOnce) {
            return new C1483HISPj7KHQ7(OooOOO());
        }
        return null;
    }

    public final R7N8DF4OVS OooooOo() {
        return this.outerWrapper;
    }

    public final void Oooooo() {
        this.layoutNode.o0Oo0oo(false);
        BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        if (Oooo != null && this.layoutNode.OooOoOO() == LayoutNode$UsageByParent.NotUsed) {
            BsUTWEAMAI bsUTWEAMAI = this.layoutNode;
            int i = C1204OooOOo.HISPj7KHQ7[Oooo.OooOooo().ordinal()];
            bsUTWEAMAI.o000000(i != 1 ? i != 2 ? Oooo.OooOoOO() : LayoutNode$UsageByParent.InLayoutBlock : LayoutNode$UsageByParent.InMeasureBlock);
        }
    }

    public final void Oooooo0(boolean z) {
        BsUTWEAMAI Oooo;
        BsUTWEAMAI Oooo2 = this.layoutNode.Oooo();
        LayoutNode$UsageByParent OooOoOO = this.layoutNode.OooOoOO();
        if (Oooo2 != null && OooOoOO != LayoutNode$UsageByParent.NotUsed) {
            while (Oooo2.OooOoOO() == OooOoOO && (Oooo = Oooo2.Oooo()) != null) {
                Oooo2 = Oooo;
            }
            int i = C1204OooOOo.Wja3o2vx62[OooOoOO.ordinal()];
            if (i == 1) {
                Oooo2.o0Oo0oo(z);
            } else if (i == 2) {
                Oooo2.o0OOO0o(z);
            } else {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
        }
    }

    public final void OoooooO(long j, float f, Function1 function1) {
        OooOo oooOo = C1187OooOoO0.HISPj7KHQ7;
        if (function1 == null) {
            C1187OooOoO0.SJowARcXwM(this.outerWrapper, j, f);
        } else {
            C1187OooOoO0.OooO0Oo(this.outerWrapper, j, f, function1);
        }
    }

    public final void Ooooooo() {
        this.parentData = this.outerWrapper.Wja3o2vx62();
    }

    public final Object Wja3o2vx62() {
        return this.parentData;
    }

    public final C1186OooOoO cWbN6pumKk(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        if (Oooo == null) {
            this.layoutNode.o00000(LayoutNode$UsageByParent.NotUsed);
        } else if (this.layoutNode.Oooo0() == LayoutNode$UsageByParent.NotUsed || this.layoutNode.OooOOo()) {
            BsUTWEAMAI bsUTWEAMAI = this.layoutNode;
            int i = C1204OooOOo.HISPj7KHQ7[Oooo.OooOooo().ordinal()];
            if (i == 1) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else if (i == 2) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            } else {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block.Parents state is " + Oooo.OooOooo());
            }
            bsUTWEAMAI.o00000(layoutNode$UsageByParent);
        } else {
            throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + this.layoutNode.Oooo0() + ". Parent state " + Oooo.OooOooo() + '.').toString());
        }
        o0OoOo0(j);
        return this;
    }

    public final int eyd3OXAZgV(int i) {
        Oooooo();
        return this.outerWrapper.eyd3OXAZgV(i);
    }

    public final void o00O0O(R7N8DF4OVS r7n8df4ovs) {
        this.outerWrapper = r7n8df4ovs;
    }

    public final boolean o0OoOo0(long j) {
        C1208OooOo0O HISPj7KHQ7 = OooO.HISPj7KHQ7(this.layoutNode);
        BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        BsUTWEAMAI bsUTWEAMAI = this.layoutNode;
        boolean z = true;
        bsUTWEAMAI.oo0o0Oo(bsUTWEAMAI.OooOOo() || (Oooo != null && Oooo.OooOOo()));
        if (this.layoutNode.Oooo000() || !C1483HISPj7KHQ7.eyd3OXAZgV(OooOOO(), j)) {
            this.layoutNode.OooOOo0().OooO0oo(false);
            BsUTWEAMAI o000oOoO = this.layoutNode.o000oOoO();
            int OooO0Oo = o000oOoO.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = o000oOoO.OooO0OO();
                int i = 0;
                do {
                    ((BsUTWEAMAI) OooO0OO[i]).OooOOo0().OooOO0(false);
                    i++;
                } while (i < OooO0Oo);
            }
            this.measuredOnce = true;
            long OooOO0O = this.outerWrapper.OooOO0O();
            OoooOO0(j);
            this.layoutNode.o00ooo(j);
            if (C1488OyIbF7L6XB.Wja3o2vx62(this.outerWrapper.OooOO0O(), OooOO0O) && this.outerWrapper.OooOoOO() == OooOoOO() && this.outerWrapper.OooO0oO() == OooO0oO()) {
                z = false;
            }
            OoooO0O(C9591OooOO0o.eyd3OXAZgV(this.outerWrapper.OooOoOO(), this.outerWrapper.OooO0oO()));
            return z;
        }
        ((eyd3OXAZgV) HISPj7KHQ7).OooOO0(this.layoutNode);
        this.layoutNode.o0OO00O();
        return false;
    }

    public final void ooOO() {
        if (this.placedOnce) {
            Oooo00O(this.lastPosition, this.lastZIndex, this.lastLayerBlock);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
