package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.node.Wja3o2vx62;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO {
    private final C1202OooOO0o consistencyChecker;
    private boolean duringMeasureLayout;
    private long measureIteration = 1;
    private final BsUTWEAMAI onLayoutCompletedListeners = new BsUTWEAMAI(new C1207OooOo0[16]);
    private final C1205OooOOo0 onPositionedDispatcher = new C1205OooOOo0();
    private final List<androidx.compose.ui.node.BsUTWEAMAI> postponedMeasureRequests;
    private final Wja3o2vx62 relayoutNodes;
    private final androidx.compose.ui.node.BsUTWEAMAI root;
    private C1483HISPj7KHQ7 rootConstraints;

    public OooOOO(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "root");
        this.root = bsUTWEAMAI;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(OooOo00.HISPj7KHQ7());
        this.relayoutNodes = wja3o2vx62;
        ArrayList arrayList = new ArrayList();
        this.postponedMeasureRequests = arrayList;
        this.consistencyChecker = OooOo00.HISPj7KHQ7() ? new C1202OooOO0o(bsUTWEAMAI, wja3o2vx62, arrayList) : null;
    }

    public final boolean BsUTWEAMAI() {
        return !this.relayoutNodes.eyd3OXAZgV();
    }

    public final void DxDJysLV5r(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        if (!this.relayoutNodes.eyd3OXAZgV()) {
            if (!this.duringMeasureLayout) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (!bsUTWEAMAI.Oooo000()) {
                BsUTWEAMAI o000oOoO = bsUTWEAMAI.o000oOoO();
                int OooO0Oo = o000oOoO.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = o000oOoO.OooO0OO();
                    int i = 0;
                    do {
                        androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI2 = (androidx.compose.ui.node.BsUTWEAMAI) OooO0OO[i];
                        if (bsUTWEAMAI2.Oooo000() && this.relayoutNodes.BsUTWEAMAI(bsUTWEAMAI2)) {
                            OooO0O0(bsUTWEAMAI2);
                        }
                        if (!bsUTWEAMAI2.Oooo000()) {
                            DxDJysLV5r(bsUTWEAMAI2);
                        }
                        i++;
                    } while (i < OooO0Oo);
                }
                if (bsUTWEAMAI.Oooo000() && this.relayoutNodes.BsUTWEAMAI(bsUTWEAMAI)) {
                    OooO0O0(bsUTWEAMAI);
                }
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
    }

    public final void HISPj7KHQ7() {
        BsUTWEAMAI bsUTWEAMAI = this.onLayoutCompletedListeners;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                ((androidx.compose.ui.node.BsUTWEAMAI) ((C1207OooOo0) OooO0OO[i])).o00Oo0();
                i++;
            } while (i < OooO0Oo);
        }
        this.onLayoutCompletedListeners.SJowARcXwM();
    }

    public final void OooO00o(C1207OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onLayoutCompletedListeners.Wja3o2vx62(oooOo0);
    }

    public final boolean OooO0O0(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        boolean z;
        C1483HISPj7KHQ7 hISPj7KHQ7;
        if (!bsUTWEAMAI.OooooOO() && ((!bsUTWEAMAI.Oooo000() || (bsUTWEAMAI.Oooo0() != LayoutNode$UsageByParent.InMeasureBlock && !bsUTWEAMAI.OooOOo0().BsUTWEAMAI())) && !bsUTWEAMAI.OooOOo0().BsUTWEAMAI())) {
            return false;
        }
        if (bsUTWEAMAI.Oooo000()) {
            if (bsUTWEAMAI == this.root) {
                hISPj7KHQ7 = this.rootConstraints;
                C8255OooO0o0.OooOO0(hISPj7KHQ7);
            } else {
                hISPj7KHQ7 = null;
            }
            z = eyd3OXAZgV(bsUTWEAMAI, hISPj7KHQ7);
        } else {
            z = false;
        }
        if (bsUTWEAMAI.OooOooO() && bsUTWEAMAI.OooooOO()) {
            if (bsUTWEAMAI == this.root) {
                bsUTWEAMAI.oo000o();
            } else {
                bsUTWEAMAI.o0ooOoO();
            }
            this.onPositionedDispatcher.eyd3OXAZgV(bsUTWEAMAI);
            C1202OooOO0o oooOO0o = this.consistencyChecker;
            if (oooOO0o != null) {
                oooOO0o.HISPj7KHQ7();
            }
        }
        if (!this.postponedMeasureRequests.isEmpty()) {
            List<androidx.compose.ui.node.BsUTWEAMAI> list = this.postponedMeasureRequests;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI2 = list.get(i);
                if (bsUTWEAMAI2.OooooO0()) {
                    OooO0Oo(bsUTWEAMAI2, false);
                }
            }
            this.postponedMeasureRequests.clear();
        }
        return z;
    }

    public final boolean OooO0OO(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, boolean z) {
        androidx.compose.ui.node.BsUTWEAMAI Oooo;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        int i = OooOOO0.HISPj7KHQ7[bsUTWEAMAI.OooOooo().ordinal()];
        if (i == 1 || i == 2) {
            C1202OooOO0o oooOO0o = this.consistencyChecker;
            if (oooOO0o == null) {
                return false;
            }
            oooOO0o.HISPj7KHQ7();
            return false;
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else if ((bsUTWEAMAI.Oooo000() || bsUTWEAMAI.OooOooO()) && !z) {
            C1202OooOO0o oooOO0o2 = this.consistencyChecker;
            if (oooOO0o2 == null) {
                return false;
            }
            oooOO0o2.HISPj7KHQ7();
            return false;
        } else {
            bsUTWEAMAI.Oooooo0();
            if (bsUTWEAMAI.OooooOO() && (((Oooo = bsUTWEAMAI.Oooo()) == null || !Oooo.OooOooO()) && (Oooo == null || !Oooo.Oooo000()))) {
                this.relayoutNodes.HISPj7KHQ7(bsUTWEAMAI);
            }
            return !this.duringMeasureLayout;
        }
    }

    public final boolean OooO0Oo(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, boolean z) {
        androidx.compose.ui.node.BsUTWEAMAI Oooo;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        int i = OooOOO0.HISPj7KHQ7[bsUTWEAMAI.OooOooo().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.postponedMeasureRequests.add(bsUTWEAMAI);
                C1202OooOO0o oooOO0o = this.consistencyChecker;
                if (oooOO0o != null) {
                    oooOO0o.HISPj7KHQ7();
                }
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else if (!bsUTWEAMAI.Oooo000() || z) {
                bsUTWEAMAI.Oooooo();
                if ((bsUTWEAMAI.OooooOO() || (bsUTWEAMAI.Oooo000() && (bsUTWEAMAI.Oooo0() == LayoutNode$UsageByParent.InMeasureBlock || bsUTWEAMAI.OooOOo0().BsUTWEAMAI()))) && ((Oooo = bsUTWEAMAI.Oooo()) == null || !Oooo.Oooo000())) {
                    this.relayoutNodes.HISPj7KHQ7(bsUTWEAMAI);
                }
                if (!this.duringMeasureLayout) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void OooO0o0(long j) {
        C1483HISPj7KHQ7 hISPj7KHQ7 = this.rootConstraints;
        if (hISPj7KHQ7 == null ? false : C1483HISPj7KHQ7.eyd3OXAZgV(hISPj7KHQ7.OooO0Oo(), j)) {
            return;
        }
        if (!this.duringMeasureLayout) {
            this.rootConstraints = new C1483HISPj7KHQ7(j);
            this.root.Oooooo();
            this.relayoutNodes.HISPj7KHQ7(this.root);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void OyIbF7L6XB(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        this.relayoutNodes.BsUTWEAMAI(bsUTWEAMAI);
    }

    public final long R7N8DF4OVS() {
        if (this.duringMeasureLayout) {
            return this.measureIteration;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    /* JADX INFO: finally extract failed */
    public final void SJowARcXwM(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, long j) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        if (!(!bsUTWEAMAI.equals(this.root))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.root.OooooO0()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.root.OooooOO()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.duringMeasureLayout) {
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                try {
                    this.relayoutNodes.BsUTWEAMAI(bsUTWEAMAI);
                    eyd3OXAZgV(bsUTWEAMAI, new C1483HISPj7KHQ7(j));
                    if (bsUTWEAMAI.OooOooO() && bsUTWEAMAI.OooooOO()) {
                        bsUTWEAMAI.o0ooOoO();
                        this.onPositionedDispatcher.eyd3OXAZgV(bsUTWEAMAI);
                    }
                    this.duringMeasureLayout = false;
                    C1202OooOO0o oooOO0o = this.consistencyChecker;
                    if (oooOO0o != null) {
                        oooOO0o.HISPj7KHQ7();
                    }
                } catch (Throwable th) {
                    this.duringMeasureLayout = false;
                    throw th;
                }
            }
            HISPj7KHQ7();
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final void Wja3o2vx62(boolean z) {
        if (z) {
            this.onPositionedDispatcher.DxDJysLV5r(this.root);
        }
        this.onPositionedDispatcher.HISPj7KHQ7();
    }

    public final boolean cWbN6pumKk(Function0 function0) {
        boolean z;
        if (!this.root.OooooO0()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.root.OooooOO()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.duringMeasureLayout) {
            boolean z2 = false;
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                try {
                    if (!this.relayoutNodes.eyd3OXAZgV()) {
                        Wja3o2vx62 wja3o2vx62 = this.relayoutNodes;
                        z = false;
                        while (!wja3o2vx62.eyd3OXAZgV()) {
                            androidx.compose.ui.node.BsUTWEAMAI DxDJysLV5r = wja3o2vx62.DxDJysLV5r();
                            boolean OooO0O0 = OooO0O0(DxDJysLV5r);
                            if (DxDJysLV5r == this.root && OooO0O0) {
                                z = true;
                            }
                        }
                        if (function0 != null) {
                            function0.invoke();
                        }
                    } else {
                        z = false;
                    }
                    this.duringMeasureLayout = false;
                    C1202OooOO0o oooOO0o = this.consistencyChecker;
                    if (oooOO0o != null) {
                        oooOO0o.HISPj7KHQ7();
                    }
                    z2 = z;
                } catch (Throwable th) {
                    this.duringMeasureLayout = false;
                    throw th;
                }
            }
            HISPj7KHQ7();
            return z2;
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final boolean eyd3OXAZgV(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, C1483HISPj7KHQ7 hISPj7KHQ7) {
        boolean o00oO0o = hISPj7KHQ7 != null ? bsUTWEAMAI.o00oO0o(hISPj7KHQ7) : bsUTWEAMAI.o00oO0o(bsUTWEAMAI.outerMeasurablePlaceable.OooooOO());
        androidx.compose.ui.node.BsUTWEAMAI Oooo = bsUTWEAMAI.Oooo();
        if (o00oO0o && Oooo != null) {
            if (bsUTWEAMAI.Oooo0() == LayoutNode$UsageByParent.InMeasureBlock) {
                OooO0Oo(Oooo, false);
            } else if (bsUTWEAMAI.Oooo0() == LayoutNode$UsageByParent.InLayoutBlock) {
                OooO0OO(Oooo, false);
            }
        }
        return o00oO0o;
    }
}
