package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.OooOo;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class IntrinsicSizeModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IntrinsicSizeModifier$measure$1(C1186OooOoO oooOoO) {
        super(1);
        this.$placeable = oooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1186OooOoO oooOoO = this.$placeable;
        long HISPj7KHQ7 = C1492cWbN6pumKk.Zero;
        OooOo oooOo = C1187OooOoO0.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oooOoO, "$this$placeRelative");
        if (C1187OooOoO0.parentLayoutDirection == LayoutDirection.Ltr || C1187OooOoO0.Wja3o2vx62(oooOoO0) == 0) {
            long OooO0OO = oooOoO.OooO0OO();
            oooOoO.Oooo00O(Wja3o2vx62.HISPj7KHQ7(((int) (HISPj7KHQ7 >> 32)) + ((int) (OooO0OO >> 32)), ((int) (HISPj7KHQ7 & 4294967295L)) + ((int) (OooO0OO & 4294967295L))), 0.0f, (Function1) null);
            return;
        }
        long HISPj7KHQ72 = Wja3o2vx62.HISPj7KHQ7((C1187OooOoO0.Wja3o2vx62(oooOoO0) - ((int) (oooOoO.measuredSize >> 32))) - ((int) (HISPj7KHQ7 >> 32)), (int) (HISPj7KHQ7 & 4294967295L));
        long OooO0OO2 = oooOoO.OooO0OO();
        oooOoO.Oooo00O(Wja3o2vx62.HISPj7KHQ7(((int) (HISPj7KHQ72 >> 32)) + ((int) (OooO0OO2 >> 32)), ((int) (HISPj7KHQ72 & 4294967295L)) + ((int) (OooO0OO2 & 4294967295L))), 0.0f, (Function1) null);
    }
}
