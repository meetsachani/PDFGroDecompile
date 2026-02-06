package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TabKt$TabBaselineLayout$2$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ Integer $firstBaseline;
    final /* synthetic */ C1186OooOoO $iconPlaceable;
    final /* synthetic */ Integer $lastBaseline;
    final /* synthetic */ int $tabHeight;
    final /* synthetic */ int $tabWidth;
    final /* synthetic */ C1186OooOoO $textPlaceable;
    final /* synthetic */ C1179OooOOOo $this_Layout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabKt$TabBaselineLayout$2$measure$1(C1186OooOoO oooOoO, C1186OooOoO oooOoO2, C1179OooOOOo oooOOOo, int i, int i2, Integer num, Integer num2) {
        super(1);
        this.$textPlaceable = oooOoO;
        this.$iconPlaceable = oooOoO2;
        this.$this_Layout = oooOOOo;
        this.$tabWidth = i;
        this.$tabHeight = i2;
        this.$firstBaseline = num;
        this.$lastBaseline = num2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C1186OooOoO oooOoO;
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1186OooOoO oooOoO2 = this.$textPlaceable;
        if (oooOoO2 != null && (oooOoO = this.$iconPlaceable) != null) {
            C1179OooOOOo oooOOOo = this.$this_Layout;
            int i = this.$tabWidth;
            int i2 = this.$tabHeight;
            Integer num = this.$firstBaseline;
            C8255OooO0o0.OooOO0(num);
            int intValue = num.intValue();
            Integer num2 = this.$lastBaseline;
            C8255OooO0o0.OooOO0(num2);
            C0331OoooO.SJowARcXwM(oooOoO0, oooOOOo, oooOoO2, oooOoO, i, i2, intValue, num2.intValue());
        } else if (oooOoO2 != null) {
            int i3 = this.$tabHeight;
            int i4 = C0331OoooO.HISPj7KHQ7;
            C1187OooOoO0.OooO00o(oooOoO0, oooOoO2, 0, (i3 - oooOoO2.OooO0oO()) / 2);
        } else {
            C1186OooOoO oooOoO3 = this.$iconPlaceable;
            if (oooOoO3 != null) {
                int i5 = this.$tabHeight;
                int i6 = C0331OoooO.HISPj7KHQ7;
                C1187OooOoO0.OooO00o(oooOoO0, oooOoO3, 0, (i5 - oooOoO3.OooO0oO()) / 2);
            }
        }
    }
}
