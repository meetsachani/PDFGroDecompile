package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$1", f = "SimplifiedExoPlayer.kt", l = {}, m = "invokeSuspend")
public final class c$a extends SuspendLambda implements Function2<eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6781b;
    public final /* synthetic */ cWbN6pumKk c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super c$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = cwbn6pumkk;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull eyd3OXAZgV eyd3oxazgv, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        return ((c$a) create(eyd3oxazgv, eyd3oxazgv2)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        c$a c_a = new c$a(this.c, eyd3oxazgv);
        c_a.f6781b = obj;
        return c_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (((eyd3OXAZgV) this.f6781b).HISPj7KHQ7) {
                cWbN6pumKk cwbn6pumkk = this.c;
                o0ooOOo o0ooooo = cwbn6pumkk.o000Ooo;
                if (o0ooooo != null) {
                    o0ooooo.Wja3o2vx62((CancellationException) null);
                }
                cwbn6pumkk.o000Ooo = HISPj7KHQ7.SJowARcXwM(cwbn6pumkk.o0000OOo, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$g(cwbn6pumkk, (C9872eyd3OXAZgV<? super c$g>) null), 3);
            } else {
                o0ooOOo o0ooooo2 = this.c.o000Ooo;
                if (o0ooooo2 != null) {
                    o0ooooo2.Wja3o2vx62((CancellationException) null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
