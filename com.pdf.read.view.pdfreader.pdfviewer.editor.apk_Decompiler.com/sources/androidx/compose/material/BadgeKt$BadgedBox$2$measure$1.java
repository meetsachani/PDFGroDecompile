package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BadgeKt$BadgedBox$2$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $anchorPlaceable;
    final /* synthetic */ C1186OooOoO $badgePlaceable;
    final /* synthetic */ C1179OooOOOo $this_Layout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BadgeKt$BadgedBox$2$measure$1(C1186OooOoO oooOoO, C1179OooOOOo oooOOOo, C1186OooOoO oooOoO2) {
        super(1);
        this.$badgePlaceable = oooOoO;
        this.$this_Layout = oooOOOo;
        this.$anchorPlaceable = oooOoO2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        float BsUTWEAMAI = this.$badgePlaceable.OooOoOO() > this.$this_Layout.OooOo00(cWbN6pumKk.DxDJysLV5r()) * 2 ? cWbN6pumKk.BsUTWEAMAI() : cWbN6pumKk.eyd3OXAZgV();
        C1187OooOoO0.OooO00o(oooOoO0, this.$anchorPlaceable, 0, 0);
        C1187OooOoO0.OooO00o(oooOoO0, this.$badgePlaceable, this.$this_Layout.OooOo00(BsUTWEAMAI) + this.$anchorPlaceable.OooOoOO(), (-this.$badgePlaceable.OooO0oO()) / 2);
    }
}
