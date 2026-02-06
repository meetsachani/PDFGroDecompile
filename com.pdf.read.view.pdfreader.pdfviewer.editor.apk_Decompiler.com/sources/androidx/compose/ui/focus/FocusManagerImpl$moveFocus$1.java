package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

final class FocusManagerImpl$moveFocus$1 extends Lambda implements Function1<DxDJysLV5r, Boolean> {
    final /* synthetic */ DxDJysLV5r $source;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FocusManagerImpl$moveFocus$1(DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.$source = dxDJysLV5r;
    }

    public final Boolean invoke(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "destination");
        if (dxDJysLV5r.equals(this.$source)) {
            return Boolean.FALSE;
        }
        if (dxDJysLV5r.OooOOo0() != null) {
            C8259OooOO0O.o0OoOo0(dxDJysLV5r);
            return Boolean.TRUE;
        }
        throw new IllegalStateException("Move focus landed at the root.".toString());
    }
}
