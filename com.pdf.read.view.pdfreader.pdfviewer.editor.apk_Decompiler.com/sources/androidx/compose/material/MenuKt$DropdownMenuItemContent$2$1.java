package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

final class MenuKt$DropdownMenuItemContent$2$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty$1;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0974OooOoo $this_Row;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MenuKt$DropdownMenuItemContent$2$1(boolean z, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, C0974OooOoo oooOoo, int i, int i2) {
        super(2);
        this.$enabled = z;
        this.$content = function3;
        this.$this_Row = oooOoo;
        this.$$dirty = i;
        this.$$dirty$1 = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r;
        float OooOoo0;
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r2.OoooO0()) {
                dxDJysLV5r2.o0OoOo0();
                return;
            }
        }
        if (this.$enabled) {
            dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r.o0ooOO0(-1945695285);
            OooOoo0 = C8259OooOO0O.OooOooO(dxDJysLV5r);
        } else {
            dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r.o0ooOO0(-1945695262);
            OooOoo0 = C8259OooOO0O.OooOoo0(dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        final Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        final C0974OooOoo oooOoo = this.$this_Row;
        final int i2 = this.$$dirty;
        final int i3 = this.$$dirty$1;
        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(OooOoo0))}, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, -1705995688, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                function3.invoke(oooOoo, cwbn6pumkk, Integer.valueOf((i2 & 14) | ((i3 >> 12) & 112)));
            }
        }), cwbn6pumkk, 56);
    }
}
