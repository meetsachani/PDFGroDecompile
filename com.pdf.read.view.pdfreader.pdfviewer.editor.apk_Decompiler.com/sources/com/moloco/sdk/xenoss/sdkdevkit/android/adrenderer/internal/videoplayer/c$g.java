package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$startPlaybackProgressJob$1", f = "SimplifiedExoPlayer.kt", l = {328}, m = "invokeSuspend")
public final class c$g extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cWbN6pumKk f6783b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$g(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super c$g> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6783b = cwbn6pumkk;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c$g) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$g(this.f6783b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0 || i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            do {
                cWbN6pumKk cwbn6pumkk = this.f6783b;
                C4159OooOo0o oooOo0o = cwbn6pumkk.o0000oo0;
                if (oooOo0o != null) {
                    C6954OooO0o0 oooO0o0 = new C6954OooO0o0(oooOo0o.OooooOo(), oooOo0o.o0OoOo0());
                    C7031OooOo0o oooOo0o2 = cwbn6pumkk.o0000Oo0;
                    oooOo0o2.getClass();
                    oooOo0o2.OooO0o0((Object) null, oooO0o0);
                }
                this.a = 1;
            } while (HISPj7KHQ7.DxDJysLV5r(500, this) != coroutineSingletons);
            return coroutineSingletons;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
