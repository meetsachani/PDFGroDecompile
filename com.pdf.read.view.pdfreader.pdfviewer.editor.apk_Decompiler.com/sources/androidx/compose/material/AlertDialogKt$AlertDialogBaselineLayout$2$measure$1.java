package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AlertDialogKt$AlertDialogBaselineLayout$2$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $textPlaceable;
    final /* synthetic */ int $textPositionY;
    final /* synthetic */ C1186OooOoO $titlePlaceable;
    final /* synthetic */ int $titlePositionY;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogBaselineLayout$2$measure$1(C1186OooOoO oooOoO, int i, C1186OooOoO oooOoO2, int i2) {
        super(1);
        this.$titlePlaceable = oooOoO;
        this.$titlePositionY = i;
        this.$textPlaceable = oooOoO2;
        this.$textPositionY = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1186OooOoO oooOoO = this.$titlePlaceable;
        if (oooOoO != null) {
            C1187OooOoO0.R7N8DF4OVS(oooOoO, 0, this.$titlePositionY, 0.0f);
        }
        C1186OooOoO oooOoO2 = this.$textPlaceable;
        if (oooOoO2 != null) {
            C1187OooOoO0.R7N8DF4OVS(oooOoO2, 0, this.$textPositionY, 0.0f);
        }
    }
}
