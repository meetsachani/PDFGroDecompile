package androidx.compose.animation;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class AnimatedContentMeasurePolicy$measure$3 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ int $maxHeight;
    final /* synthetic */ int $maxWidth;
    final /* synthetic */ C1186OooOoO[] $placeables;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentMeasurePolicy$measure$3(C1186OooOoO[] oooOoOArr, Wja3o2vx62 wja3o2vx62, int i, int i2) {
        super(1);
        this.$placeables = oooOoOArr;
        this.this$0 = wja3o2vx62;
        this.$maxWidth = i;
        this.$maxHeight = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1186OooOoO[] oooOoOArr = this.$placeables;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        int i = this.$maxWidth;
        int i2 = this.$maxHeight;
        for (C1186OooOoO oooOoO : oooOoOArr) {
            if (oooOoO != null) {
                long HISPj7KHQ7 = ((cWbN6pumKk) wja3o2vx62.R7N8DF4OVS().cWbN6pumKk()).HISPj7KHQ7(C9591OooOO0o.eyd3OXAZgV(oooOoO.OooOoOO(), oooOoO.OooO0oO()), C9591OooOO0o.eyd3OXAZgV(i, i2), LayoutDirection.Ltr);
                int i3 = C1492cWbN6pumKk.HISPj7KHQ7;
                C1187OooOoO0.R7N8DF4OVS(oooOoO, (int) (HISPj7KHQ7 >> 32), (int) (HISPj7KHQ7 & 4294967295L), 0.0f);
            }
        }
    }
}
