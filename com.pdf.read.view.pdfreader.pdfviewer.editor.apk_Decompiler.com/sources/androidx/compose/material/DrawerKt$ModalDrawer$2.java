package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class DrawerKt$ModalDrawer$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ C2567OooOoO0 $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ long $scrimColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$ModalDrawer$2(Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, OooO0O0 oooO0O0, C2567OooOoO0 oooOoO0, boolean z, C1113Oooo0o oooo0o, float f, long j, long j2, long j3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$drawerContent = function3;
        this.$modifier = oooO0O0;
        this.$drawerState = oooOoO0;
        this.$gesturesEnabled = z;
        this.$drawerShape = oooo0o;
        this.$drawerElevation = f;
        this.$drawerBackgroundColor = j;
        this.$drawerContentColor = j2;
        this.$scrimColor = j3;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0308OooOOOo.HISPj7KHQ7(this.$drawerContent, this.$modifier, this.$drawerState, this.$gesturesEnabled, this.$drawerShape, this.$drawerElevation, this.$drawerBackgroundColor, this.$drawerContentColor, this.$scrimColor, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
