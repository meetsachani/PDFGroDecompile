package com.example.basemodule.ads.auto_interstitial;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0oOoOO0.C6375HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.example.basemodule.ads.auto_interstitial.AutoIntAdHelper$runWithDelay$1", f = "AutoIntAdHelper.kt", l = {134}, m = "invokeSuspend")
final class AutoIntAdHelper$runWithDelay$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ Function0<Unit> $task;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    @C8241eyd3OXAZgV(c = "com.example.basemodule.ads.auto_interstitial.AutoIntAdHelper$runWithDelay$1$1", f = "AutoIntAdHelper.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.example.basemodule.ads.auto_interstitial.AutoIntAdHelper$runWithDelay$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(function0, hISPj7KHQ7, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                function0.invoke();
                hISPj7KHQ7.OooO0o0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AutoIntAdHelper$runWithDelay$1(long j, Function0<Unit> function0, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super AutoIntAdHelper$runWithDelay$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$delayMillis = j;
        this.$task = function0;
        this.this$0 = hISPj7KHQ7;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AutoIntAdHelper$runWithDelay$1(this.$delayMillis, this.$task, this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            long j = this.$delayMillis;
            this.label = 1;
            if (HISPj7KHQ7.DxDJysLV5r(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8365OooOo0 HISPj7KHQ7 = C6375HISPj7KHQ7.HISPj7KHQ7();
        final Function0<Unit> function0 = this.$task;
        final HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AutoIntAdHelper$runWithDelay$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
