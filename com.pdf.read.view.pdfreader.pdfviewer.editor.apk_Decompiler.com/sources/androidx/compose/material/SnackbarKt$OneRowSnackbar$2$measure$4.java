package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SnackbarKt$OneRowSnackbar$2$measure$4 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ int $buttonPlaceX;
    final /* synthetic */ int $buttonPlaceY;
    final /* synthetic */ C1186OooOoO $buttonPlaceable;
    final /* synthetic */ int $textPlaceY;
    final /* synthetic */ C1186OooOoO $textPlaceable;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarKt$OneRowSnackbar$2$measure$4(C1186OooOoO oooOoO, int i, C1186OooOoO oooOoO2, int i2, int i3) {
        super(1);
        this.$textPlaceable = oooOoO;
        this.$textPlaceY = i;
        this.$buttonPlaceable = oooOoO2;
        this.$buttonPlaceX = i2;
        this.$buttonPlaceY = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.OooO00o(oooOoO0, this.$textPlaceable, 0, this.$textPlaceY);
        C1187OooOoO0.OooO00o(oooOoO0, this.$buttonPlaceable, this.$buttonPlaceX, this.$buttonPlaceY);
    }
}
