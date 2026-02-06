package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DrawerState$Companion$Saver$2 extends Lambda implements Function1<DrawerValue, C2567OooOoO0> {
    final /* synthetic */ Function1<DrawerValue, Boolean> $confirmStateChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerState$Companion$Saver$2(Function1<? super DrawerValue, Boolean> function1) {
        super(1);
        this.$confirmStateChange = function1;
    }

    public final C2567OooOoO0 invoke(DrawerValue drawerValue) {
        C8255OooO0o0.OooOOO0(drawerValue, "it");
        return new C2567OooOoO0(drawerValue, this.$confirmStateChange);
    }
}
