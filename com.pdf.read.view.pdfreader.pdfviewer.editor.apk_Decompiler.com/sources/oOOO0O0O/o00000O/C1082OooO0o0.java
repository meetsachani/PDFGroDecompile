package oOOO0O0O.o00000O;

import androidx.compose.ui.focus.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000O.OooO0o0  reason: case insensitive filesystem */
public final class C1082OooO0o0 extends C1239Oooo implements Wja3o2vx62, eyd3OXAZgV {
    private final Function1<OooO0OO, Unit> focusPropertiesScope;
    private final BsUTWEAMAI key = R7N8DF4OVS.Wja3o2vx62();
    private final C3036Oooo0oO parent$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1082OooO0o0(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "focusPropertiesScope");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.focusPropertiesScope = function1;
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        this.parent$delegate.setValue((C1082OooO0o0) dxDJysLV5r.R7N8DF4OVS(R7N8DF4OVS.Wja3o2vx62()));
    }

    public final void R7N8DF4OVS(OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "focusProperties");
        this.focusPropertiesScope.invoke(oooO0OO);
        C1082OooO0o0 oooO0o0 = (C1082OooO0o0) this.parent$delegate.getValue();
        if (oooO0o0 != null) {
            oooO0o0.R7N8DF4OVS(oooO0OO);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1082OooO0o0) && C8255OooO0o0.OooO0o(this.focusPropertiesScope, ((C1082OooO0o0) obj).focusPropertiesScope);
    }

    public final BsUTWEAMAI getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this;
    }

    public final int hashCode() {
        return this.focusPropertiesScope.hashCode();
    }
}
