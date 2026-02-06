package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o0000OO.C1177OooO0oo;
import oOOO0O0O.o0000OO.C1193Oooo00O;
import oOOO0O0O.o0000OO.OooO;
import oOOO0O0O.o0000OO.OooOO0O;
import oOOO0O0O.o0000OO.Oooo000;
import oOOO0O0O.o0000Oo0.o000000O;
import oOOO0O0O.o00oO0o.C2997HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing,, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    private C3002OooO0Oo compositionContext;
    /* access modifiers changed from: private */
    public int currentIndex;
    private final Map<BsUTWEAMAI, C1177OooO0oo> nodeToNodeState = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final Map<Object, BsUTWEAMAI> precomposeMap = new LinkedHashMap();
    /* access modifiers changed from: private */
    public int precomposedCount;
    /* access modifiers changed from: private */
    public int reusableCount;
    private final Oooo000 reusableSlotIdsSet = new Oooo000();
    /* access modifiers changed from: private */
    public final BsUTWEAMAI root;
    /* access modifiers changed from: private */
    public final OooO scope = new OooO(this);
    private final Map<Object, BsUTWEAMAI> slotIdToNode = new LinkedHashMap();
    private C1193Oooo00O slotReusePolicy;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, C1193Oooo00O oooo00O) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "root");
        C8255OooO0o0.OooOOO0(oooo00O, "slotReusePolicy");
        this.root = bsUTWEAMAI;
        this.slotReusePolicy = oooo00O;
    }

    public final List OooO(Object obj, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "content");
        OooO0o0();
        LayoutNode$LayoutState OooOooo = this.root.OooOooo();
        if (OooOooo == LayoutNode$LayoutState.Measuring || OooOooo == LayoutNode$LayoutState.LayingOut) {
            Map<Object, BsUTWEAMAI> map = this.slotIdToNode;
            BsUTWEAMAI bsUTWEAMAI = map.get(obj);
            if (bsUTWEAMAI == null) {
                bsUTWEAMAI = this.precomposeMap.remove(obj);
                if (bsUTWEAMAI != null) {
                    int i = this.precomposedCount;
                    if (i > 0) {
                        this.precomposedCount = i - 1;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else {
                    bsUTWEAMAI = OooOO0O(obj);
                    if (bsUTWEAMAI == null) {
                        int i2 = this.currentIndex;
                        BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(true);
                        BsUTWEAMAI bsUTWEAMAI3 = this.root;
                        bsUTWEAMAI3.ignoreRemeasureRequests = true;
                        this.root.OoooOoO(i2, bsUTWEAMAI2);
                        bsUTWEAMAI3.ignoreRemeasureRequests = false;
                        bsUTWEAMAI = bsUTWEAMAI2;
                    }
                }
                map.put(obj, bsUTWEAMAI);
            }
            BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI;
            int indexOf = this.root.OooOo0o().indexOf(bsUTWEAMAI4);
            int i3 = this.currentIndex;
            if (indexOf >= i3) {
                if (i3 != indexOf) {
                    OooO0o(indexOf, i3, 1);
                }
                this.currentIndex++;
                OooOO0(bsUTWEAMAI4, obj, function2);
                return bsUTWEAMAI4.OooOOoo();
            }
            throw new IllegalArgumentException("Key " + obj + " was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
        }
        throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks".toString());
    }

    public final OooOO0O OooO00o(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "block");
        return new OooOO0O(this, function2, this.NoIntrinsicsMessage);
    }

    public final void OooO0O0() {
        BsUTWEAMAI bsUTWEAMAI = this.root;
        bsUTWEAMAI.ignoreRemeasureRequests = true;
        for (C1177OooO0oo Wja3o2vx62 : this.nodeToNodeState.values()) {
            C3001OooO0OO Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62();
            if (Wja3o2vx622 != null) {
                Wja3o2vx622.dispose();
            }
        }
        this.root.o0ooOO0();
        bsUTWEAMAI.ignoreRemeasureRequests = false;
        this.nodeToNodeState.clear();
        this.slotIdToNode.clear();
        this.precomposedCount = 0;
        this.reusableCount = 0;
        this.precomposeMap.clear();
        OooO0o0();
    }

    public final void OooO0OO(int i) {
        this.reusableCount = 0;
        int size = (this.root.OooOo0o().size() - this.precomposedCount) - 1;
        if (i <= size) {
            this.reusableSlotIdsSet.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    Oooo000 oooo000 = this.reusableSlotIdsSet;
                    C1177OooO0oo oooO0oo = this.nodeToNodeState.get((BsUTWEAMAI) this.root.OooOo0o().get(i2));
                    C8255OooO0o0.OooOO0(oooO0oo);
                    oooo000.HISPj7KHQ7(oooO0oo.BsUTWEAMAI());
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
            this.slotReusePolicy.Wja3o2vx62(this.reusableSlotIdsSet);
            while (size >= i) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.root.OooOo0o().get(size);
                C1177OooO0oo oooO0oo2 = this.nodeToNodeState.get(bsUTWEAMAI);
                C8255OooO0o0.OooOO0(oooO0oo2);
                C1177OooO0oo oooO0oo3 = oooO0oo2;
                Object BsUTWEAMAI = oooO0oo3.BsUTWEAMAI();
                if (this.reusableSlotIdsSet.contains(BsUTWEAMAI)) {
                    bsUTWEAMAI.o00000(LayoutNode$UsageByParent.NotUsed);
                    this.reusableCount++;
                    oooO0oo3.R7N8DF4OVS(false);
                } else {
                    BsUTWEAMAI bsUTWEAMAI2 = this.root;
                    bsUTWEAMAI2.ignoreRemeasureRequests = true;
                    this.nodeToNodeState.remove(bsUTWEAMAI);
                    C3001OooO0OO Wja3o2vx62 = oooO0oo3.Wja3o2vx62();
                    if (Wja3o2vx62 != null) {
                        Wja3o2vx62.dispose();
                    }
                    this.root.o0ooOOo(size, 1);
                    bsUTWEAMAI2.ignoreRemeasureRequests = false;
                }
                this.slotIdToNode.remove(BsUTWEAMAI);
                size--;
            }
        }
        OooO0o0();
    }

    public final void OooO0Oo() {
        for (Map.Entry<BsUTWEAMAI, C1177OooO0oo> value : this.nodeToNodeState.entrySet()) {
            ((C1177OooO0oo) value.getValue()).OyIbF7L6XB(true);
        }
        if (!this.root.Oooo000()) {
            this.root.o0Oo0oo(false);
        }
    }

    public final void OooO0o(int i, int i2, int i3) {
        BsUTWEAMAI bsUTWEAMAI = this.root;
        bsUTWEAMAI.ignoreRemeasureRequests = true;
        this.root.o0OoOo0(i, i2, i3);
        bsUTWEAMAI.ignoreRemeasureRequests = false;
    }

    public final void OooO0o0() {
        if (this.nodeToNodeState.size() != this.root.OooOo0o().size()) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.size() + ") and the children count on the SubcomposeLayout (" + this.root.OooOo0o().size() + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        } else if ((this.root.OooOo0o().size() - this.reusableCount) - this.precomposedCount < 0) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + this.root.OooOo0o().size() + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount).toString());
        } else if (this.precomposeMap.size() != this.precomposedCount) {
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.size()).toString());
        }
    }

    public final void OooO0oO(C3002OooO0Oo oooO0Oo) {
        this.compositionContext = oooO0Oo;
    }

    public final void OooO0oo(C1193Oooo00O oooo00O) {
        C8255OooO0o0.OooOOO0(oooo00O, "value");
        if (this.slotReusePolicy != oooo00O) {
            this.slotReusePolicy = oooo00O;
            OooO0OO(0);
        }
    }

    public final void OooOO0(BsUTWEAMAI bsUTWEAMAI, Object obj, Function2 function2) {
        SJowARcXwM OooO0OO;
        Map<BsUTWEAMAI, C1177OooO0oo> map = this.nodeToNodeState;
        C1177OooO0oo oooO0oo = map.get(bsUTWEAMAI);
        if (oooO0oo == null) {
            oooO0oo = new C1177OooO0oo(obj, eyd3OXAZgV.HISPj7KHQ7);
            map.put(bsUTWEAMAI, oooO0oo);
        }
        C1177OooO0oo oooO0oo2 = oooO0oo;
        C3001OooO0OO Wja3o2vx62 = oooO0oo2.Wja3o2vx62();
        boolean BsUTWEAMAI = Wja3o2vx62 != null ? Wja3o2vx62.BsUTWEAMAI() : true;
        if (oooO0oo2.eyd3OXAZgV() != function2 || BsUTWEAMAI || oooO0oo2.DxDJysLV5r()) {
            oooO0oo2.SJowARcXwM(function2);
            SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
            try {
                OooO0OO = OooOO0.OooO0OO();
                BsUTWEAMAI bsUTWEAMAI2 = this.root;
                bsUTWEAMAI2.ignoreRemeasureRequests = true;
                Function2 eyd3OXAZgV = oooO0oo2.eyd3OXAZgV();
                C3001OooO0OO Wja3o2vx622 = oooO0oo2.Wja3o2vx62();
                C3002OooO0Oo oooO0Oo = this.compositionContext;
                if (oooO0Oo != null) {
                    HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(-34810602, new LayoutNodeSubcompositionsState$subcompose$2$1$1(oooO0oo2, eyd3OXAZgV), true);
                    if (Wja3o2vx622 == null || Wja3o2vx622.isDisposed()) {
                        int i = o000000O.HISPj7KHQ7;
                        Wja3o2vx622 = new C3005OooO0oO(oooO0Oo, new C2997HISPj7KHQ7(bsUTWEAMAI));
                    }
                    Wja3o2vx622.Wja3o2vx62(hISPj7KHQ7);
                    oooO0oo2.cWbN6pumKk(Wja3o2vx622);
                    bsUTWEAMAI2.ignoreRemeasureRequests = false;
                    Unit unit = Unit.INSTANCE;
                    SJowARcXwM.OooOO0(OooO0OO);
                    OooOO0.DxDJysLV5r();
                    oooO0oo2.OyIbF7L6XB(false);
                    return;
                }
                throw new IllegalStateException("parent composition reference not set".toString());
            } catch (Throwable th) {
                OooOO0.DxDJysLV5r();
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.compose.ui.node.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.compose.ui.node.BsUTWEAMAI OooOO0O(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.reusableCount
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r9.root
            java.util.List r0 = r0.OooOo0o()
            int r0 = r0.size()
            int r2 = r9.precomposedCount
            int r0 = r0 - r2
            int r2 = r9.reusableCount
            int r2 = r0 - r2
            r3 = 1
            int r0 = r0 - r3
            r4 = r0
        L_0x001a:
            r5 = -1
            if (r4 < r2) goto L_0x0043
            androidx.compose.ui.node.BsUTWEAMAI r6 = r9.root
            java.util.List r6 = r6.OooOo0o()
            java.lang.Object r6 = r6.get(r4)
            androidx.compose.ui.node.BsUTWEAMAI r6 = (androidx.compose.ui.node.BsUTWEAMAI) r6
            java.util.Map<androidx.compose.ui.node.BsUTWEAMAI, oOOO0O0O.o0000OO.OooO0oo> r7 = r9.nodeToNodeState
            java.lang.Object r6 = r7.get(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            oOOO0O0O.o0000OO.OooO0oo r6 = (oOOO0O0O.o0000OO.C1177OooO0oo) r6
            java.lang.Object r6 = r6.BsUTWEAMAI()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r10)
            if (r6 == 0) goto L_0x0040
            r6 = r4
            goto L_0x0044
        L_0x0040:
            int r4 = r4 + -1
            goto L_0x001a
        L_0x0043:
            r6 = r5
        L_0x0044:
            if (r6 != r5) goto L_0x0075
        L_0x0046:
            if (r0 < r2) goto L_0x0074
            androidx.compose.ui.node.BsUTWEAMAI r4 = r9.root
            java.util.List r4 = r4.OooOo0o()
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.ui.node.BsUTWEAMAI r4 = (androidx.compose.ui.node.BsUTWEAMAI) r4
            java.util.Map<androidx.compose.ui.node.BsUTWEAMAI, oOOO0O0O.o0000OO.OooO0oo> r7 = r9.nodeToNodeState
            java.lang.Object r4 = r7.get(r4)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            oOOO0O0O.o0000OO.OooO0oo r4 = (oOOO0O0O.o0000OO.C1177OooO0oo) r4
            oOOO0O0O.o0000OO.Oooo00O r7 = r9.slotReusePolicy
            java.lang.Object r8 = r4.BsUTWEAMAI()
            boolean r7 = r7.eyd3OXAZgV(r10, r8)
            if (r7 == 0) goto L_0x0071
            r4.OooO00o(r10)
            r4 = r0
            r6 = r4
            goto L_0x0075
        L_0x0071:
            int r0 = r0 + -1
            goto L_0x0046
        L_0x0074:
            r4 = r0
        L_0x0075:
            if (r6 != r5) goto L_0x0078
            goto L_0x00c4
        L_0x0078:
            if (r4 == r2) goto L_0x007d
            r9.OooO0o(r4, r2, r3)
        L_0x007d:
            int r10 = r9.reusableCount
            int r10 = r10 + r5
            r9.reusableCount = r10
            androidx.compose.ui.node.BsUTWEAMAI r10 = r9.root
            java.util.List r10 = r10.OooOo0o()
            java.lang.Object r10 = r10.get(r2)
            r1 = r10
            androidx.compose.ui.node.BsUTWEAMAI r1 = (androidx.compose.ui.node.BsUTWEAMAI) r1
            java.util.Map<androidx.compose.ui.node.BsUTWEAMAI, oOOO0O0O.o0000OO.OooO0oo> r10 = r9.nodeToNodeState
            java.lang.Object r10 = r10.get(r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            oOOO0O0O.o0000OO.OooO0oo r10 = (oOOO0O0O.o0000OO.C1177OooO0oo) r10
            r10.R7N8DF4OVS(r3)
            java.lang.Object r10 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()
            monitor-enter(r10)
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot     // Catch:{ all -> 0x00bc }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x00bc }
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r0 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r0     // Catch:{ all -> 0x00bc }
            oOOO0O0O.OoooOo0.OooOO0O r0 = r0.OooOo0()     // Catch:{ all -> 0x00bc }
            r2 = 0
            if (r0 == 0) goto L_0x00ba
            boolean r0 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x00bc }
            if (r0 != r3) goto L_0x00ba
            goto L_0x00be
        L_0x00ba:
            r3 = r2
            goto L_0x00be
        L_0x00bc:
            r0 = move-exception
            goto L_0x00c5
        L_0x00be:
            monitor-exit(r10)
            if (r3 == 0) goto L_0x00c4
            androidx.compose.runtime.snapshots.eyd3OXAZgV.HISPj7KHQ7()
        L_0x00c4:
            return r1
        L_0x00c5:
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.R7N8DF4OVS.OooOO0O(java.lang.Object):androidx.compose.ui.node.BsUTWEAMAI");
    }
}
