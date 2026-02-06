package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0774OooO0OO;
import oOOO0O0O.OoooOo0.C0780OooOO0;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.OoooOo0.C0786OooOOOo;
import oOOO0O0O.OoooOo0.C0788OooOOo0;
import oOOO0O0O.OoooOo0.C0797cWbN6pumKk;
import oOOO0O0O.o00oO0O.C2960HISPj7KHQ7;
import oOOO0O0O.o00oO0O.C2987Wja3o2vx62;
import oOOO0O0O.o00oO0O.C2989eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C2997HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2998OooO;
import oOOO0O0O.o00oO0o.C2999OooO00o;
import oOOO0O0O.o00oO0o.C3000OooO0O0;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3009OooOO0o;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.o00oO0o.C3024OooOoOO;
import oOOO0O0O.o00oO0o.C3025OooOoo;
import oOOO0O0O.o00oO0o.C3027OooOooO;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.C3041OoooO0O;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.C3056Ooooooo;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3059SJowARcXwM;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3065o00000o0;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.o00oO0o.C3071ooOO;
import oOOO0O0O.o00oO0o.Oooo000;
import oOOO0O0O.o00oO0o.o00000O0;
import oOOO0O0O.o00oO0o.o00O0O;
import oOOO0O0O.o00oO0o.o0O0O00;
import oOOO0O0O.o0O0O00.BsUTWEAMAI;
import oOOO0O0O.o0ooOO0.HISPj7KHQ7;
import oOOO0O0O.o0ooOO0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class DxDJysLV5r implements C3061cWbN6pumKk {
    private final Set<C3055OoooooO> abandonSet;
    private final C2996DxDJysLV5r applier;
    /* access modifiers changed from: private */
    public final C2987Wja3o2vx62 changeListWriter;
    private C2960HISPj7KHQ7 changes;
    /* access modifiers changed from: private */
    public int childrenComposing;
    private final C3013OooOOOo composition;
    private int compositionToken;
    private int compoundKeyHash;
    private C2960HISPj7KHQ7 deferredChanges;
    private final C2999OooO00o derivedStateObserver;
    private final C3025OooOoo entersStack = new C3025OooOoo();
    private boolean forceRecomposeScopes;
    private boolean forciblyRecompose;
    private int groupNodeCount;
    private C3060Wja3o2vx62 insertAnchor;
    private C2989eyd3OXAZgV insertFixups;
    private o00O0O insertTable;
    private boolean inserting;
    private final o00000O0 invalidateStack;
    private final List<C3027OooOooO> invalidations = new ArrayList();
    private boolean isComposing;
    private boolean isDisposed;
    private C2960HISPj7KHQ7 lateChanges;
    /* access modifiers changed from: private */
    public int[] nodeCountOverrides;
    private C0774OooO0OO nodeCountVirtualOverrides;
    private boolean nodeExpected;
    private int nodeIndex;
    /* access modifiers changed from: private */
    public final C3002OooO0Oo parentContext;
    private C3041OoooO0O parentProvider = BsUTWEAMAI.Empty;
    private final C3025OooOoo parentStateStack = new C3025OooOoo();
    private OooO0OO pending;
    private final o00000O0 pendingStack = new o00000O0();
    private C3041OoooO0O providerCache;
    /* access modifiers changed from: private */
    public HISPj7KHQ7 providerUpdates;
    private boolean providersInvalid;
    private final C3025OooOoo providersInvalidStack = new C3025OooOoo();
    private int rGroupIndex;
    private C3071ooOO reader;
    private boolean reusing;
    private int reusingGroup = -1;
    /* access modifiers changed from: private */
    public final o00O0O slotTable;
    private boolean sourceMarkersEnabled;
    private C3066o00o0O writer;
    private boolean writerHasAProvider;

    /* JADX INFO: finally extract failed */
    public DxDJysLV5r(C2997HISPj7KHQ7 hISPj7KHQ7, C3002OooO0Oo oooO0Oo, o00O0O o00o0o, C0780OooOO0 oooOO0, C2960HISPj7KHQ7 hISPj7KHQ72, C2960HISPj7KHQ7 hISPj7KHQ73, C3013OooOOOo oooOOOo) {
        this.applier = hISPj7KHQ7;
        this.parentContext = oooO0Oo;
        this.slotTable = o00o0o;
        this.abandonSet = oooOO0;
        this.changes = hISPj7KHQ72;
        this.lateChanges = hISPj7KHQ73;
        this.composition = oooOOOo;
        this.sourceMarkersEnabled = oooO0Oo.BsUTWEAMAI() || oooO0Oo.eyd3OXAZgV();
        this.derivedStateObserver = new C2999OooO00o(this);
        this.invalidateStack = new o00000O0();
        C3071ooOO OooOO0o = o00o0o.OooOO0o();
        OooOO0o.DxDJysLV5r();
        this.reader = OooOO0o;
        o00O0O o00o0o2 = new o00O0O();
        if (oooO0Oo.BsUTWEAMAI()) {
            o00o0o2.SJowARcXwM();
        }
        if (oooO0Oo.eyd3OXAZgV()) {
            o00o0o2.cWbN6pumKk();
        }
        this.insertTable = o00o0o2;
        C3066o00o0O OooOOO0 = o00o0o2.OooOOO0();
        OooOOO0.OooOO0o(true);
        this.writer = OooOOO0;
        this.changeListWriter = new C2987Wja3o2vx62(this, this.changes);
        C3071ooOO OooOO0o2 = this.insertTable.OooOO0o();
        try {
            C3060Wja3o2vx62 HISPj7KHQ7 = OooOO0o2.HISPj7KHQ7(0);
            OooOO0o2.DxDJysLV5r();
            this.insertAnchor = HISPj7KHQ7;
            this.insertFixups = new C2989eyd3OXAZgV();
        } catch (Throwable th) {
            OooOO0o2.DxDJysLV5r();
            throw th;
        }
    }

    public static final int Oooooo(DxDJysLV5r dxDJysLV5r, int i, boolean z, int i2) {
        C2987Wja3o2vx62 wja3o2vx62;
        C2960HISPj7KHQ7 OooO0O0;
        C3071ooOO oooo = dxDJysLV5r.reader;
        if (oooo.OooOo0o(i)) {
            int OooOo00 = oooo.OooOo00(i);
            Object OooOo0 = oooo.OooOo0(i);
            if (OooOo00 == 206 && C8255OooO0o0.OooO0o(OooOo0, C3000OooO0O0.OooO0O0())) {
                Object OooOOoo = oooo.OooOOoo(i, 0);
                C3059SJowARcXwM sJowARcXwM = OooOOoo instanceof C3059SJowARcXwM ? (C3059SJowARcXwM) OooOOoo : null;
                if (sJowARcXwM != null) {
                    for (DxDJysLV5r dxDJysLV5r2 : sJowARcXwM.eyd3OXAZgV().OooOO0()) {
                        if (dxDJysLV5r2.slotTable.OooO00o()) {
                            C2960HISPj7KHQ7 hISPj7KHQ7 = new C2960HISPj7KHQ7();
                            dxDJysLV5r2.deferredChanges = hISPj7KHQ7;
                            C3071ooOO OooOO0o = dxDJysLV5r2.slotTable.OooOO0o();
                            try {
                                dxDJysLV5r2.reader = OooOO0o;
                                wja3o2vx62 = dxDJysLV5r2.changeListWriter;
                                OooO0O0 = wja3o2vx62.OooO0O0();
                                wja3o2vx62.OooOo0o(hISPj7KHQ7);
                                dxDJysLV5r2.Oooooo0(0);
                                dxDJysLV5r2.changeListWriter.OooOOo0();
                                wja3o2vx62.OooOo0o(OooO0O0);
                                Unit unit = Unit.INSTANCE;
                                OooOO0o.DxDJysLV5r();
                            } catch (Throwable th) {
                                OooOO0o.DxDJysLV5r();
                                throw th;
                            }
                        }
                        dxDJysLV5r.parentContext.OooO0o0(dxDJysLV5r2.composition);
                    }
                }
                return oooo.OooOooO(i);
            } else if (oooo.OooOoOO(i)) {
                return 1;
            } else {
                return oooo.OooOooO(i);
            }
        } else if (oooo.BsUTWEAMAI(i)) {
            int OooOo0O = oooo.OooOo0O(i) + i;
            int i3 = 0;
            for (int i4 = i + 1; i4 < OooOo0O; i4 += oooo.OooOo0O(i4)) {
                boolean OooOoOO = oooo.OooOoOO(i4);
                if (OooOoOO) {
                    dxDJysLV5r.changeListWriter.OooOOOO();
                    dxDJysLV5r.changeListWriter.OooO(oooo.OooOoo(i4));
                }
                i3 += Oooooo(dxDJysLV5r, i4, OooOoOO || z, OooOoOO ? 0 : i2 + i3);
                if (OooOoOO) {
                    dxDJysLV5r.changeListWriter.OooOOOO();
                    dxDJysLV5r.changeListWriter.OooOOO0();
                }
            }
            if (oooo.OooOoOO(i)) {
                return 1;
            }
            return i3;
        } else if (oooo.OooOoOO(i)) {
            return 1;
        } else {
            return oooo.OooOooO(i);
        }
    }

    public final void HISPj7KHQ7() {
        OooOO0O();
        this.pendingStack.HISPj7KHQ7();
        this.parentStateStack.HISPj7KHQ7();
        this.entersStack.HISPj7KHQ7();
        this.providersInvalidStack.HISPj7KHQ7();
        this.providerUpdates = null;
        this.insertFixups.Wja3o2vx62();
        this.compoundKeyHash = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.forciblyRecompose = false;
        this.reusingGroup = -1;
        if (!this.reader.OyIbF7L6XB()) {
            this.reader.DxDJysLV5r();
        }
        if (!this.writer.OooOo0O()) {
            Oooo000();
        }
    }

    public final boolean OooO(Object obj) {
        if (OoooOOO() == obj) {
            return false;
        }
        o000000O(obj);
        return true;
    }

    public final void OooO0O0(Object obj, Function2 function2) {
        if (this.inserting) {
            this.insertFixups.cWbN6pumKk(obj, function2);
        } else {
            this.changeListWriter.OooOooO(obj, function2);
        }
    }

    public final C3057OyIbF7L6XB OooO0OO() {
        o00Oo0(206, C3000OooO0O0.OooO0O0());
        if (this.inserting) {
            C3066o00o0O.Oooo0oo(this.writer);
        }
        Object OoooOOO = OoooOOO();
        C3009OooOO0o oooOO0o = null;
        C3059SJowARcXwM sJowARcXwM = OoooOOO instanceof C3059SJowARcXwM ? (C3059SJowARcXwM) OoooOOO : null;
        if (sJowARcXwM == null) {
            int i = this.compoundKeyHash;
            boolean z = this.forceRecomposeScopes;
            boolean z2 = this.sourceMarkersEnabled;
            C3013OooOOOo oooOOOo = this.composition;
            C3005OooO0oO oooO0oO = oooOOOo instanceof C3005OooO0oO ? (C3005OooO0oO) oooOOOo : null;
            if (oooO0oO != null) {
                oooOO0o = oooO0oO.OooOO0();
            }
            sJowARcXwM = new C3059SJowARcXwM(new C3057OyIbF7L6XB(this, i, z, z2, oooOO0o));
            o000000O(sJowARcXwM);
        }
        sJowARcXwM.eyd3OXAZgV().OooOO0O(OooOOo0());
        OooOo(false);
        return sJowARcXwM.eyd3OXAZgV();
    }

    public final boolean OooO0Oo(float f) {
        Object OoooOOO = OoooOOO();
        if ((OoooOOO instanceof Float) && f == ((Number) OoooOOO).floatValue()) {
            return false;
        }
        o000000O(Float.valueOf(f));
        return true;
    }

    public final boolean OooO0o(long j) {
        Object OoooOOO = OoooOOO();
        if ((OoooOOO instanceof Long) && j == ((Number) OoooOOO).longValue()) {
            return false;
        }
        o000000O(Long.valueOf(j));
        return true;
    }

    public final boolean OooO0o0(int i) {
        Object OoooOOO = OoooOOO();
        if ((OoooOOO instanceof Integer) && i == ((Number) OoooOOO).intValue()) {
            return false;
        }
        o000000O(Integer.valueOf(i));
        return true;
    }

    public final boolean OooO0oO(Object obj) {
        if (C8255OooO0o0.OooO0o(OoooOOO(), obj)) {
            return false;
        }
        o000000O(obj);
        return true;
    }

    public final boolean OooO0oo(boolean z) {
        Object OoooOOO = OoooOOO();
        if ((OoooOOO instanceof Boolean) && z == ((Boolean) OoooOOO).booleanValue()) {
            return false;
        }
        o000000O(Boolean.valueOf(z));
        return true;
    }

    public final void OooOO0() {
        this.providerUpdates = null;
    }

    public final void OooOO0O() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compoundKeyHash = 0;
        this.nodeExpected = false;
        this.changeListWriter.OooOo0O();
        this.invalidateStack.HISPj7KHQ7();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    public final void OooOO0o() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.SJowARcXwM();
        this.insertTable.SJowARcXwM();
        this.writer.o0ooOoO();
    }

    public final int OooOOO(int i, int i2, int i3, int i4) {
        int i5;
        Object OooOOo0;
        if (i == i3) {
            return i4;
        }
        C3071ooOO oooo = this.reader;
        if (oooo.OooOo(i)) {
            Object OooOo0 = oooo.OooOo0(i);
            i5 = OooOo0 != null ? OooOo0 instanceof Enum ? ((Enum) OooOo0).ordinal() : OooOo0.hashCode() : 0;
        } else {
            int OooOo00 = oooo.OooOo00(i);
            if (OooOo00 == 207 && (OooOOo0 = oooo.OooOOo0(i)) != null && !OooOOo0.equals(C3058R7N8DF4OVS.HISPj7KHQ7())) {
                OooOo00 = OooOOo0.hashCode();
            }
            i5 = OooOo00;
        }
        if (i5 == 126665345) {
            return i5;
        }
        int OooOooo = this.reader.OooOooo(i);
        if (OooOooo != i3) {
            i4 = OooOOO(OooOooo, OoooOo0(OooOooo), i3, i4);
        }
        if (this.reader.OooOo(i)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ i5, 3) ^ i2;
    }

    public final void OooOOO0(R7N8DF4OVS r7n8df4ovs, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        if (this.changes.DxDJysLV5r()) {
            OooOo0(r7n8df4ovs, hISPj7KHQ7);
        } else {
            C3000OooO0O0.DxDJysLV5r("Expected applyChanges() to have been called");
            throw null;
        }
    }

    public final Object OooOOOO(C2998OooO oooO) {
        return oOOO0O0O.o0000O0.DxDJysLV5r.OooOo(OooOOo0(), oooO);
    }

    public final void OooOOOo(Function0 function0) {
        if (this.nodeExpected) {
            this.nodeExpected = false;
            if (this.inserting) {
                int BsUTWEAMAI = this.parentStateStack.BsUTWEAMAI();
                C3066o00o0O o00o0o = this.writer;
                C3060Wja3o2vx62 OooO0oo = o00o0o.OooO0oo(o00o0o.OooOoO0());
                this.groupNodeCount++;
                this.insertFixups.eyd3OXAZgV(function0, BsUTWEAMAI, OooO0oo);
                return;
            }
            C3000OooO0O0.DxDJysLV5r("createNode() can only be called when inserting");
            throw null;
        }
        C3000OooO0O0.DxDJysLV5r("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    public final void OooOOo(boolean z) {
        if (this.groupNodeCount != 0) {
            C3000OooO0O0.DxDJysLV5r("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        } else if (this.inserting) {
        } else {
            if (!z) {
                this.groupNodeCount = this.reader.OooOOO0();
                this.reader.Oooo0();
                return;
            }
            int OooO0O0 = this.reader.OooO0O0();
            int OooO00o = this.reader.OooO00o();
            this.changeListWriter.DxDJysLV5r();
            C3000OooO0O0.Wja3o2vx62(OooO0O0, OooO00o, this.invalidations);
            this.reader.Oooo0();
        }
    }

    public final C3041OoooO0O OooOOo0() {
        C3041OoooO0O ooooO0O;
        C3041OoooO0O ooooO0O2;
        C3041OoooO0O ooooO0O3 = this.providerCache;
        if (ooooO0O3 != null) {
            return ooooO0O3;
        }
        int OooOO0o = this.reader.OooOO0o();
        if (this.inserting && this.writerHasAProvider) {
            int OooOoO0 = this.writer.OooOoO0();
            while (OooOoO0 > 0) {
                if (this.writer.OooOooo(OooOoO0) != 202 || !C8255OooO0o0.OooO0o(this.writer.Oooo000(OooOoO0), C3000OooO0O0.cWbN6pumKk())) {
                    OooOoO0 = this.writer.OoooOOO(OooOoO0);
                } else {
                    Object OooOoo = this.writer.OooOoo(OooOoO0);
                    C8255OooO0o0.OooOO0O(OooOoo, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    C3041OoooO0O ooooO0O4 = (C3041OoooO0O) OooOoo;
                    this.providerCache = ooooO0O4;
                    return ooooO0O4;
                }
            }
        }
        if (this.reader.OooOOOO() > 0) {
            while (OooOO0o > 0) {
                if (this.reader.OooOo00(OooOO0o) != 202 || !C8255OooO0o0.OooO0o(this.reader.OooOo0(OooOO0o), C3000OooO0O0.cWbN6pumKk())) {
                    OooOO0o = this.reader.OooOooo(OooOO0o);
                } else {
                    HISPj7KHQ7 hISPj7KHQ7 = this.providerUpdates;
                    if (hISPj7KHQ7 == null || (ooooO0O2 = (C3041OoooO0O) hISPj7KHQ7.HISPj7KHQ7(OooOO0o)) == null) {
                        Object OooOOo0 = this.reader.OooOOo0(OooOO0o);
                        C8255OooO0o0.OooOO0O(OooOOo0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        ooooO0O = (C3041OoooO0O) OooOOo0;
                    } else {
                        ooooO0O = ooooO0O2;
                    }
                    this.providerCache = ooooO0O;
                    return ooooO0O;
                }
            }
        }
        C3041OoooO0O ooooO0O5 = this.parentProvider;
        this.providerCache = ooooO0O5;
        return ooooO0O5;
    }

    public final void OooOOoo() {
        this.reusing = false;
    }

    public final void OooOo(boolean z) {
        HashSet hashSet;
        List list;
        int hashCode;
        int hashCode2;
        int cWbN6pumKk = this.parentStateStack.cWbN6pumKk() - 1;
        if (this.inserting) {
            int OooOoO0 = this.writer.OooOoO0();
            int OooOooo = this.writer.OooOooo(OooOoO0);
            Object Oooo000 = this.writer.Oooo000(OooOoO0);
            Object OooOoo = this.writer.OooOoo(OooOoO0);
            if (Oooo000 != null) {
                hashCode2 = Integer.hashCode(Oooo000 instanceof Enum ? ((Enum) Oooo000).ordinal() : Oooo000.hashCode()) ^ Integer.rotateRight(this.compoundKeyHash, 3);
            } else if (OooOoo == null || OooOooo != 207 || OooOoo.equals(C3058R7N8DF4OVS.HISPj7KHQ7())) {
                hashCode2 = Integer.rotateRight(cWbN6pumKk ^ this.compoundKeyHash, 3) ^ Integer.hashCode(OooOooo);
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(cWbN6pumKk ^ this.compoundKeyHash, 3) ^ Integer.hashCode(OooOoo.hashCode()), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(hashCode2, 3);
        } else {
            int OooOO0o = this.reader.OooOO0o();
            int OooOo00 = this.reader.OooOo00(OooOO0o);
            Object OooOo0 = this.reader.OooOo0(OooOO0o);
            Object OooOOo0 = this.reader.OooOOo0(OooOO0o);
            if (OooOo0 != null) {
                hashCode = Integer.hashCode(OooOo0 instanceof Enum ? ((Enum) OooOo0).ordinal() : OooOo0.hashCode()) ^ Integer.rotateRight(this.compoundKeyHash, 3);
            } else if (OooOOo0 == null || OooOo00 != 207 || OooOOo0.equals(C3058R7N8DF4OVS.HISPj7KHQ7())) {
                hashCode = Integer.rotateRight(cWbN6pumKk ^ this.compoundKeyHash, 3) ^ Integer.hashCode(OooOo00);
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(cWbN6pumKk ^ this.compoundKeyHash, 3) ^ Integer.hashCode(OooOOo0.hashCode()), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(hashCode, 3);
        }
        int i = this.groupNodeCount;
        OooO0OO oooO0OO = this.pending;
        if (oooO0OO != null && oooO0OO.Wja3o2vx62().size() > 0) {
            List Wja3o2vx62 = oooO0OO.Wja3o2vx62();
            List BsUTWEAMAI = oooO0OO.BsUTWEAMAI();
            HashSet hashSet2 = new HashSet(BsUTWEAMAI.size());
            int size = BsUTWEAMAI.size();
            for (int i2 = 0; i2 < size; i2++) {
                hashSet2.add(BsUTWEAMAI.get(i2));
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = BsUTWEAMAI.size();
            int size3 = Wja3o2vx62.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < size3) {
                Oooo000 oooo000 = (Oooo000) Wja3o2vx62.get(i3);
                if (!hashSet2.contains(oooo000)) {
                    this.changeListWriter.OooOo00(oooO0OO.DxDJysLV5r() + oooO0OO.R7N8DF4OVS(oooo000), oooo000.eyd3OXAZgV());
                    oooO0OO.OooO0Oo(oooo000.Wja3o2vx62(), 0);
                    this.changeListWriter.OooOO0O(oooo000.Wja3o2vx62());
                    this.reader.Oooo000(oooo000.Wja3o2vx62());
                    Oooooo0(this.reader.OooO0O0());
                    this.changeListWriter.OooOOoo();
                    this.reader.Oooo00o();
                    hashSet = hashSet2;
                    C3000OooO0O0.Wja3o2vx62(oooo000.Wja3o2vx62(), this.reader.OooOo0O(oooo000.Wja3o2vx62()) + oooo000.Wja3o2vx62(), this.invalidations);
                } else {
                    hashSet = hashSet2;
                    if (!linkedHashSet.contains(oooo000)) {
                        if (i4 < size2) {
                            Oooo000 oooo0002 = (Oooo000) BsUTWEAMAI.get(i4);
                            if (oooo0002 != oooo000) {
                                int R7N8DF4OVS = oooO0OO.R7N8DF4OVS(oooo0002);
                                linkedHashSet.add(oooo0002);
                                if (R7N8DF4OVS != i5) {
                                    int OooO0o0 = oooO0OO.OooO0o0(oooo0002);
                                    list = BsUTWEAMAI;
                                    this.changeListWriter.OooOO0(oooO0OO.DxDJysLV5r() + R7N8DF4OVS, oooO0OO.DxDJysLV5r() + i5, OooO0o0);
                                    oooO0OO.OyIbF7L6XB(R7N8DF4OVS, i5, OooO0o0);
                                } else {
                                    list = BsUTWEAMAI;
                                }
                            } else {
                                list = BsUTWEAMAI;
                                i3++;
                            }
                            i4++;
                            i5 += oooO0OO.OooO0o0(oooo0002);
                            hashSet2 = hashSet;
                            BsUTWEAMAI = list;
                        }
                        hashSet2 = hashSet;
                    }
                }
                i3++;
                hashSet2 = hashSet;
            }
            this.changeListWriter.OooOOOO();
            if (Wja3o2vx62.size() > 0) {
                this.changeListWriter.OooOO0O(this.reader.OooO0Oo());
                this.reader.Oooo0();
            }
        }
        int i6 = this.nodeIndex;
        while (!this.reader.OooOoO0()) {
            int OooO0O0 = this.reader.OooO0O0();
            Oooooo0(this.reader.OooO0O0());
            this.changeListWriter.OooOOoo();
            this.changeListWriter.OooOo00(i6, this.reader.Oooo00o());
            C3000OooO0O0.Wja3o2vx62(OooO0O0, this.reader.OooO0O0(), this.invalidations);
        }
        boolean z2 = this.inserting;
        if (z2) {
            if (z) {
                this.insertFixups.DxDJysLV5r();
                i = 1;
            }
            this.reader.R7N8DF4OVS();
            int OooOoO02 = this.writer.OooOoO0();
            this.writer.OooOOo0();
            if (!this.reader.OooOO0O()) {
                int i7 = -2 - OooOoO02;
                this.writer.OooOOo();
                this.writer.OooOO0o(true);
                C3060Wja3o2vx62 wja3o2vx62 = this.insertAnchor;
                if (this.insertFixups.R7N8DF4OVS()) {
                    this.changeListWriter.OooO0o(wja3o2vx62, this.insertTable);
                } else {
                    this.changeListWriter.OooO0oO(wja3o2vx62, this.insertTable, this.insertFixups);
                    this.insertFixups = new C2989eyd3OXAZgV();
                }
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    oo0o0Oo(i7, 0);
                    o0O0O00(i7, i);
                }
            }
        } else {
            if (z) {
                this.changeListWriter.OooOOO0();
            }
            int OooOOO = this.reader.OooOOO();
            if (OooOOO > 0) {
                this.changeListWriter.OooOoOO(OooOOO);
            }
            this.changeListWriter.cWbN6pumKk();
            int OooOO0o2 = this.reader.OooOO0o();
            if (i != o000000o(OooOO0o2)) {
                o0O0O00(OooOO0o2, i);
            }
            if (z) {
                i = 1;
            }
            this.reader.cWbN6pumKk();
            this.changeListWriter.OooOOOO();
        }
        OooO0OO oooO0OO2 = (OooO0OO) this.pendingStack.cWbN6pumKk();
        if (oooO0OO2 != null && !z2) {
            oooO0OO2.OooO0O0(oooO0OO2.HISPj7KHQ7() + 1);
        }
        this.pending = oooO0OO2;
        this.nodeIndex = this.parentStateStack.OyIbF7L6XB() + i;
        this.rGroupIndex = this.parentStateStack.OyIbF7L6XB();
        this.groupNodeCount = this.parentStateStack.OyIbF7L6XB() + i;
    }

    public final void OooOo0(R7N8DF4OVS r7n8df4ovs, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        oOOO0O0O.o0ooOO0.BsUTWEAMAI Wja3o2vx62;
        int i;
        int i2;
        androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        int i3 = 1;
        if (!this.isComposing) {
            Trace.beginSection("Compose:recompose");
            try {
                this.compositionToken = eyd3OXAZgV.OooOOO0().R7N8DF4OVS();
                this.providerUpdates = null;
                C0771OooO DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
                Object[] objArr = DxDJysLV5r.Wja3o2vx62;
                Object[] objArr2 = DxDJysLV5r.eyd3OXAZgV;
                long[] jArr = DxDJysLV5r.HISPj7KHQ7;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    Object obj = objArr[i8];
                                    Object obj2 = objArr2[i8];
                                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                    C0346OooO0Oo oooO0Oo = (C0346OooO0Oo) obj;
                                    C3060Wja3o2vx62 SJowARcXwM = ((C0346OooO0Oo) obj).SJowARcXwM();
                                    if (SJowARcXwM != null) {
                                        int HISPj7KHQ7 = SJowARcXwM.HISPj7KHQ7();
                                        List<C3027OooOooO> list = this.invalidations;
                                        C0346OooO0Oo oooO0Oo2 = (C0346OooO0Oo) obj;
                                        if (obj2 == C3031Oooo00o.o0000Oo0) {
                                            obj2 = null;
                                        }
                                        list.add(new C3027OooOooO(oooO0Oo2, HISPj7KHQ7, obj2));
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i5;
                                }
                                j >>= i2;
                                i7++;
                                i5 = i2;
                                i3 = 1;
                            }
                            i = i3;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            i = i3;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4 += i;
                        i3 = i;
                    }
                }
                OooOOOO.o0ooOoO(this.invalidations, C3000OooO0O0.InvalidationLocationAscending);
                this.nodeIndex = 0;
                this.isComposing = true;
                o0Oo0oo();
                Object OoooOOO = OoooOOO();
                if (!(OoooOOO == hISPj7KHQ72 || hISPj7KHQ72 == null)) {
                    o000000O(hISPj7KHQ72);
                }
                C2999OooO00o oooO00o = this.derivedStateObserver;
                Wja3o2vx62 = o0O0O00.Wja3o2vx62();
                Wja3o2vx62.Wja3o2vx62(oooO00o);
                if (hISPj7KHQ72 != null) {
                    o00Oo0(200, C3000OooO0O0.SJowARcXwM());
                    Wja3o2vx62.Oooo0(this, hISPj7KHQ72);
                    OooOo(false);
                } else if ((this.forciblyRecompose || this.providersInvalid) && OoooOOO != null && !OoooOOO.equals(C3058R7N8DF4OVS.HISPj7KHQ7())) {
                    o00Oo0(200, C3000OooO0O0.SJowARcXwM());
                    C8259OooOO0O.OooO0OO(2, OoooOOO);
                    Wja3o2vx62.Oooo0(this, (Function2) OoooOOO);
                    OooOo(false);
                } else {
                    Ooooooo();
                }
                Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0Oo() - 1);
                OooOooO();
                this.isComposing = false;
                this.invalidations.clear();
                C3000OooO0O0.OooO0Oo(this.writer.OooOo0O());
                Oooo000();
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            C3000OooO0O0.DxDJysLV5r("Reentrant composition is not supported");
            throw null;
        }
    }

    public final void OooOo00() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.parentContext.OooO0oO(this);
            this.invalidateStack.HISPj7KHQ7();
            this.invalidations.clear();
            this.changes.Wja3o2vx62();
            this.providerUpdates = null;
            this.applier.clear();
            this.isDisposed = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public final void OooOo0O(int i, int i2) {
        if (i > 0 && i != i2) {
            OooOo0O(this.reader.OooOooo(i), i2);
            if (this.reader.OooOoOO(i)) {
                this.changeListWriter.OooO(this.reader.OooOoo(i));
            }
        }
    }

    public final void OooOo0o() {
        this.reusing = this.reusingGroup >= 0;
    }

    public final void OooOoO() {
        boolean z = false;
        OooOo(false);
        OooOo(false);
        if (this.providersInvalidStack.OyIbF7L6XB() != 0) {
            z = true;
        }
        this.providersInvalid = z;
        this.providerCache = null;
    }

    public final void OooOoO0() {
        OooOo(false);
        C0346OooO0Oo Oooo0o = Oooo0o();
        if (Oooo0o != null && Oooo0o.OooO0o()) {
            Oooo0o.OooOOo0();
        }
    }

    public final void OooOoOO() {
        boolean z = false;
        OooOo(false);
        OooOo(false);
        if (this.providersInvalidStack.OyIbF7L6XB() != 0) {
            z = true;
        }
        this.providersInvalid = z;
        this.providerCache = null;
    }

    public final void OooOoo() {
        if (this.reusing && this.reader.OooOO0o() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        OooOo(false);
    }

    public final C0346OooO0Oo OooOoo0() {
        C3060Wja3o2vx62 wja3o2vx62;
        Function1 cWbN6pumKk;
        C0346OooO0Oo oooO0Oo = null;
        C0346OooO0Oo oooO0Oo2 = this.invalidateStack.DxDJysLV5r() ? (C0346OooO0Oo) this.invalidateStack.cWbN6pumKk() : null;
        if (oooO0Oo2 != null) {
            oooO0Oo2.OooOo00(false);
        }
        if (!(oooO0Oo2 == null || (cWbN6pumKk = oooO0Oo2.cWbN6pumKk(this.compositionToken)) == null)) {
            this.changeListWriter.R7N8DF4OVS(cWbN6pumKk, this.composition);
        }
        if (oooO0Oo2 != null && !oooO0Oo2.OooO0o0() && (oooO0Oo2.OooO0o() || this.forceRecomposeScopes)) {
            if (oooO0Oo2.SJowARcXwM() == null) {
                if (this.inserting) {
                    C3066o00o0O o00o0o = this.writer;
                    wja3o2vx62 = o00o0o.OooO0oo(o00o0o.OooOoO0());
                } else {
                    C3071ooOO oooo = this.reader;
                    wja3o2vx62 = oooo.HISPj7KHQ7(oooo.OooOO0o());
                }
                oooO0Oo2.OooOOOo(wja3o2vx62);
            }
            oooO0Oo2.OooOOo(false);
            oooO0Oo = oooO0Oo2;
        }
        OooOo(false);
        return oooO0Oo;
    }

    public final void OooOooO() {
        boolean z = false;
        OooOo(false);
        this.parentContext.Wja3o2vx62();
        OooOo(false);
        this.changeListWriter.OyIbF7L6XB();
        this.changeListWriter.OooO00o();
        if (this.pendingStack.eyd3OXAZgV()) {
            OooOO0O();
            this.reader.DxDJysLV5r();
            this.forciblyRecompose = false;
            if (this.providersInvalidStack.OyIbF7L6XB() != 0) {
                z = true;
            }
            this.providersInvalid = z;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Start/end imbalance");
        throw null;
    }

    public final void OooOooo(boolean z, OooO0OO oooO0OO) {
        this.pendingStack.SJowARcXwM(this.pending);
        this.pending = oooO0OO;
        this.parentStateStack.OooO00o(this.groupNodeCount);
        this.parentStateStack.OooO00o(this.rGroupIndex);
        this.parentStateStack.OooO00o(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    public final boolean Oooo() {
        return this.inserting;
    }

    public final boolean Oooo0() {
        return this.childrenComposing > 0;
    }

    public final void Oooo000() {
        o00O0O o00o0o = new o00O0O();
        if (this.sourceMarkersEnabled) {
            o00o0o.SJowARcXwM();
        }
        if (this.parentContext.eyd3OXAZgV()) {
            o00o0o.cWbN6pumKk();
        }
        this.insertTable = o00o0o;
        C3066o00o0O OooOOO0 = o00o0o.OooOOO0();
        OooOOO0.OooOO0o(true);
        this.writer = OooOOO0;
    }

    public final C2996DxDJysLV5r Oooo00O() {
        return this.applier;
    }

    public final C9869SJowARcXwM Oooo00o() {
        return this.parentContext.SJowARcXwM();
    }

    public final C3013OooOOOo Oooo0O0() {
        return this.composition;
    }

    public final o00O0O Oooo0OO() {
        return this.slotTable;
    }

    public final C0346OooO0Oo Oooo0o() {
        o00000O0 o00000o0 = this.invalidateStack;
        if (this.childrenComposing != 0 || !o00000o0.DxDJysLV5r()) {
            return null;
        }
        return (C0346OooO0Oo) o00000o0.BsUTWEAMAI();
    }

    public final int Oooo0o0() {
        return this.compoundKeyHash;
    }

    public final boolean Oooo0oO() {
        if (!OoooO0() || this.providersInvalid) {
            return true;
        }
        C0346OooO0Oo Oooo0o = Oooo0o();
        return Oooo0o != null && Oooo0o.OooO0O0();
    }

    public final C2960HISPj7KHQ7 Oooo0oo() {
        return this.deferredChanges;
    }

    public final void OoooO(ArrayList arrayList) {
        C3071ooOO OooOO0o;
        C2987Wja3o2vx62 wja3o2vx62 = this.changeListWriter;
        C2960HISPj7KHQ7 hISPj7KHQ7 = this.lateChanges;
        C2960HISPj7KHQ7 OooO0O0 = wja3o2vx62.OooO0O0();
        try {
            wja3o2vx62.OooOo0o(hISPj7KHQ7);
            this.changeListWriter.OooOo0();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Pair pair = (Pair) arrayList.get(i);
                C3035Oooo0o0 oooo0o0 = (C3035Oooo0o0) pair.component1();
                C3035Oooo0o0 oooo0o02 = (C3035Oooo0o0) pair.component2();
                C3060Wja3o2vx62 HISPj7KHQ7 = oooo0o0.HISPj7KHQ7();
                int DxDJysLV5r = oooo0o0.R7N8DF4OVS().DxDJysLV5r(HISPj7KHQ7);
                oOOO0O0O.o0O0O00.eyd3OXAZgV eyd3oxazgv = new oOOO0O0O.o0O0O00.eyd3OXAZgV(0);
                this.changeListWriter.BsUTWEAMAI(eyd3oxazgv, HISPj7KHQ7);
                if (C8255OooO0o0.OooO0o(oooo0o0.R7N8DF4OVS(), this.insertTable)) {
                    C3000OooO0O0.OooO0Oo(this.writer.OooOo0O());
                    Oooo000();
                }
                OooOO0o = oooo0o0.R7N8DF4OVS().OooOO0o();
                OooOO0o.Oooo000(DxDJysLV5r);
                this.changeListWriter.OooOO0o(DxDJysLV5r);
                C2960HISPj7KHQ7 hISPj7KHQ72 = new C2960HISPj7KHQ7();
                OoooOoo((C3013OooOOOo) null, (C3013OooOOOo) null, (Integer) null, EmptyList.INSTANCE, new ComposerImpl$insertMovableContentGuarded$1$1$1$1(this, hISPj7KHQ72, OooOO0o, oooo0o0));
                this.changeListWriter.OooO0o0(hISPj7KHQ72, eyd3oxazgv);
                Unit unit = Unit.INSTANCE;
                OooOO0o.DxDJysLV5r();
                this.changeListWriter.OooOoO();
            }
            this.changeListWriter.SJowARcXwM();
            this.changeListWriter.OooOO0o(0);
            wja3o2vx62.OooOo0o(OooO0O0);
        } catch (Throwable th) {
            wja3o2vx62.OooOo0o(OooO0O0);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000c, code lost:
        r0 = Oooo0o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OoooO0() {
        /*
            r1 = this;
            boolean r0 = r1.inserting
            if (r0 != 0) goto L_0x001e
            boolean r0 = r1.reusing
            if (r0 != 0) goto L_0x001e
            boolean r0 = r1.providersInvalid
            if (r0 != 0) goto L_0x001e
            androidx.compose.runtime.OooO0Oo r0 = r1.Oooo0o()
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.OooO0Oo()
            if (r0 != 0) goto L_0x001e
            boolean r0 = r1.forciblyRecompose
            if (r0 != 0) goto L_0x001e
            r0 = 1
            goto L_0x001f
        L_0x001e:
            r0 = 0
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.OoooO0():boolean");
    }

    public final C3071ooOO OoooO00() {
        return this.reader;
    }

    public final void OoooO0O() {
        C8255OooO0o0.OooOO0O((Object) null, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        throw null;
    }

    public final void OoooOO0(C3041OoooO0O ooooO0O, Object obj) {
        o00Ooo(126665345, (Object) null);
        OoooOOO();
        o000000O(obj);
        int i = this.compoundKeyHash;
        try {
            this.compoundKeyHash = 126665345;
            if (this.inserting) {
                C3066o00o0O.Oooo0oo(this.writer);
            }
            boolean z = !this.inserting && !C8255OooO0o0.OooO0o(this.reader.OooO0OO(), ooooO0O);
            if (z) {
                Ooooo0o(ooooO0O);
            }
            ooOO(202, C3000OooO0O0.cWbN6pumKk(), ooooO0O, C3024OooOoOO.Group);
            this.providerCache = null;
            boolean z2 = this.providersInvalid;
            this.providersInvalid = z;
            Wja3o2vx62.Oooo0(this, new androidx.compose.runtime.internal.HISPj7KHQ7(316014703, new ComposerImpl$invokeMovableContentLambda$1((C3032Oooo0O0) null, obj), true));
            this.providersInvalid = z2;
            OooOo(false);
            this.providerCache = null;
            this.compoundKeyHash = i;
            OooOo(false);
        } catch (Throwable th) {
            OooOo(false);
            this.providerCache = null;
            this.compoundKeyHash = i;
            OooOo(false);
            throw th;
        }
    }

    public final Object OoooOOO() {
        if (this.inserting) {
            o00000O0();
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        Object OooOoo0 = this.reader.OooOoo0();
        return (!this.reusing || (OooOoo0 instanceof C3059SJowARcXwM)) ? OooOoo0 : C3058R7N8DF4OVS.HISPj7KHQ7();
    }

    public final void OoooOOo(Function0 function0) {
        if (!this.isComposing) {
            this.isComposing = true;
            try {
                function0.invoke();
            } finally {
                this.isComposing = false;
            }
        } else {
            C3000OooO0O0.DxDJysLV5r("Preparing a composition while composing is not supported");
            throw null;
        }
    }

    public final int OoooOo0(int i) {
        int OooOooo = this.reader.OooOooo(i) + 1;
        int i2 = 0;
        while (OooOooo < i) {
            if (!this.reader.OooOo(OooOooo)) {
                i2++;
            }
            OooOooo += this.reader.OooOo0O(OooOooo);
        }
        return i2;
    }

    public final boolean OoooOoO(R7N8DF4OVS r7n8df4ovs) {
        if (!this.changes.DxDJysLV5r()) {
            C3000OooO0O0.DxDJysLV5r("Expected applyChanges() to have been called");
            throw null;
        } else if (r7n8df4ovs.BsUTWEAMAI() <= 0 && !(!this.invalidations.isEmpty()) && !this.forciblyRecompose) {
            return false;
        } else {
            OooOo0(r7n8df4ovs, (androidx.compose.runtime.internal.HISPj7KHQ7) null);
            return this.changes.BsUTWEAMAI();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        if (r7 == null) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOoo(oOOO0O0O.o00oO0o.C3013OooOOOo r7, oOOO0O0O.o00oO0o.C3013OooOOOo r8, java.lang.Integer r9, java.util.List r10, kotlin.jvm.functions.Function0 r11) {
        /*
            r6 = this;
            boolean r0 = r6.isComposing
            int r1 = r6.nodeIndex
            r2 = 1
            r6.isComposing = r2     // Catch:{ all -> 0x0026 }
            r2 = 0
            r6.nodeIndex = r2     // Catch:{ all -> 0x0026 }
            int r3 = r10.size()     // Catch:{ all -> 0x0026 }
        L_0x000e:
            if (r2 >= r3) goto L_0x002f
            java.lang.Object r4 = r10.get(r2)     // Catch:{ all -> 0x0026 }
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch:{ all -> 0x0026 }
            java.lang.Object r5 = r4.component1()     // Catch:{ all -> 0x0026 }
            androidx.compose.runtime.OooO0Oo r5 = (androidx.compose.runtime.C0346OooO0Oo) r5     // Catch:{ all -> 0x0026 }
            java.lang.Object r4 = r4.component2()     // Catch:{ all -> 0x0026 }
            if (r4 == 0) goto L_0x0028
            r6.o0OO00O(r5, r4)     // Catch:{ all -> 0x0026 }
            goto L_0x002c
        L_0x0026:
            r7 = move-exception
            goto L_0x004a
        L_0x0028:
            r4 = 0
            r6.o0OO00O(r5, r4)     // Catch:{ all -> 0x0026 }
        L_0x002c:
            int r2 = r2 + 1
            goto L_0x000e
        L_0x002f:
            if (r7 == 0) goto L_0x0041
            if (r9 == 0) goto L_0x0038
            int r9 = r9.intValue()     // Catch:{ all -> 0x0026 }
            goto L_0x0039
        L_0x0038:
            r9 = -1
        L_0x0039:
            oOOO0O0O.o00oO0o.OooO0oO r7 = (oOOO0O0O.o00oO0o.C3005OooO0oO) r7     // Catch:{ all -> 0x0026 }
            java.lang.Object r7 = r7.OooO0o(r8, r9, r11)     // Catch:{ all -> 0x0026 }
            if (r7 != 0) goto L_0x0045
        L_0x0041:
            java.lang.Object r7 = r11.invoke()     // Catch:{ all -> 0x0026 }
        L_0x0045:
            r6.isComposing = r0
            r6.nodeIndex = r1
            return r7
        L_0x004a:
            r6.isComposing = r0
            r6.nodeIndex = r1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.OoooOoo(oOOO0O0O.o00oO0o.OooOOOo, oOOO0O0O.o00oO0o.OooOOOo, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003d, code lost:
        if (r9.Wja3o2vx62() < r4) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Ooooo00() {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.isComposing
            r2 = 1
            r0.isComposing = r2
            oOOO0O0O.o00oO0o.ooOO r3 = r0.reader
            int r3 = r3.OooOO0o()
            oOOO0O0O.o00oO0o.ooOO r4 = r0.reader
            int r4 = r4.OooOo0O(r3)
            int r4 = r4 + r3
            int r5 = r0.nodeIndex
            int r6 = r0.compoundKeyHash
            int r7 = r0.groupNodeCount
            int r8 = r0.rGroupIndex
            java.util.List<oOOO0O0O.o00oO0o.OooOooO> r9 = r0.invalidations
            oOOO0O0O.o00oO0o.ooOO r10 = r0.reader
            int r10 = r10.OooO0O0()
            int r10 = oOOO0O0O.o00oO0o.C3000OooO0O0.R7N8DF4OVS(r10, r9)
            if (r10 >= 0) goto L_0x002d
            int r10 = r10 + 1
            int r10 = -r10
        L_0x002d:
            int r11 = r9.size()
            if (r10 >= r11) goto L_0x0040
            java.lang.Object r9 = r9.get(r10)
            oOOO0O0O.o00oO0o.OooOooO r9 = (oOOO0O0O.o00oO0o.C3027OooOooO) r9
            int r10 = r9.Wja3o2vx62()
            if (r10 >= r4) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r9 = 0
        L_0x0041:
            r13 = r3
            r11 = 0
        L_0x0043:
            if (r9 == 0) goto L_0x0129
            int r14 = r9.Wja3o2vx62()
            java.util.List<oOOO0O0O.o00oO0o.OooOooO> r15 = r0.invalidations
            int r2 = oOOO0O0O.o00oO0o.C3000OooO0O0.R7N8DF4OVS(r14, r15)
            if (r2 < 0) goto L_0x0057
            java.lang.Object r2 = r15.remove(r2)
            oOOO0O0O.o00oO0o.OooOooO r2 = (oOOO0O0O.o00oO0o.C3027OooOooO) r2
        L_0x0057:
            boolean r2 = r9.DxDJysLV5r()
            if (r2 == 0) goto L_0x00ea
            oOOO0O0O.o00oO0o.ooOO r2 = r0.reader
            r2.Oooo000(r14)
            oOOO0O0O.o00oO0o.ooOO r2 = r0.reader
            int r2 = r2.OooO0O0()
            r0.OooooOO(r13, r2, r3)
            oOOO0O0O.o00oO0o.ooOO r11 = r0.reader
            int r11 = r11.OooOooo(r2)
        L_0x0071:
            if (r11 == r3) goto L_0x0082
            oOOO0O0O.o00oO0o.ooOO r13 = r0.reader
            boolean r13 = r13.OooOoOO(r11)
            if (r13 != 0) goto L_0x0082
            oOOO0O0O.o00oO0o.ooOO r13 = r0.reader
            int r11 = r13.OooOooo(r11)
            goto L_0x0071
        L_0x0082:
            oOOO0O0O.o00oO0o.ooOO r13 = r0.reader
            boolean r13 = r13.OooOoOO(r11)
            if (r13 == 0) goto L_0x008c
            r13 = 0
            goto L_0x008d
        L_0x008c:
            r13 = r5
        L_0x008d:
            if (r11 != r2) goto L_0x0090
            goto L_0x00be
        L_0x0090:
            int r15 = r0.o000000o(r11)
            oOOO0O0O.o00oO0o.ooOO r10 = r0.reader
            int r10 = r10.OooOooO(r2)
            int r15 = r15 - r10
            int r15 = r15 + r13
        L_0x009c:
            if (r13 >= r15) goto L_0x00be
            if (r11 == r14) goto L_0x00be
            int r11 = r11 + 1
        L_0x00a2:
            if (r11 >= r14) goto L_0x00be
            oOOO0O0O.o00oO0o.ooOO r10 = r0.reader
            int r10 = r10.OooOo0O(r11)
            int r10 = r10 + r11
            if (r14 < r10) goto L_0x009c
            oOOO0O0O.o00oO0o.ooOO r12 = r0.reader
            boolean r12 = r12.OooOoOO(r11)
            if (r12 == 0) goto L_0x00b7
            r11 = 1
            goto L_0x00bb
        L_0x00b7:
            int r11 = r0.o000000o(r11)
        L_0x00bb:
            int r13 = r13 + r11
            r11 = r10
            goto L_0x00a2
        L_0x00be:
            r0.nodeIndex = r13
            int r10 = r0.OoooOo0(r2)
            r0.rGroupIndex = r10
            oOOO0O0O.o00oO0o.ooOO r10 = r0.reader
            int r10 = r10.OooOooo(r2)
            int r11 = r0.OoooOo0(r10)
            int r10 = r0.OooOOO(r10, r11, r3, r6)
            r0.compoundKeyHash = r10
            r10 = 0
            r0.providerCache = r10
            androidx.compose.runtime.OooO0Oo r9 = r9.eyd3OXAZgV()
            r9.R7N8DF4OVS(r0)
            r0.providerCache = r10
            oOOO0O0O.o00oO0o.ooOO r9 = r0.reader
            r9.Oooo00O(r3)
            r13 = r2
            r11 = 1
            goto L_0x0100
        L_0x00ea:
            r10 = 0
            oOOO0O0O.o00oO0o.o00000O0 r2 = r0.invalidateStack
            androidx.compose.runtime.OooO0Oo r12 = r9.eyd3OXAZgV()
            r2.SJowARcXwM(r12)
            androidx.compose.runtime.OooO0Oo r2 = r9.eyd3OXAZgV()
            r2.OooOOOO()
            oOOO0O0O.o00oO0o.o00000O0 r2 = r0.invalidateStack
            r2.cWbN6pumKk()
        L_0x0100:
            java.util.List<oOOO0O0O.o00oO0o.OooOooO> r2 = r0.invalidations
            oOOO0O0O.o00oO0o.ooOO r9 = r0.reader
            int r9 = r9.OooO0O0()
            int r9 = oOOO0O0O.o00oO0o.C3000OooO0O0.R7N8DF4OVS(r9, r2)
            if (r9 >= 0) goto L_0x0111
            int r9 = r9 + 1
            int r9 = -r9
        L_0x0111:
            int r12 = r2.size()
            if (r9 >= r12) goto L_0x0125
            java.lang.Object r2 = r2.get(r9)
            oOOO0O0O.o00oO0o.OooOooO r2 = (oOOO0O0O.o00oO0o.C3027OooOooO) r2
            int r9 = r2.Wja3o2vx62()
            if (r9 >= r4) goto L_0x0125
            r9 = r2
            goto L_0x0126
        L_0x0125:
            r9 = r10
        L_0x0126:
            r2 = 1
            goto L_0x0043
        L_0x0129:
            if (r11 == 0) goto L_0x0140
            r0.OooooOO(r13, r3, r3)
            oOOO0O0O.o00oO0o.ooOO r2 = r0.reader
            r2.Oooo0()
            int r2 = r0.o000000o(r3)
            int r5 = r5 + r2
            r0.nodeIndex = r5
            int r7 = r7 + r2
            r0.groupNodeCount = r7
            r0.rGroupIndex = r8
            goto L_0x014d
        L_0x0140:
            oOOO0O0O.o00oO0o.ooOO r2 = r0.reader
            int r2 = r2.OooOOO0()
            r0.groupNodeCount = r2
            oOOO0O0O.o00oO0o.ooOO r2 = r0.reader
            r2.Oooo0()
        L_0x014d:
            r0.compoundKeyHash = r6
            r0.isComposing = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.Ooooo00():void");
    }

    public final void Ooooo0o(C3041OoooO0O ooooO0O) {
        HISPj7KHQ7 hISPj7KHQ7 = this.providerUpdates;
        if (hISPj7KHQ7 == null) {
            hISPj7KHQ7 = new HISPj7KHQ7();
            this.providerUpdates = hISPj7KHQ7;
        }
        hISPj7KHQ7.Wja3o2vx62(this.reader.OooO0O0(), ooooO0O);
    }

    public final void OooooO0(Function0 function0) {
        this.changeListWriter.OooOoO0(function0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x007b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooooOO(int r7, int r8, int r9) {
        /*
            r6 = this;
            oOOO0O0O.o00oO0o.ooOO r0 = r6.reader
            if (r7 != r8) goto L_0x0007
        L_0x0004:
            r9 = r7
            goto L_0x006c
        L_0x0007:
            if (r7 == r9) goto L_0x006c
            if (r8 != r9) goto L_0x000d
            goto L_0x006c
        L_0x000d:
            int r1 = r0.OooOooo(r7)
            if (r1 != r8) goto L_0x0016
            r9 = r8
            goto L_0x006c
        L_0x0016:
            int r1 = r0.OooOooo(r8)
            if (r1 != r7) goto L_0x001d
            goto L_0x0004
        L_0x001d:
            int r1 = r0.OooOooo(r7)
            int r2 = r0.OooOooo(r8)
            if (r1 != r2) goto L_0x002c
            int r9 = r0.OooOooo(r7)
            goto L_0x006c
        L_0x002c:
            r1 = 0
            r2 = r7
            r3 = r1
        L_0x002f:
            if (r2 <= 0) goto L_0x003a
            if (r2 == r9) goto L_0x003a
            int r2 = r0.OooOooo(r2)
            int r3 = r3 + 1
            goto L_0x002f
        L_0x003a:
            r2 = r8
            r4 = r1
        L_0x003c:
            if (r2 <= 0) goto L_0x0047
            if (r2 == r9) goto L_0x0047
            int r2 = r0.OooOooo(r2)
            int r4 = r4 + 1
            goto L_0x003c
        L_0x0047:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L_0x004b:
            if (r2 >= r9) goto L_0x0054
            int r5 = r0.OooOooo(r5)
            int r2 = r2 + 1
            goto L_0x004b
        L_0x0054:
            int r4 = r4 - r3
            r9 = r8
        L_0x0056:
            if (r1 >= r4) goto L_0x005f
            int r9 = r0.OooOooo(r9)
            int r1 = r1 + 1
            goto L_0x0056
        L_0x005f:
            r1 = r9
            r9 = r5
        L_0x0061:
            if (r9 == r1) goto L_0x006c
            int r9 = r0.OooOooo(r9)
            int r1 = r0.OooOooo(r1)
            goto L_0x0061
        L_0x006c:
            if (r7 <= 0) goto L_0x0080
            if (r7 == r9) goto L_0x0080
            boolean r1 = r0.OooOoOO(r7)
            if (r1 == 0) goto L_0x007b
            oOOO0O0O.o00oO0O.Wja3o2vx62 r1 = r6.changeListWriter
            r1.OooOOO0()
        L_0x007b:
            int r7 = r0.OooOooo(r7)
            goto L_0x006c
        L_0x0080:
            r6.OooOo0O(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.OooooOO(int, int, int):void");
    }

    public final Object OooooOo() {
        if (this.inserting) {
            o00000O0();
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        Object OooOoo0 = this.reader.OooOoo0();
        return (!this.reusing || (OooOoo0 instanceof C3059SJowARcXwM)) ? OooOoo0 instanceof C3056Ooooooo ? ((C3056Ooooooo) OooOoo0).Wja3o2vx62() : OooOoo0 : C3058R7N8DF4OVS.HISPj7KHQ7();
    }

    public final void Oooooo0(int i) {
        Oooooo(this, i, false, 0);
        this.changeListWriter.OooOOOO();
    }

    public final void OoooooO(C3071ooOO oooo) {
        this.reader = oooo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Ooooooo() {
        /*
            r9 = this;
            java.util.List<oOOO0O0O.o00oO0o.OooOooO> r0 = r9.invalidations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0015
            int r0 = r9.groupNodeCount
            oOOO0O0O.o00oO0o.ooOO r1 = r9.reader
            int r1 = r1.Oooo00o()
            int r1 = r1 + r0
            r9.groupNodeCount = r1
            goto L_0x00d9
        L_0x0015:
            oOOO0O0O.o00oO0o.ooOO r0 = r9.reader
            int r1 = r0.OooO0o0()
            java.lang.Object r2 = r0.OooO0o()
            java.lang.Object r3 = r0.OooO0OO()
            int r4 = r9.rGroupIndex
            r5 = 207(0xcf, float:2.9E-43)
            r6 = 3
            if (r2 != 0) goto L_0x005a
            if (r3 == 0) goto L_0x004b
            if (r1 != r5) goto L_0x004b
            java.lang.Object r7 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto L_0x004b
            int r7 = r3.hashCode()
            int r8 = r9.compoundKeyHash
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
            r9.compoundKeyHash = r7
            goto L_0x0076
        L_0x004b:
            int r7 = r9.compoundKeyHash
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r1
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
        L_0x0057:
            r9.compoundKeyHash = r7
            goto L_0x0076
        L_0x005a:
            boolean r7 = r2 instanceof java.lang.Enum
            if (r7 == 0) goto L_0x0071
            r7 = r2
            java.lang.Enum r7 = (java.lang.Enum) r7
            int r7 = r7.ordinal()
        L_0x0065:
            int r8 = r9.compoundKeyHash
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            goto L_0x0057
        L_0x0071:
            int r7 = r2.hashCode()
            goto L_0x0065
        L_0x0076:
            boolean r7 = r0.OooOoO()
            r8 = 0
            r9.o00oO0o(r8, r7)
            r9.Ooooo00()
            r0.cWbN6pumKk()
            if (r2 != 0) goto L_0x00be
            if (r3 == 0) goto L_0x00ab
            if (r1 != r5) goto L_0x00ab
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00ab
            int r0 = r3.hashCode()
            int r1 = r9.compoundKeyHash
            r1 = r1 ^ r4
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            goto L_0x00d9
        L_0x00ab:
            int r0 = r9.compoundKeyHash
            r0 = r0 ^ r4
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            int r1 = java.lang.Integer.hashCode(r1)
            r0 = r0 ^ r1
        L_0x00b7:
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            goto L_0x00d9
        L_0x00be:
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 == 0) goto L_0x00d4
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r0 = r2.ordinal()
        L_0x00c8:
            int r1 = r9.compoundKeyHash
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            goto L_0x00b7
        L_0x00d4:
            int r0 = r2.hashCode()
            goto L_0x00c8
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.Ooooooo():void");
    }

    public final void o00000() {
        if (this.nodeExpected) {
            this.nodeExpected = false;
            if (!this.inserting) {
                C3071ooOO oooo = this.reader;
                this.changeListWriter.OooO(oooo.OooOoo(oooo.OooOO0o()));
                return;
            }
            C3000OooO0O0.DxDJysLV5r("useNode() called while inserting");
            throw null;
        }
        C3000OooO0O0.DxDJysLV5r("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    public final void o000000(Object obj) {
        int i;
        int i2;
        if (obj instanceof C3055OoooooO) {
            if (this.inserting) {
                this.changeListWriter.OooOOo((C3055OoooooO) obj);
            }
            this.abandonSet.add(obj);
            C3055OoooooO ooooooO = (C3055OoooooO) obj;
            C3060Wja3o2vx62 wja3o2vx62 = null;
            if (this.inserting) {
                C3066o00o0O o00o0o = this.writer;
                if (o00o0o.OooOo0o() > o00o0o.OooOoO0() + 1) {
                    int OooOo0o = this.writer.OooOo0o() - 1;
                    int OoooOOO = this.writer.OoooOOO(OooOo0o);
                    while (true) {
                        int i3 = OoooOOO;
                        i2 = OooOo0o;
                        OooOo0o = i3;
                        if (OooOo0o == this.writer.OooOoO0() || OooOo0o < 0) {
                            wja3o2vx62 = this.writer.OooO0oo(i2);
                        } else {
                            OoooOOO = this.writer.OoooOOO(OooOo0o);
                        }
                    }
                    wja3o2vx62 = this.writer.OooO0oo(i2);
                }
            } else {
                C3071ooOO oooo = this.reader;
                if (oooo.OooO0O0() > oooo.OooOO0o() + 1) {
                    int OooO0O0 = this.reader.OooO0O0() - 1;
                    int OooOooo = this.reader.OooOooo(OooO0O0);
                    while (true) {
                        int i4 = OooOooo;
                        i = OooO0O0;
                        OooO0O0 = i4;
                        if (OooO0O0 == this.reader.OooOO0o() || OooO0O0 < 0) {
                            wja3o2vx62 = this.reader.HISPj7KHQ7(i);
                        } else {
                            OooOooo = this.reader.OooOooo(OooO0O0);
                        }
                    }
                    wja3o2vx62 = this.reader.HISPj7KHQ7(i);
                }
            }
            obj = new C3056Ooooooo(ooooooO, wja3o2vx62);
        }
        o000000O(obj);
    }

    public final void o000000O(Object obj) {
        if (this.inserting) {
            this.writer.o00oO0o(obj);
        } else if (this.reader.OooO()) {
            int OooO0oo = this.reader.OooO0oo() - 1;
            if (this.changeListWriter.OooO0Oo()) {
                C2987Wja3o2vx62 wja3o2vx62 = this.changeListWriter;
                C3071ooOO oooo = this.reader;
                wja3o2vx62.OooOoo0(obj, oooo.HISPj7KHQ7(oooo.OooOO0o()), OooO0oo);
                return;
            }
            this.changeListWriter.OooOooo(OooO0oo, obj);
        } else {
            C2987Wja3o2vx62 wja3o2vx622 = this.changeListWriter;
            C3071ooOO oooo2 = this.reader;
            wja3o2vx622.HISPj7KHQ7(oooo2.HISPj7KHQ7(oooo2.OooOO0o()), obj);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r0 = r0[r4];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int o000000o(int r4) {
        /*
            r3 = this;
            if (r4 >= 0) goto L_0x0012
            oOOO0O0O.OoooOo0.OooO0OO r0 = r3.nodeCountVirtualOverrides
            r1 = 0
            if (r0 == 0) goto L_0x0011
            int r2 = r0.Wja3o2vx62(r4)
            if (r2 < 0) goto L_0x0011
            int r1 = r0.eyd3OXAZgV(r4)
        L_0x0011:
            return r1
        L_0x0012:
            int[] r0 = r3.nodeCountOverrides
            if (r0 == 0) goto L_0x001b
            r0 = r0[r4]
            if (r0 < 0) goto L_0x001b
            return r0
        L_0x001b:
            oOOO0O0O.o00oO0o.ooOO r0 = r3.reader
            int r4 = r0.OooOooO(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.o000000o(int):int");
    }

    public final void o00000O0() {
        if (!(!this.nodeExpected)) {
            C3000OooO0O0.DxDJysLV5r("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
    }

    public final BsUTWEAMAI o000OOo(C3041OoooO0O ooooO0O, BsUTWEAMAI bsUTWEAMAI) {
        BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) ooooO0O;
        bsUTWEAMAI2.getClass();
        oOOO0O0O.o0O0O00.DxDJysLV5r dxDJysLV5r = new oOOO0O0O.o0O0O00.DxDJysLV5r(bsUTWEAMAI2);
        dxDJysLV5r.putAll(bsUTWEAMAI);
        BsUTWEAMAI OooO0oO = dxDJysLV5r.cWbN6pumKk();
        o00Oo0(204, C3000OooO0O0.OooO00o());
        OoooOOO();
        o000000O(OooO0oO);
        OoooOOO();
        o000000O(bsUTWEAMAI);
        OooOo(false);
        return OooO0oO;
    }

    public final boolean o000oOoO() {
        return this.isComposing;
    }

    public final void o00O0O() {
        ooOO(-127, (Object) null, (Object) null, C3024OooOoOO.Group);
    }

    public final void o00Oo0(int i, Object obj) {
        ooOO(i, obj, (Object) null, C3024OooOoOO.Group);
    }

    public final void o00Ooo(int i, Object obj) {
        ooOO(i, obj, (Object) null, C3024OooOoOO.Group);
    }

    public final void o00o0O() {
        ooOO(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, (Object) null, (Object) null, C3024OooOoOO.Node);
        this.nodeExpected = true;
    }

    public final void o00oO0O(int i) {
        if (this.pending != null) {
            ooOO(i, (Object) null, (Object) null, C3024OooOoOO.Group);
            return;
        }
        o00000O0();
        this.compoundKeyHash = this.rGroupIndex ^ Integer.rotateLeft(Integer.rotateLeft(this.compoundKeyHash, 3) ^ i, 3);
        this.rGroupIndex++;
        C3071ooOO oooo = this.reader;
        if (this.inserting) {
            oooo.eyd3OXAZgV();
            this.writer.o00o0O(C3058R7N8DF4OVS.HISPj7KHQ7(), i, C3058R7N8DF4OVS.HISPj7KHQ7(), false);
            OooOooo(false, (OooO0OO) null);
        } else if (oooo.OooO0o0() != i || oooo.OooOO0()) {
            if (!oooo.OooOoO0()) {
                int i2 = this.nodeIndex;
                int OooO0O0 = oooo.OooO0O0();
                Oooooo0(this.reader.OooO0O0());
                this.changeListWriter.OooOOoo();
                this.changeListWriter.OooOo00(i2, oooo.Oooo00o());
                C3000OooO0O0.Wja3o2vx62(OooO0O0, oooo.OooO0O0(), this.invalidations);
            }
            oooo.eyd3OXAZgV();
            this.inserting = true;
            this.providerCache = null;
            if (this.writer.OooOo0O()) {
                C3066o00o0O OooOOO0 = this.insertTable.OooOOO0();
                this.writer = OooOOO0;
                OooOOO0.Oooooo0();
                this.writerHasAProvider = false;
                this.providerCache = null;
            }
            C3066o00o0O o00o0o = this.writer;
            o00o0o.OooOO0O();
            int OooOo0o = o00o0o.OooOo0o();
            o00o0o.o00o0O(C3058R7N8DF4OVS.HISPj7KHQ7(), i, C3058R7N8DF4OVS.HISPj7KHQ7(), false);
            this.insertAnchor = o00o0o.OooO0oo(OooOo0o);
            OooOooo(false, (OooO0OO) null);
        } else {
            oooo.Oooo0O0();
            OooOooo(false, (OooO0OO) null);
        }
    }

    public final void o00oO0o(Object obj, boolean z) {
        if (z) {
            this.reader.Oooo0OO();
            return;
        }
        if (!(obj == null || this.reader.OooO0OO() == obj)) {
            this.changeListWriter.OooOoo(obj);
        }
        this.reader.Oooo0O0();
    }

    public final void o00ooo(C3046OoooOoO ooooOoO) {
        C3065o00000o0 o00000o0;
        BsUTWEAMAI bsUTWEAMAI;
        C3041OoooO0O OooOOo0 = OooOOo0();
        o00Oo0(201, C3000OooO0O0.OyIbF7L6XB());
        Object OooooOo = OooooOo();
        if (C8255OooO0o0.OooO0o(OooooOo, C3058R7N8DF4OVS.HISPj7KHQ7())) {
            o00000o0 = null;
        } else {
            C8255OooO0o0.OooOO0O(OooooOo, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            o00000o0 = (C3065o00000o0) OooooOo;
        }
        C2998OooO Wja3o2vx62 = ooooOoO.Wja3o2vx62();
        C8255OooO0o0.OooOO0O(Wja3o2vx62, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        C3065o00000o0 Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62(ooooOoO, o00000o0);
        boolean z = true;
        boolean z2 = !Wja3o2vx622.equals(o00000o0);
        if (z2) {
            o000000(Wja3o2vx622);
        }
        boolean z3 = false;
        if (this.inserting) {
            if (ooooOoO.HISPj7KHQ7() || !OooOOo0.containsKey(Wja3o2vx62)) {
                OooOOo0 = ((BsUTWEAMAI) OooOOo0).OooO0O0(Wja3o2vx62, Wja3o2vx622);
            }
            this.writerHasAProvider = true;
        } else {
            C3071ooOO oooo = this.reader;
            Object OooOOo02 = oooo.OooOOo0(oooo.OooO0O0());
            C8255OooO0o0.OooOO0O(OooOOo02, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            C3041OoooO0O ooooO0O = (C3041OoooO0O) OooOOo02;
            bsUTWEAMAI = ((!OoooO0() || z2) && (ooooOoO.HISPj7KHQ7() || !OooOOo0.containsKey(Wja3o2vx62))) ? ((BsUTWEAMAI) OooOOo0).OooO0O0(Wja3o2vx62, Wja3o2vx622) : ooooO0O;
            if (!this.reusing && ooooO0O == bsUTWEAMAI) {
                z = false;
            }
            z3 = z;
        }
        if (z3 && !this.inserting) {
            Ooooo0o(bsUTWEAMAI);
        }
        this.providersInvalidStack.OooO00o(this.providersInvalid ? 1 : 0);
        this.providersInvalid = z3;
        this.providerCache = bsUTWEAMAI;
        ooOO(202, C3000OooO0O0.cWbN6pumKk(), bsUTWEAMAI, C3024OooOoOO.Group);
    }

    public final void o0O0O00(int i, int i2) {
        int o000000o = o000000o(i);
        if (o000000o != i2) {
            int i3 = i2 - o000000o;
            int Wja3o2vx62 = this.pendingStack.Wja3o2vx62() - 1;
            while (i != -1) {
                int o000000o2 = o000000o(i) + i3;
                oo0o0Oo(i, o000000o2);
                int i4 = Wja3o2vx62;
                while (true) {
                    if (-1 < i4) {
                        OooO0OO oooO0OO = (OooO0OO) this.pendingStack.R7N8DF4OVS(i4);
                        if (oooO0OO != null && oooO0OO.OooO0Oo(i, o000000o2)) {
                            Wja3o2vx62 = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.reader.OooOO0o();
                } else if (!this.reader.OooOoOO(i)) {
                    i = this.reader.OooOooo(i);
                } else {
                    return;
                }
            }
        }
    }

    public final boolean o0OO00O(C0346OooO0Oo oooO0Oo, Object obj) {
        C3060Wja3o2vx62 SJowARcXwM = oooO0Oo.SJowARcXwM();
        if (SJowARcXwM == null) {
            return false;
        }
        int DxDJysLV5r = this.reader.OooOOOo().DxDJysLV5r(SJowARcXwM);
        if (!this.isComposing || DxDJysLV5r < this.reader.OooO0O0()) {
            return false;
        }
        List<C3027OooOooO> list = this.invalidations;
        int R7N8DF4OVS = C3000OooO0O0.R7N8DF4OVS(DxDJysLV5r, list);
        if (R7N8DF4OVS < 0) {
            int i = -(R7N8DF4OVS + 1);
            if (!(obj instanceof SJowARcXwM)) {
                obj = null;
            }
            list.add(i, new C3027OooOooO(oooO0Oo, DxDJysLV5r, obj));
        } else {
            C3027OooOooO oooOooO = list.get(R7N8DF4OVS);
            if (obj instanceof SJowARcXwM) {
                Object HISPj7KHQ7 = oooOooO.HISPj7KHQ7();
                if (HISPj7KHQ7 == null) {
                    oooOooO.BsUTWEAMAI(obj);
                } else if (HISPj7KHQ7 instanceof C0781OooOO0O) {
                    ((C0781OooOO0O) HISPj7KHQ7).DxDJysLV5r(obj);
                } else {
                    int i2 = C0788OooOOo0.HISPj7KHQ7;
                    C0781OooOO0O oooOO0O = new C0781OooOO0O(2);
                    oooOO0O.Wja3o2vx62[oooOO0O.R7N8DF4OVS(HISPj7KHQ7)] = HISPj7KHQ7;
                    oooOO0O.Wja3o2vx62[oooOO0O.R7N8DF4OVS(obj)] = obj;
                    oooOooO.BsUTWEAMAI(oooOO0O);
                }
            } else {
                oooOooO.BsUTWEAMAI((Object) null);
            }
        }
        return true;
    }

    public final void o0OOO0o() {
        ooOO(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, (Object) null, (Object) null, C3024OooOoOO.ReusableNode);
        this.nodeExpected = true;
    }

    public final void o0Oo0oo() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.OooOO0o();
        ooOO(100, (Object) null, (Object) null, C3024OooOoOO.Group);
        this.parentContext.OooO0o();
        this.parentProvider = this.parentContext.R7N8DF4OVS();
        this.providersInvalidStack.OooO00o(this.providersInvalid ? 1 : 0);
        this.providersInvalid = OooO0oO(this.parentProvider);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.DxDJysLV5r();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.BsUTWEAMAI();
        }
        Set set = (Set) oOOO0O0O.o0000O0.DxDJysLV5r.OooOo(this.parentProvider, androidx.compose.runtime.tooling.HISPj7KHQ7.HISPj7KHQ7());
        if (set != null) {
            set.add(this.slotTable);
            this.parentContext.OooO0OO(set);
        }
        ooOO(this.parentContext.cWbN6pumKk(), (Object) null, (Object) null, C3024OooOoOO.Group);
    }

    public final void o0OoOo0() {
        if (this.groupNodeCount == 0) {
            C0346OooO0Oo Oooo0o = Oooo0o();
            if (Oooo0o != null) {
                Oooo0o.OooOo0O(true);
            }
            if (this.invalidations.isEmpty()) {
                this.groupNodeCount = this.reader.OooOOO0();
                this.reader.Oooo0();
                return;
            }
            Ooooo00();
            return;
        }
        C3000OooO0O0.DxDJysLV5r("No nodes can be emitted before calling skipAndEndGroup");
        throw null;
    }

    public final void o0ooOO0(int i) {
        ooOO(i, (Object) null, (Object) null, C3024OooOoOO.Group);
    }

    public final DxDJysLV5r o0ooOOo(int i) {
        C0346OooO0Oo oooO0Oo;
        boolean z;
        o00oO0O(i);
        if (this.inserting) {
            C3013OooOOOo oooOOOo = this.composition;
            C8255OooO0o0.OooOO0O(oooOOOo, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C0346OooO0Oo oooO0Oo2 = new C0346OooO0Oo((C3005OooO0oO) oooOOOo);
            this.invalidateStack.SJowARcXwM(oooO0Oo2);
            o000000O(oooO0Oo2);
            oooO0Oo2.OooOo(this.compositionToken);
        } else {
            List<C3027OooOooO> list = this.invalidations;
            int R7N8DF4OVS = C3000OooO0O0.R7N8DF4OVS(this.reader.OooOO0o(), list);
            C3027OooOooO remove = R7N8DF4OVS >= 0 ? list.remove(R7N8DF4OVS) : null;
            Object OooOoo0 = this.reader.OooOoo0();
            if (C8255OooO0o0.OooO0o(OooOoo0, C3058R7N8DF4OVS.HISPj7KHQ7())) {
                C3013OooOOOo oooOOOo2 = this.composition;
                C8255OooO0o0.OooOO0O(oooOOOo2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                oooO0Oo = new C0346OooO0Oo((C3005OooO0oO) oooOOOo2);
                o000000O(oooO0Oo);
            } else {
                C8255OooO0o0.OooOO0O(OooOoo0, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                oooO0Oo = (C0346OooO0Oo) OooOoo0;
            }
            if (remove == null) {
                boolean OooO0OO = oooO0Oo.OooO0OO();
                if (OooO0OO) {
                    oooO0Oo.OooOOoo();
                }
                if (!OooO0OO) {
                    z = false;
                    oooO0Oo.OooOo00(z);
                    this.invalidateStack.SJowARcXwM(oooO0Oo);
                    oooO0Oo.OooOo(this.compositionToken);
                }
            }
            z = true;
            oooO0Oo.OooOo00(z);
            this.invalidateStack.SJowARcXwM(oooO0Oo);
            oooO0Oo.OooOo(this.compositionToken);
        }
        return this;
    }

    public final void o0ooOoO(Object obj) {
        if (!this.inserting && this.reader.OooO0o0() == 207 && !C8255OooO0o0.OooO0o(this.reader.OooO0OO(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.OooO0O0();
            this.reusing = true;
        }
        ooOO(207, (Object) null, obj, C3024OooOoOO.Group);
    }

    public final void oo000o(C3046OoooOoO[] ooooOoOArr) {
        C3041OoooO0O ooooO0O;
        C3041OoooO0O OooOOo0 = OooOOo0();
        o00Oo0(201, C3000OooO0O0.OyIbF7L6XB());
        boolean z = true;
        boolean z2 = false;
        if (this.inserting) {
            ooooO0O = o000OOo(OooOOo0, oOOO0O0O.o0000O0.DxDJysLV5r.OooOooO(ooooOoOArr, OooOOo0, BsUTWEAMAI.Empty));
            this.writerHasAProvider = true;
        } else {
            Object OooOOo = this.reader.OooOOo(0);
            C8255OooO0o0.OooOO0O(OooOOo, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            C3041OoooO0O ooooO0O2 = (C3041OoooO0O) OooOOo;
            Object OooOOo2 = this.reader.OooOOo(1);
            C8255OooO0o0.OooOO0O(OooOOo2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            C3041OoooO0O ooooO0O3 = (C3041OoooO0O) OooOOo2;
            BsUTWEAMAI OooOooO = oOOO0O0O.o0000O0.DxDJysLV5r.OooOooO(ooooOoOArr, OooOOo0, ooooO0O3);
            if (!OoooO0() || this.reusing || !ooooO0O3.equals(OooOooO)) {
                ooooO0O = o000OOo(OooOOo0, OooOooO);
                if (!this.reusing && C8255OooO0o0.OooO0o(ooooO0O, ooooO0O2)) {
                    z = false;
                }
                z2 = z;
            } else {
                this.groupNodeCount = this.reader.Oooo00o() + this.groupNodeCount;
                ooooO0O = ooooO0O2;
            }
        }
        if (z2 && !this.inserting) {
            Ooooo0o(ooooO0O);
        }
        this.providersInvalidStack.OooO00o(this.providersInvalid ? 1 : 0);
        this.providersInvalid = z2;
        this.providerCache = ooooO0O;
        ooOO(202, C3000OooO0O0.cWbN6pumKk(), ooooO0O, C3024OooOoOO.Group);
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, oOOO0O0O.OoooOo0.OooO0OO] */
    public final void oo0o0Oo(int i, int i2) {
        if (o000000o(i) == i2) {
            return;
        }
        if (i < 0) {
            C0774OooO0OO oooO0OO = this.nodeCountVirtualOverrides;
            C0774OooO0OO oooO0OO2 = oooO0OO;
            if (oooO0OO == null) {
                ? obj = new Object();
                obj.HISPj7KHQ7 = C0786OooOOOo.HISPj7KHQ7;
                obj.Wja3o2vx62 = C0797cWbN6pumKk.HISPj7KHQ7();
                obj.eyd3OXAZgV = C0797cWbN6pumKk.HISPj7KHQ7();
                obj.DxDJysLV5r(C0786OooOOOo.DxDJysLV5r(6));
                this.nodeCountVirtualOverrides = obj;
                oooO0OO2 = obj;
            }
            oooO0OO2.BsUTWEAMAI(i, i2);
            return;
        }
        int[] iArr = this.nodeCountOverrides;
        if (iArr == null) {
            int OooOOOO = this.reader.OooOOOO();
            int[] iArr2 = new int[OooOOOO];
            Arrays.fill(iArr2, 0, OooOOOO, -1);
            this.nodeCountOverrides = iArr2;
            iArr = iArr2;
        }
        iArr[i] = i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void ooOO(int r14, java.lang.Object r15, java.lang.Object r16, int r17) {
        /*
            r13 = this;
            r0 = r13
            r3 = r14
            r1 = r15
            r2 = r16
            r4 = r17
            r13.o00000O0()
            int r5 = r0.rGroupIndex
            r6 = 3
            if (r1 != 0) goto L_0x0041
            if (r2 == 0) goto L_0x0032
            r7 = 207(0xcf, float:2.9E-43)
            if (r3 != r7) goto L_0x0032
            java.lang.Object r7 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L_0x0032
            int r7 = r16.hashCode()
            int r8 = r0.compoundKeyHash
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r6 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r6
            r0.compoundKeyHash = r5
            goto L_0x005d
        L_0x0032:
            int r7 = r0.compoundKeyHash
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r3
            int r6 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r6
        L_0x003e:
            r0.compoundKeyHash = r5
            goto L_0x005d
        L_0x0041:
            boolean r5 = r1 instanceof java.lang.Enum
            if (r5 == 0) goto L_0x0058
            r5 = r1
            java.lang.Enum r5 = (java.lang.Enum) r5
            int r5 = r5.ordinal()
        L_0x004c:
            int r7 = r0.compoundKeyHash
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r7
            int r5 = java.lang.Integer.rotateLeft(r5, r6)
            goto L_0x003e
        L_0x0058:
            int r5 = r15.hashCode()
            goto L_0x004c
        L_0x005d:
            r5 = 1
            if (r1 != 0) goto L_0x0065
            int r6 = r0.rGroupIndex
            int r6 = r6 + r5
            r0.rGroupIndex = r6
        L_0x0065:
            int r6 = oOOO0O0O.o00oO0o.C3024OooOoOO.Group
            r7 = 0
            if (r4 == r6) goto L_0x006e
            r8 = r5
            goto L_0x006f
        L_0x006e:
            r8 = r7
        L_0x006f:
            boolean r6 = r0.inserting
            r9 = 0
            r10 = -1
            if (r6 == 0) goto L_0x00d1
            oOOO0O0O.o00oO0o.ooOO r4 = r0.reader
            r4.eyd3OXAZgV()
            oOOO0O0O.o00oO0o.o00o0O r4 = r0.writer
            int r4 = r4.OooOo0o()
            if (r8 == 0) goto L_0x0090
            oOOO0O0O.o00oO0o.o00o0O r1 = r0.writer
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r1.o00o0O(r2, r14, r6, r5)
            goto L_0x00ad
        L_0x0090:
            if (r2 == 0) goto L_0x009e
            oOOO0O0O.o00oO0o.o00o0O r5 = r0.writer
            if (r1 != 0) goto L_0x009a
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
        L_0x009a:
            r5.o00o0O(r1, r14, r2, r7)
            goto L_0x00ad
        L_0x009e:
            oOOO0O0O.o00oO0o.o00o0O r2 = r0.writer
            if (r1 != 0) goto L_0x00a6
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
        L_0x00a6:
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r2.o00o0O(r1, r14, r5, r7)
        L_0x00ad:
            androidx.compose.runtime.OooO0OO r7 = r0.pending
            if (r7 == 0) goto L_0x00cd
            oOOO0O0O.o00oO0o.Oooo000 r11 = new oOOO0O0O.o00oO0o.Oooo000
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            int r4 = -2 - r4
            r5 = -1
            r6 = 0
            r1 = r11
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            int r1 = r0.nodeIndex
            int r2 = r7.DxDJysLV5r()
            int r1 = r1 - r2
            r7.SJowARcXwM(r11, r1)
            r7.cWbN6pumKk(r11)
        L_0x00cd:
            r13.OooOooo(r8, r9)
            return
        L_0x00d1:
            int r6 = oOOO0O0O.o00oO0o.C3024OooOoOO.Node
            if (r4 == r6) goto L_0x00d8
            goto L_0x00de
        L_0x00d8:
            boolean r4 = r0.reusing
            if (r4 == 0) goto L_0x00de
            r4 = r5
            goto L_0x00df
        L_0x00de:
            r4 = r7
        L_0x00df:
            androidx.compose.runtime.OooO0OO r6 = r0.pending
            if (r6 != 0) goto L_0x010c
            oOOO0O0O.o00oO0o.ooOO r6 = r0.reader
            int r6 = r6.OooO0o0()
            if (r4 != 0) goto L_0x00fd
            if (r6 != r3) goto L_0x00fd
            oOOO0O0O.o00oO0o.ooOO r6 = r0.reader
            java.lang.Object r6 = r6.OooO0o()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r6)
            if (r6 == 0) goto L_0x00fd
            r13.o00oO0o(r2, r8)
            goto L_0x010c
        L_0x00fd:
            androidx.compose.runtime.OooO0OO r6 = new androidx.compose.runtime.OooO0OO
            oOOO0O0O.o00oO0o.ooOO r11 = r0.reader
            java.util.ArrayList r11 = r11.SJowARcXwM()
            int r12 = r0.nodeIndex
            r6.<init>(r12, r11)
            r0.pending = r6
        L_0x010c:
            androidx.compose.runtime.OooO0OO r11 = r0.pending
            if (r11 == 0) goto L_0x01dc
            oOOO0O0O.o00oO0o.Oooo000 r6 = r11.eyd3OXAZgV(r14, r15)
            if (r4 != 0) goto L_0x0151
            if (r6 == 0) goto L_0x0151
            r11.cWbN6pumKk(r6)
            int r1 = r6.Wja3o2vx62()
            int r3 = r11.R7N8DF4OVS(r6)
            int r4 = r11.DxDJysLV5r()
            int r4 = r4 + r3
            r0.nodeIndex = r4
            int r3 = r11.OooO0OO(r6)
            int r4 = r11.HISPj7KHQ7()
            int r4 = r3 - r4
            int r5 = r11.HISPj7KHQ7()
            r11.OooO00o(r3, r5)
            oOOO0O0O.o00oO0O.Wja3o2vx62 r3 = r0.changeListWriter
            r3.OooOO0O(r1)
            oOOO0O0O.o00oO0o.ooOO r3 = r0.reader
            r3.Oooo000(r1)
            if (r4 <= 0) goto L_0x014c
            oOOO0O0O.o00oO0O.Wja3o2vx62 r1 = r0.changeListWriter
            r1.OooO0oo(r4)
        L_0x014c:
            r13.o00oO0o(r2, r8)
            goto L_0x01dc
        L_0x0151:
            oOOO0O0O.o00oO0o.ooOO r4 = r0.reader
            r4.eyd3OXAZgV()
            r0.inserting = r5
            r0.providerCache = r9
            oOOO0O0O.o00oO0o.o00o0O r4 = r0.writer
            boolean r4 = r4.OooOo0O()
            if (r4 == 0) goto L_0x0171
            oOOO0O0O.o00oO0o.o00O0O r4 = r0.insertTable
            oOOO0O0O.o00oO0o.o00o0O r4 = r4.OooOOO0()
            r0.writer = r4
            r4.Oooooo0()
            r0.writerHasAProvider = r7
            r0.providerCache = r9
        L_0x0171:
            oOOO0O0O.o00oO0o.o00o0O r4 = r0.writer
            r4.OooOO0O()
            oOOO0O0O.o00oO0o.o00o0O r4 = r0.writer
            int r4 = r4.OooOo0o()
            if (r8 == 0) goto L_0x018c
            oOOO0O0O.o00oO0o.o00o0O r1 = r0.writer
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r1.o00o0O(r2, r14, r6, r5)
            goto L_0x01a9
        L_0x018c:
            if (r2 == 0) goto L_0x019a
            oOOO0O0O.o00oO0o.o00o0O r5 = r0.writer
            if (r1 != 0) goto L_0x0196
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
        L_0x0196:
            r5.o00o0O(r1, r14, r2, r7)
            goto L_0x01a9
        L_0x019a:
            oOOO0O0O.o00oO0o.o00o0O r2 = r0.writer
            if (r1 != 0) goto L_0x01a2
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
        L_0x01a2:
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r2.o00o0O(r1, r14, r5, r7)
        L_0x01a9:
            oOOO0O0O.o00oO0o.o00o0O r1 = r0.writer
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.OooO0oo(r4)
            r0.insertAnchor = r1
            oOOO0O0O.o00oO0o.Oooo000 r9 = new oOOO0O0O.o00oO0o.Oooo000
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            int r4 = -2 - r4
            r5 = -1
            r6 = 0
            r1 = r9
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            int r1 = r0.nodeIndex
            int r2 = r11.DxDJysLV5r()
            int r1 = r1 - r2
            r11.SJowARcXwM(r9, r1)
            r11.cWbN6pumKk(r9)
            androidx.compose.runtime.OooO0OO r9 = new androidx.compose.runtime.OooO0OO
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r8 == 0) goto L_0x01d7
            goto L_0x01d9
        L_0x01d7:
            int r7 = r0.nodeIndex
        L_0x01d9:
            r9.<init>(r7, r1)
        L_0x01dc:
            r13.OooOooo(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DxDJysLV5r.ooOO(int, java.lang.Object, java.lang.Object, int):void");
    }
}
