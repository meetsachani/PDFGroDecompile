package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.InitializationHandler$awaitAdFactory$adFactory$1", f = "InitializationHandler.kt", l = {}, m = "invokeSuspend")
public final class v$c extends SuspendLambda implements Function2<BsUTWEAMAI, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6355b;

    public v$c(C9872eyd3OXAZgV<? super v$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable BsUTWEAMAI bsUTWEAMAI, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((v$c) create(bsUTWEAMAI, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        v$c v_c = new v$c(eyd3oxazgv);
        v_c.f6355b = obj;
        return v_c;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Boolean.valueOf(((BsUTWEAMAI) this.f6355b) != null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
