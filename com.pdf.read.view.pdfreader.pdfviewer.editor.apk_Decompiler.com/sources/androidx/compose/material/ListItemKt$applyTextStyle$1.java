package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;

final class ListItemKt$applyTextStyle$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ float $contentAlpha;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ OooOOO $textStyle;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListItemKt$applyTextStyle$1(float f, OooOOO oooOOO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        super(2);
        this.$contentAlpha = f;
        this.$textStyle = oooOOO;
        this.$icon = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        final OooOOO oooOOO = this.$textStyle;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$icon;
        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(this.$contentAlpha))}, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 1665877604, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                if ((i & 11) == 2) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                C0341Ooooo00.HISPj7KHQ7(oooOOO, function2, cwbn6pumkk, 0);
            }
        }), cwbn6pumkk, 56);
    }
}
