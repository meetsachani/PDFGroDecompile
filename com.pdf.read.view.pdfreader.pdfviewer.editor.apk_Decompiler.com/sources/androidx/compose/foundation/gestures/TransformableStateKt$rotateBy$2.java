package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0921OooOOO0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2", f = "TransformableState.kt", l = {}, m = "invokeSuspend")
final class TransformableStateKt$rotateBy$2 extends SuspendLambda implements Function2<C0921OooOOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ float $degrees;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$rotateBy$2(float f, C9872eyd3OXAZgV<? super TransformableStateKt$rotateBy$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$degrees = f;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TransformableStateKt$rotateBy$2 transformableStateKt$rotateBy$2 = new TransformableStateKt$rotateBy$2(this.$degrees, eyd3oxazgv);
        transformableStateKt$rotateBy$2.L$0 = obj;
        return transformableStateKt$rotateBy$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((C0921OooOOO0) null, (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj2);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        C2371HISPj7KHQ7.OooOo00(this.L$0);
        int i = eyd3OXAZgV.HISPj7KHQ7;
        long unused = eyd3OXAZgV.Zero;
        throw null;
    }

    public final Object invoke(C0921OooOOO0 oooOOO0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TransformableStateKt$rotateBy$2) create(oooOOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
