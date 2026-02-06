package androidx.compose.ui.window;

import androidx.compose.ui.node.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidPopup_androidKt$Popup$7 extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    final /* synthetic */ SJowARcXwM $popupLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$7(SJowARcXwM sJowARcXwM) {
        super(1);
        this.$popupLayout = sJowARcXwM;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "childCoordinates");
        R7N8DF4OVS o0O0O00 = ((R7N8DF4OVS) oooO0Oo).o0O0O00();
        C8255OooO0o0.OooOO0(o0O0O00);
        this.$popupLayout.OooO0oo(o0O0O00);
    }
}
