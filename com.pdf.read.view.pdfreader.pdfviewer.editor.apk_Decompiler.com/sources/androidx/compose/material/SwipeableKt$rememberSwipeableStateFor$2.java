package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SwipeableKt$rememberSwipeableStateFor$2 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C3036Oooo0oO $forceAnimationCheck;
    final /* synthetic */ Function1<Object, Unit> $onValueChange;
    final /* synthetic */ C0333OoooO00 $swipeableState;
    final /* synthetic */ Object $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableKt$rememberSwipeableStateFor$2(Object obj, C0333OoooO00 ooooO00, Function1<Object, Unit> function1, C3036Oooo0oO oooo0oO) {
        super(1);
        this.$value = obj;
        this.$swipeableState = ooooO00;
        this.$onValueChange = function1;
        this.$forceAnimationCheck = oooo0oO;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.o00oO0o.OooOo00, java.lang.Object] */
    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        if (!C8255OooO0o0.OooO0o(this.$value, this.$swipeableState.OooO0Oo())) {
            this.$onValueChange.invoke(this.$swipeableState.OooO0Oo());
            C3036Oooo0oO oooo0oO = this.$forceAnimationCheck;
            oooo0oO.setValue(Boolean.valueOf(!((Boolean) oooo0oO.getValue()).booleanValue()));
        }
        return new Object();
    }
}
