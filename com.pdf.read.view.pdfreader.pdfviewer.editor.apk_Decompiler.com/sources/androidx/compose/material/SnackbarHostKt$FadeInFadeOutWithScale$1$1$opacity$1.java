package androidx.compose.material;

import androidx.compose.runtime.C0346OooO0Oo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2574Oooo0;
import oOOO0O0O.o00Ooo.C2577Oooo00o;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C3047OoooOoo;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C2594Ooooo00 $key;
    final /* synthetic */ C2574Oooo0 $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1(C2594Ooooo00 ooooo00, C2574Oooo0 oooo0) {
        super(0);
        this.$key = ooooo00;
        this.$state = oooo0;
    }

    public final void invoke() {
        if (!C8255OooO0o0.OooO0o(this.$key, this.$state.HISPj7KHQ7())) {
            List Wja3o2vx62 = this.$state.Wja3o2vx62();
            final C2594Ooooo00 ooooo00 = this.$key;
            C8182OooOOOo.oo0o0Oo(new Function1<C2577Oooo00o, Boolean>() {
                public final Boolean invoke(C2577Oooo00o oooo00o) {
                    C8255OooO0o0.OooOOO0(oooo00o, "it");
                    return Boolean.valueOf(C8255OooO0o0.OooO0o(oooo00o.eyd3OXAZgV(), ooooo00));
                }
            }, Wja3o2vx62);
            C3047OoooOoo eyd3OXAZgV = this.$state.eyd3OXAZgV();
            if (eyd3OXAZgV != null) {
                ((C0346OooO0Oo) eyd3OXAZgV).OooO0oo();
            }
        }
    }
}
