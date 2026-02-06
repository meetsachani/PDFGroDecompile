package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToVisualMetricsChanges$1", f = "MraidBaseAd.kt", l = {}, m = "invokeSuspend")
public final class e$f extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6495b;
    public final /* synthetic */ BsUTWEAMAI c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$f(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super e$f> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = bsUTWEAMAI;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$f) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        e$f e_f = new e$f(this.c, eyd3oxazgv);
        e_f.f6495b = ((Boolean) obj).booleanValue();
        return e_f;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            boolean z = this.f6495b;
            R7N8DF4OVS r7n8df4ovs = this.c.o0000OoO;
            r7n8df4ovs.getClass();
            r7n8df4ovs.cWbN6pumKk("mraidbridge.setIsViewable(" + z + ')');
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
