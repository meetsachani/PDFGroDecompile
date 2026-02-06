package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2539BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BottomDrawerState$Companion$Saver$2 extends Lambda implements Function1<BottomDrawerValue, C2539BsUTWEAMAI> {
    final /* synthetic */ Function1<BottomDrawerValue, Boolean> $confirmStateChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomDrawerState$Companion$Saver$2(Function1<? super BottomDrawerValue, Boolean> function1) {
        super(1);
        this.$confirmStateChange = function1;
    }

    public final C2539BsUTWEAMAI invoke(BottomDrawerValue bottomDrawerValue) {
        C8255OooO0o0.OooOOO0(bottomDrawerValue, "it");
        return new C2539BsUTWEAMAI(bottomDrawerValue, this.$confirmStateChange);
    }
}
