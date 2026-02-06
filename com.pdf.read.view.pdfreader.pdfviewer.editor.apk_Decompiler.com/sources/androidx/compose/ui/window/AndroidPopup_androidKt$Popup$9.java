package androidx.compose.ui.window;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000O00.OooO0OO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidPopup_androidKt$Popup$9 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ OooO0O0 $popupPositionProvider;
    final /* synthetic */ OooO0OO $properties;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$9(OooO0O0 oooO0O0, Function0<Unit> function0, OooO0OO oooO0OO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$popupPositionProvider = oooO0O0;
        this.$onDismissRequest = function0;
        this.$properties = oooO0OO;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.HISPj7KHQ7(this.$popupPositionProvider, this.$onDismissRequest, this.$properties, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
