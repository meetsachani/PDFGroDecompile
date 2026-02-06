package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DrawerKt$BottomDrawerScrim$dismissModifier$2$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ String $closeDrawer;
    final /* synthetic */ Function0<Unit> $onDismiss;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$BottomDrawerScrim$dismissModifier$2$1(String str, Function0<Unit> function0) {
        super(1);
        this.$closeDrawer = str;
        this.$onDismiss = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        OooO0OO.OooO00o(oooO0Oo, this.$closeDrawer);
        final Function0<Unit> function0 = this.$onDismiss;
        OooO0OO.R7N8DF4OVS(oooO0Oo, new Function0<Boolean>() {
            public final Boolean invoke() {
                function0.invoke();
                return Boolean.TRUE;
            }
        });
    }
}
