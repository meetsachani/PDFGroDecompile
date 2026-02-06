package androidx.compose.ui.focus;

import androidx.compose.ui.node.R7N8DF4OVS;
import com.ironsource.e9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O.C1082OooO0o0;
import oOOO0O0O.o00000O.C1084OooO0oo;
import oOOO0O0O.o00000O.OooO0OO;
import oOOO0O0O.o00000O.SJowARcXwM;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000OO0.HISPj7KHQ7;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o0000oO.C1319Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class DxDJysLV5r extends C1239Oooo implements Wja3o2vx62, eyd3OXAZgV, C1209OooOo0o, OooOo00 {
    /* access modifiers changed from: private */
    public static final Function1<DxDJysLV5r, Unit> RefreshFocusProperties = FocusModifier$Companion$RefreshFocusProperties$1.INSTANCE;
    public static final /* synthetic */ int o0000OO0 = 0;
    private oOOO0O0O.o0000OO.DxDJysLV5r beyondBoundsLayoutParent;
    private final BsUTWEAMAI children = new BsUTWEAMAI(new DxDJysLV5r[16]);
    private oOOO0O0O.o00000O.DxDJysLV5r focusEventListener;
    private final OooO0OO focusProperties;
    private C1082OooO0o0 focusPropertiesModifier;
    private boolean focusRequestedOnPlaced;
    private C1084OooO0oo focusRequester;
    private FocusStateImpl focusState;
    private DxDJysLV5r focusedChild;
    private final BsUTWEAMAI keyInputChildren;
    private oOOO0O0O.o0000O0.BsUTWEAMAI keyInputModifier;
    private R7N8DF4OVS layoutNodeWrapper;
    private DxDJysLV5r parent;
    private C1319Wja3o2vx62 rotaryScrollParent;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DxDJysLV5r(androidx.compose.ui.focus.FocusStateImpl r4) {
        /*
            r3 = this;
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.C0348OooO0Oo.HISPj7KHQ7()
            java.lang.String r1 = "initialFocus"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r1)
            java.lang.String r1 = "inspectorInfo"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r3.<init>(r0)
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = new oOOO0O0O.o0ooOO0.BsUTWEAMAI
            r1 = 16
            androidx.compose.ui.focus.DxDJysLV5r[] r2 = new androidx.compose.ui.focus.DxDJysLV5r[r1]
            r0.<init>(r2)
            r3.children = r0
            r3.focusState = r4
            oOOO0O0O.o00000O.OooO0Oo r4 = new oOOO0O0O.o00000O.OooO0Oo
            r4.<init>()
            r3.focusProperties = r4
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r4 = new oOOO0O0O.o0ooOO0.BsUTWEAMAI
            oOOO0O0O.o0000O0.BsUTWEAMAI[] r0 = new oOOO0O0O.o0000O0.BsUTWEAMAI[r1]
            r4.<init>(r0)
            r3.keyInputChildren = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.DxDJysLV5r.<init>(androidx.compose.ui.focus.FocusStateImpl):void");
    }

    public final FocusStateImpl OooO() {
        return this.focusState;
    }

    public final BsUTWEAMAI OooO0O0() {
        return this.children;
    }

    public final oOOO0O0O.o00000O.DxDJysLV5r OooO0Oo() {
        return this.focusEventListener;
    }

    public final C1082OooO0o0 OooO0o() {
        return this.focusPropertiesModifier;
    }

    public final OooO0OO OooO0o0() {
        return this.focusProperties;
    }

    public final void OooO0oo(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        boolean z = this.layoutNodeWrapper == null;
        this.layoutNodeWrapper = (R7N8DF4OVS) oooO0Oo;
        if (z) {
            R7N8DF4OVS.eyd3OXAZgV(this);
        }
        if (this.focusRequestedOnPlaced) {
            this.focusRequestedOnPlaced = false;
            C8259OooOO0O.o0OoOo0(this);
        }
    }

    public final DxDJysLV5r OooOO0() {
        return this.focusedChild;
    }

    public final BsUTWEAMAI OooOOO0() {
        return this.keyInputChildren;
    }

    public final oOOO0O0O.o0000O0.BsUTWEAMAI OooOOOO() {
        return this.keyInputModifier;
    }

    public final R7N8DF4OVS OooOOOo() {
        return this.layoutNodeWrapper;
    }

    public final boolean OooOOo(HISPj7KHQ7 hISPj7KHQ7) {
        C1319Wja3o2vx62 wja3o2vx62 = this.rotaryScrollParent;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.SJowARcXwM(hISPj7KHQ7) || wja3o2vx62.R7N8DF4OVS(hISPj7KHQ7);
        }
        return false;
    }

    public final DxDJysLV5r OooOOo0() {
        return this.parent;
    }

    public final void OooOOoo() {
        this.focusRequestedOnPlaced = true;
    }

    public final void OooOo0(DxDJysLV5r dxDJysLV5r) {
        this.focusedChild = dxDJysLV5r;
    }

    public final void OooOo00(FocusStateImpl focusStateImpl) {
        C8255OooO0o0.OooOOO0(focusStateImpl, "value");
        this.focusState = focusStateImpl;
        C8259OooOO0O.o00Ooo(this);
    }

    public final boolean OooOoo0() {
        return this.parent != null;
    }

    public final void OoooOO0(oOOO0O0O.o0000OOO.DxDJysLV5r dxDJysLV5r) {
        BsUTWEAMAI bsUTWEAMAI;
        BsUTWEAMAI bsUTWEAMAI2;
        R7N8DF4OVS r7n8df4ovs;
        androidx.compose.ui.node.BsUTWEAMAI o0ooOoO;
        C1208OooOo0O Oooo0oo;
        oOOO0O0O.o00000O.BsUTWEAMAI focusManager;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV());
        if (!C8255OooO0o0.OooO0o(dxDJysLV5r2, this.parent)) {
            if (dxDJysLV5r2 == null) {
                int i = SJowARcXwM.HISPj7KHQ7[this.focusState.ordinal()];
                if (!((i != 1 && i != 2) || (r7n8df4ovs = this.layoutNodeWrapper) == null || (o0ooOoO = r7n8df4ovs.o0ooOoO()) == null || (Oooo0oo = o0ooOoO.Oooo0oo()) == null || (focusManager = ((androidx.compose.ui.platform.eyd3OXAZgV) Oooo0oo).getFocusManager()) == null)) {
                    ((eyd3OXAZgV) focusManager).HISPj7KHQ7(true);
                }
            }
            DxDJysLV5r dxDJysLV5r3 = this.parent;
            if (!(dxDJysLV5r3 == null || (bsUTWEAMAI2 = dxDJysLV5r3.children) == null)) {
                bsUTWEAMAI2.OooO(this);
            }
            if (!(dxDJysLV5r2 == null || (bsUTWEAMAI = dxDJysLV5r2.children) == null)) {
                bsUTWEAMAI.Wja3o2vx62(this);
            }
        }
        this.parent = dxDJysLV5r2;
        oOOO0O0O.o00000O.DxDJysLV5r dxDJysLV5r4 = (oOOO0O0O.o00000O.DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(Wja3o2vx62.HISPj7KHQ7());
        if (!C8255OooO0o0.OooO0o(dxDJysLV5r4, this.focusEventListener)) {
            oOOO0O0O.o00000O.DxDJysLV5r dxDJysLV5r5 = this.focusEventListener;
            if (dxDJysLV5r5 != null) {
                dxDJysLV5r5.OooO0o0(this);
            }
            if (dxDJysLV5r4 != null) {
                dxDJysLV5r4.R7N8DF4OVS(this);
            }
        }
        this.focusEventListener = dxDJysLV5r4;
        C1084OooO0oo oooO0oo = (C1084OooO0oo) dxDJysLV5r.R7N8DF4OVS(cWbN6pumKk.Wja3o2vx62());
        if (!C8255OooO0o0.OooO0o(oooO0oo, this.focusRequester)) {
            C1084OooO0oo oooO0oo2 = this.focusRequester;
            if (oooO0oo2 != null) {
                oooO0oo2.OooO0Oo(this);
            }
            if (oooO0oo != null) {
                oooO0oo.R7N8DF4OVS(this);
            }
        }
        this.focusRequester = oooO0oo;
        this.rotaryScrollParent = (C1319Wja3o2vx62) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.input.rotary.HISPj7KHQ7.HISPj7KHQ7());
        this.beyondBoundsLayoutParent = (oOOO0O0O.o0000OO.DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.layout.Wja3o2vx62.HISPj7KHQ7());
        this.keyInputModifier = (oOOO0O0O.o0000O0.BsUTWEAMAI) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.input.key.HISPj7KHQ7.HISPj7KHQ7());
        this.focusPropertiesModifier = (C1082OooO0o0) dxDJysLV5r.R7N8DF4OVS(R7N8DF4OVS.Wja3o2vx62());
        R7N8DF4OVS.eyd3OXAZgV(this);
    }

    public final oOOO0O0O.o0000OO.DxDJysLV5r SJowARcXwM() {
        return this.beyondBoundsLayoutParent;
    }

    public final oOOO0O0O.o0000OOO.BsUTWEAMAI getKey() {
        return BsUTWEAMAI.eyd3OXAZgV();
    }

    public final Object getValue() {
        return this;
    }
}
