package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$2", f = "AggregatedBanner.kt", l = {}, m = "invokeSuspend")
public final class b$a$d extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6439b;
    public final /* synthetic */ cWbN6pumKk c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a$d(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super b$a$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = cwbn6pumkk;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$a$d) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        b$a$d b_a_d = new b$a$d(this.c, eyd3oxazgv);
        b_a_d.f6439b = ((Boolean) obj).booleanValue();
        return b_a_d;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            boolean z = this.f6439b;
            C7031OooOo0o oooOo0o = this.c.o0000OO0;
            Boolean valueOf = Boolean.valueOf(z);
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, valueOf);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
