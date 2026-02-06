package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2539BsUTWEAMAI;

final class DrawerKt$rememberBottomDrawerState$2 extends Lambda implements Function0<C2539BsUTWEAMAI> {
    final /* synthetic */ Function1<BottomDrawerValue, Boolean> $confirmStateChange;
    final /* synthetic */ BottomDrawerValue $initialValue;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$rememberBottomDrawerState$2(BottomDrawerValue bottomDrawerValue, Function1<? super BottomDrawerValue, Boolean> function1) {
        super(0);
        this.$initialValue = bottomDrawerValue;
        this.$confirmStateChange = function1;
    }

    public final C2539BsUTWEAMAI invoke() {
        return new C2539BsUTWEAMAI(this.$initialValue, this.$confirmStateChange);
    }
}
