package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.HISPj7KHQ7;
import androidx.compose.foundation.text.selection.SJowARcXwM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CoreTextFieldKt$CoreTextField$onPositionedModifier$1 extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ OooO0o $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$onPositionedModifier$1(OooO0o oooO0o, boolean z, SJowARcXwM sJowARcXwM) {
        super(1);
        this.$state = oooO0o;
        this.$enabled = z;
        this.$manager = sJowARcXwM;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "it");
        this.$state.OooOO0o(oooO0Oo);
        if (this.$enabled) {
            if (this.$state.eyd3OXAZgV() == HandleState.Selection) {
                if (this.$state.OooO0o0()) {
                    this.$manager.Oooo0();
                } else {
                    this.$manager.OooOo00();
                }
                this.$state.OooOOo0(HISPj7KHQ7.OyIbF7L6XB(this.$manager, true));
                this.$state.OooOOOo(HISPj7KHQ7.OyIbF7L6XB(this.$manager, false));
            } else if (this.$state.eyd3OXAZgV() == HandleState.Cursor) {
                this.$state.OooOOO(HISPj7KHQ7.OyIbF7L6XB(this.$manager, true));
            }
        }
        OooO cWbN6pumKk = this.$state.cWbN6pumKk();
        if (cWbN6pumKk != null) {
            cWbN6pumKk.OooO0O0(oooO0Oo);
        }
    }
}
