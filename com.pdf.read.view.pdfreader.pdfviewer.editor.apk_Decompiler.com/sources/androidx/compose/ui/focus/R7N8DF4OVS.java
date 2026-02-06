package androidx.compose.ui.focus;

import androidx.compose.ui.node.OooO00o;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000O.C1081OooO0Oo;
import oOOO0O0O.o00000O.C1082OooO0o0;
import oOOO0O0O.o00000O.OooO0OO;
import oOOO0O0O.o00000O.OooO0o;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public abstract class R7N8DF4OVS {
    private static final BsUTWEAMAI ModifierLocalFocusProperties = SJowARcXwM.OooOo(FocusPropertiesKt$ModifierLocalFocusProperties$1.INSTANCE);

    public static final OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, Function1 function1) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(function1, "scope");
        return oooO0O0.OoooO0O(new C1082OooO0o0(function1, C0348OooO0Oo.eyd3OXAZgV() ? new FocusPropertiesKt$focusProperties$$inlined$debugInspectorInfo$1(function1) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final BsUTWEAMAI Wja3o2vx62() {
        return ModifierLocalFocusProperties;
    }

    public static final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r) {
        OooO00o snapshotObserver;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        androidx.compose.ui.node.R7N8DF4OVS OooOOOo = dxDJysLV5r.OooOOOo();
        if (OooOOOo != null) {
            OooO0OO OooO0o0 = dxDJysLV5r.OooO0o0();
            C8255OooO0o0.OooOOO0(OooO0o0, "<this>");
            C1081OooO0Oo oooO0Oo = (C1081OooO0Oo) OooO0o0;
            oooO0Oo.OooO00o(true);
            oooO0Oo.OooO0o0(OooO0o.Default);
            oooO0Oo.OooO0o(OooO0o.Default);
            oooO0Oo.OooO(OooO0o.Default);
            oooO0Oo.OooO0O0(OooO0o.Default);
            oooO0Oo.OooO0Oo(OooO0o.Default);
            oooO0Oo.OooO0oO(OooO0o.Default);
            oooO0Oo.OooO0oo(OooO0o.Default);
            oooO0Oo.OooO0OO(OooO0o.Default);
            C1208OooOo0O Oooo0oo = OooOOOo.o0ooOoO().Oooo0oo();
            if (!(Oooo0oo == null || (snapshotObserver = ((eyd3OXAZgV) Oooo0oo).getSnapshotObserver()) == null)) {
                int i = DxDJysLV5r.o0000OO0;
                snapshotObserver.BsUTWEAMAI(dxDJysLV5r, DxDJysLV5r.RefreshFocusProperties, new FocusPropertiesKt$refreshFocusProperties$1(dxDJysLV5r));
            }
            OooO0OO OooO0o02 = dxDJysLV5r.OooO0o0();
            C8255OooO0o0.OooOOO0(OooO0o02, "properties");
            if (((C1081OooO0Oo) OooO0o02).HISPj7KHQ7()) {
                C8259OooOO0O.cWbN6pumKk(dxDJysLV5r);
            } else {
                C8259OooOO0O.OooOOo(dxDJysLV5r);
            }
        }
    }
}
