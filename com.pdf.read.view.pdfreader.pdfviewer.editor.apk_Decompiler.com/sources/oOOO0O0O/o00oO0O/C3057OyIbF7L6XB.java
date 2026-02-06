package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.o00oO0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3057OyIbF7L6XB extends C3002OooO0Oo {
    public final /* synthetic */ DxDJysLV5r HISPj7KHQ7;
    private final boolean collectingParameterInformation;
    private final boolean collectingSourceInformation;
    private final Set<DxDJysLV5r> composers = new LinkedHashSet();
    private final C3036Oooo0oO compositionLocalScope$delegate = BsUTWEAMAI.cWbN6pumKk(oOOO0O0O.o0O0O00.BsUTWEAMAI.Empty, C3031Oooo00o.o0000OOo);
    private final int compoundHashKey;
    private Set<Set<Object>> inspectionTables;
    private final C3009OooOO0o observerHolder;

    public C3057OyIbF7L6XB(DxDJysLV5r dxDJysLV5r, int i, boolean z, boolean z2, C3009OooOO0o oooOO0o) {
        this.HISPj7KHQ7 = dxDJysLV5r;
        this.compoundHashKey = i;
        this.collectingParameterInformation = z;
        this.collectingSourceInformation = z2;
        this.observerHolder = oooOO0o;
    }

    public final boolean BsUTWEAMAI() {
        return this.collectingSourceInformation;
    }

    public final boolean DxDJysLV5r() {
        return this.collectingParameterInformation;
    }

    public final void HISPj7KHQ7(C3013OooOOOo oooOOOo, HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7.parentContext.HISPj7KHQ7(oooOOOo, hISPj7KHQ7);
    }

    public final void OooO() {
        if (!this.composers.isEmpty()) {
            Set<Set<Object>> set = this.inspectionTables;
            if (set != null) {
                for (DxDJysLV5r next : this.composers) {
                    for (Set<Object> remove : set) {
                        remove.remove(next.slotTable);
                    }
                }
            }
            this.composers.clear();
        }
    }

    public final void OooO00o(C3013OooOOOo oooOOOo) {
        DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        dxDJysLV5r.parentContext.OooO00o(dxDJysLV5r.Oooo0O0());
        dxDJysLV5r.parentContext.OooO00o(oooOOOo);
    }

    public final C3033Oooo0OO OooO0O0(C3035Oooo0o0 oooo0o0) {
        return this.HISPj7KHQ7.parentContext.OooO0O0(oooo0o0);
    }

    public final void OooO0OO(Set set) {
        Set set2 = this.inspectionTables;
        if (set2 == null) {
            set2 = new HashSet();
            this.inspectionTables = set2;
        }
        set2.add(set);
    }

    public final void OooO0Oo(DxDJysLV5r dxDJysLV5r) {
        this.composers.add(dxDJysLV5r);
    }

    public final void OooO0o() {
        DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        dxDJysLV5r.childrenComposing = dxDJysLV5r.childrenComposing + 1;
    }

    public final void OooO0o0(C3013OooOOOo oooOOOo) {
        this.HISPj7KHQ7.parentContext.OooO0o0(oooOOOo);
    }

    public final void OooO0oO(C3061cWbN6pumKk cwbn6pumkk) {
        Set<Set<Object>> set = this.inspectionTables;
        if (set != null) {
            for (Set remove : set) {
                C8255OooO0o0.OooOO0O(cwbn6pumkk, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                remove.remove(((DxDJysLV5r) cwbn6pumkk).slotTable);
            }
        }
        C8259OooOO0O.OyIbF7L6XB(this.composers).remove(cwbn6pumkk);
    }

    public final void OooO0oo(C3013OooOOOo oooOOOo) {
        this.HISPj7KHQ7.parentContext.OooO0oo(oooOOOo);
    }

    public final Set OooOO0() {
        return this.composers;
    }

    public final void OooOO0O(C3041OoooO0O ooooO0O) {
        this.compositionLocalScope$delegate.setValue(ooooO0O);
    }

    public final C9869SJowARcXwM OyIbF7L6XB() {
        C9869SJowARcXwM OooOO0O;
        C3013OooOOOo Oooo0O0 = this.HISPj7KHQ7.Oooo0O0();
        C3005OooO0oO oooO0oO = Oooo0O0 instanceof C3005OooO0oO ? (C3005OooO0oO) Oooo0O0 : null;
        return (oooO0oO == null || (OooOO0O = oooO0oO.OooOO0O()) == null) ? EmptyCoroutineContext.INSTANCE : OooOO0O;
    }

    public final C3041OoooO0O R7N8DF4OVS() {
        return (C3041OoooO0O) this.compositionLocalScope$delegate.getValue();
    }

    public final C9869SJowARcXwM SJowARcXwM() {
        return this.HISPj7KHQ7.parentContext.SJowARcXwM();
    }

    public final void Wja3o2vx62() {
        DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        dxDJysLV5r.childrenComposing = dxDJysLV5r.childrenComposing - 1;
    }

    public final int cWbN6pumKk() {
        return this.compoundHashKey;
    }

    public final boolean eyd3OXAZgV() {
        return this.HISPj7KHQ7.parentContext.eyd3OXAZgV();
    }
}
