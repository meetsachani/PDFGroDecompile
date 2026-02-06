package com.grow.commondata.coroutine;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.grow.commondata.coroutine.BackgroundTaskKt$callBackgroundTaskLaunch$1", f = "BackgroundTask.kt", l = {}, m = "invokeSuspend")
final class BackgroundTaskKt$callBackgroundTaskLaunch$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $inputMethods;
    final /* synthetic */ Function0<Unit> $outputData;
    int label;

    @C8241eyd3OXAZgV(c = "com.grow.commondata.coroutine.BackgroundTaskKt$callBackgroundTaskLaunch$1$1", f = "BackgroundTask.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.grow.commondata.coroutine.BackgroundTaskKt$callBackgroundTaskLaunch$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(function0, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                function0.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Nullable
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackgroundTaskKt$callBackgroundTaskLaunch$1(Function0<Unit> function0, Function0<Unit> function02, C9872eyd3OXAZgV<? super BackgroundTaskKt$callBackgroundTaskLaunch$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$inputMethods = function0;
        this.$outputData = function02;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BackgroundTaskKt$callBackgroundTaskLaunch$1(this.$inputMethods, this.$outputData, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.$inputMethods.invoke();
            C8365OooOo0 HISPj7KHQ7 = C6375HISPj7KHQ7.HISPj7KHQ7();
            final Function0<Unit> function0 = this.$outputData;
            HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BackgroundTaskKt$callBackgroundTaskLaunch$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
