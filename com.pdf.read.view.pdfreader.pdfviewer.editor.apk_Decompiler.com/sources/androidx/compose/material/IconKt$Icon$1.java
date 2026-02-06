package androidx.compose.material;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class IconKt$Icon$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ HISPj7KHQ7 $painter;
    final /* synthetic */ long $tint;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IconKt$Icon$1(HISPj7KHQ7 hISPj7KHQ7, String str, OooO0O0 oooO0O0, long j, int i, int i2) {
        super(2);
        this.$painter = hISPj7KHQ7;
        this.$contentDescription = str;
        this.$modifier = oooO0O0;
        this.$tint = j;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooOo00.HISPj7KHQ7(this.$painter, this.$contentDescription, this.$modifier, this.$tint, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
