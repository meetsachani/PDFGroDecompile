package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class MinimumTouchTargetModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ int $height;
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ int $width;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MinimumTouchTargetModifier$measure$1(int i, C1186OooOoO oooOoO, int i2) {
        super(1);
        this.$width = i;
        this.$placeable = oooOoO;
        this.$height = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.R7N8DF4OVS(this.$placeable, C8275HISPj7KHQ7.OoooOO0(((float) (this.$width - this.$placeable.OooOoOO())) / 2.0f), C8275HISPj7KHQ7.OoooOO0(((float) (this.$height - this.$placeable.OooO0oO())) / 2.0f), 0.0f);
    }
}
