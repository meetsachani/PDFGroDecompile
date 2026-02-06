package com.moloco.sdk.internal.ilrd;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleUploadIntervalScheduler$1", f = "IlrdEventsRepository.kt", l = {}, m = "invokeSuspend")
public final class IlrdEventsRepository$h extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6288b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$h(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super IlrdEventsRepository$h> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.f6288b = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((IlrdEventsRepository$h) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new IlrdEventsRepository$h(this.f6288b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6288b.DxDJysLV5r();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
