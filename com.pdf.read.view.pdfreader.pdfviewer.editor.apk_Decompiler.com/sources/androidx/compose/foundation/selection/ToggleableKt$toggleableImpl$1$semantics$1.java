package androidx.compose.foundation.selection;

import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ToggleableKt$toggleableImpl$1$semantics$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C1292BsUTWEAMAI $role;
    final /* synthetic */ ToggleableState $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleableImpl$1$semantics$1(C1292BsUTWEAMAI bsUTWEAMAI, ToggleableState toggleableState, boolean z, Function0<Unit> function0) {
        super(1);
        this.$role = bsUTWEAMAI;
        this.$state = toggleableState;
        this.$enabled = z;
        this.$onClick = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        C1292BsUTWEAMAI bsUTWEAMAI = this.$role;
        if (bsUTWEAMAI != null) {
            OooO0OO.OooO(oooO0Oo, bsUTWEAMAI.SJowARcXwM());
        }
        OooO0OO.OooOOO0(oooO0Oo, this.$state);
        final Function0<Unit> function0 = this.$onClick;
        OooO0OO.R7N8DF4OVS(oooO0Oo, new Function0<Boolean>() {
            public final Boolean invoke() {
                function0.invoke();
                return Boolean.TRUE;
            }
        });
        if (!this.$enabled) {
            OooO0OO.Wja3o2vx62(oooO0Oo);
        }
    }
}
