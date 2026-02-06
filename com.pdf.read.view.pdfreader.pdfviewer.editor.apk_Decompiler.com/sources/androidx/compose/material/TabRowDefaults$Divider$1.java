package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabRowDefaults$Divider$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $thickness;
    final /* synthetic */ C0335OoooOO0 $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowDefaults$Divider$1(C0335OoooOO0 ooooOO0, OooO0O0 oooO0O0, float f, long j, int i, int i2) {
        super(2);
        this.$tmp0_rcvr = ooooOO0;
        this.$modifier = oooO0O0;
        this.$thickness = f;
        this.$color = j;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0335OoooOO0 ooooOO0 = this.$tmp0_rcvr;
        OooO0O0 oooO0O0 = this.$modifier;
        ooooOO0.HISPj7KHQ7(this.$thickness, this.$$changed | 1, this.$$default, this.$color, oooO0O0, cwbn6pumkk);
    }
}
