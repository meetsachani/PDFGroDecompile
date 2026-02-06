package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;

final class BadgeKt$Badge$1$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty$1;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0974OooOoo $this_Row;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BadgeKt$Badge$1$1(Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, C0974OooOoo oooOoo, int i, int i2) {
        super(2);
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
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        OooOOO Wja3o2vx62 = OooOOO.Wja3o2vx62(((C2613o00o0O) ((DxDJysLV5r) cwbn6pumkk).OooOOOO(C0345OooooOo.Wja3o2vx62())).eyd3OXAZgV(), 0, cWbN6pumKk.BadgeContentFontSize, (C1338OooO00o) null, (cWbN6pumKk) null, 262141);
        final Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        final C0974OooOoo oooOoo = this.$this_Row;
        final int i2 = this.$$dirty;
        final int i3 = this.$$dirty$1;
        C0341Ooooo00.HISPj7KHQ7(Wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 915155142, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                function3.invoke(oooOoo, cwbn6pumkk, Integer.valueOf((i2 & 14) | ((i3 >> 6) & 112)));
            }
        }), cwbn6pumkk, 48);
    }
}
