package com.moloco.sdk.internal.publisher;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$1", f = "Banner.kt", l = {}, m = "invokeSuspend")
public final class m$f extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6317b;

    public m$f(C9872eyd3OXAZgV<? super m$f> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((m$f) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        m$f m_f = new m$f(eyd3oxazgv);
        m_f.f6317b = ((Boolean) obj).booleanValue();
        return m_f;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Boolean.valueOf(!this.f6317b);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
