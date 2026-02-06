package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;

final class TextFieldImplKt$Decoration$colorAndEmphasis$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Float $contentAlpha;
    final /* synthetic */ long $contentColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$Decoration$colorAndEmphasis$1(long j, Float f, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$contentColor = j;
        this.$contentAlpha = f;
        this.$content = function2;
        this.$$dirty = i;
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
        final Float f = this.$contentAlpha;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        final int i2 = this.$$dirty;
        final long j = this.$contentColor;
        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0O.HISPj7KHQ7().eyd3OXAZgV(new OooOO0O(this.$contentColor))}, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, -1132188434, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                if (f != null) {
                    DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                    dxDJysLV5r2.o0ooOO0(-452622131);
                    BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(f)}, function2, dxDJysLV5r2, ((i2 >> 6) & 112) | 8);
                    dxDJysLV5r2.OooOo(false);
                    return;
                }
                DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
                dxDJysLV5r3.o0ooOO0(-452621951);
                BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(OooOO0O.OooO0O0(j)))}, function2, dxDJysLV5r3, ((i2 >> 6) & 112) | 8);
                dxDJysLV5r3.OooOo(false);
            }
        }), cwbn6pumkk, 56);
    }
}
