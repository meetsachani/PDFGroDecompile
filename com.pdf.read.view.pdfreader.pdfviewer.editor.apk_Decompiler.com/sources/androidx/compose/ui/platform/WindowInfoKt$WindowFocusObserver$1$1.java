package androidx.compose.ui.platform;

import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.C6935OooO0oO;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000Oo0.C1270o0ooOO0;
import oOOO0O0O.o0000Oo0.o0ooOOo;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$1$1", f = "WindowInfo.kt", l = {47}, m = "invokeSuspend")
final class WindowInfoKt$WindowFocusObserver$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $callback;
    final /* synthetic */ C1270o0ooOO0 $windowInfo;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInfoKt$WindowFocusObserver$1$1(C1270o0ooOO0 o0oooo0, o00000O o00000o, C9872eyd3OXAZgV<? super WindowInfoKt$WindowFocusObserver$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$windowInfo = o0oooo0;
        this.$callback = o00000o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new WindowInfoKt$WindowFocusObserver$1$1(this.$windowInfo, this.$callback, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C1270o0ooOO0 o0oooo0 = this.$windowInfo;
            C8493OoooOOo OooO0O0 = BsUTWEAMAI.OooO0O0(new Function0<Boolean>() {
                public final Boolean invoke() {
                    return Boolean.valueOf(((o0ooOOo) o0oooo0).HISPj7KHQ7());
                }
            });
            C6935OooO0oO oooO0oO = new C6935OooO0oO(this.$callback, 1);
            this.label = 1;
            if (OooO0O0.collect(oooO0oO, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowInfoKt$WindowFocusObserver$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
