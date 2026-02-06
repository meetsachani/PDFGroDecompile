package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2565OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DismissState$Companion$Saver$2 extends Lambda implements Function1<DismissValue, C2565OooOo0o> {
    final /* synthetic */ Function1<DismissValue, Boolean> $confirmStateChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DismissState$Companion$Saver$2(Function1<? super DismissValue, Boolean> function1) {
        super(1);
        this.$confirmStateChange = function1;
    }

    public final C2565OooOo0o invoke(DismissValue dismissValue) {
        C8255OooO0o0.OooOOO0(dismissValue, "it");
        return new C2565OooOo0o(dismissValue, this.$confirmStateChange);
    }
}
