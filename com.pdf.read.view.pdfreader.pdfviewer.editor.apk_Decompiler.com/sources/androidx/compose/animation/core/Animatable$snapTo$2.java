package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", l = {}, m = "invokeSuspend")
final class Animatable$snapTo$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $targetValue;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Animatable$snapTo$2(HISPj7KHQ7 hISPj7KHQ7, Object obj, C9872eyd3OXAZgV<? super Animatable$snapTo$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$targetValue = obj;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Animatable$snapTo$2(this.this$0, this.$targetValue, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7.Wja3o2vx62(this.this$0);
            Object HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(this.this$0, this.$targetValue);
            this.this$0.cWbN6pumKk().OooO0OO(HISPj7KHQ7);
            HISPj7KHQ7.eyd3OXAZgV(this.this$0, HISPj7KHQ7);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Animatable$snapTo$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
