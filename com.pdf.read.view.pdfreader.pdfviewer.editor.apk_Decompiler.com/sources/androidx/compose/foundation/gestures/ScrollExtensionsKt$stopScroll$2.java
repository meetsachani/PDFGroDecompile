package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", f = "ScrollExtensions.kt", l = {}, m = "invokeSuspend")
final class ScrollExtensionsKt$stopScroll$2 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public ScrollExtensionsKt$stopScroll$2(C9872eyd3OXAZgV<? super ScrollExtensionsKt$stopScroll$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ScrollExtensionsKt$stopScroll$2(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScrollExtensionsKt$stopScroll$2) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
