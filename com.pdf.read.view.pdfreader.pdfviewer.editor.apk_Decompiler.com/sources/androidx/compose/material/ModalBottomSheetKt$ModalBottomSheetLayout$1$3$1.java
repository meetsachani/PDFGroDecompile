package androidx.compose.material;

import androidx.compose.ui.node.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1 extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    final /* synthetic */ C3036Oooo0oO $sheetHeightState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1(C3036Oooo0oO oooo0oO) {
        super(1);
        this.$sheetHeightState = oooo0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "it");
        this.$sheetHeightState.setValue(Float.valueOf((float) ((int) (((R7N8DF4OVS) oooO0Oo).OooOO0O() & 4294967295L))));
    }
}
