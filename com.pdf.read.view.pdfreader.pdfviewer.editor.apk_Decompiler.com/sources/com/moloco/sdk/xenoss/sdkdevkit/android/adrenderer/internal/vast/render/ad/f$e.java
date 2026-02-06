package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$canReplay$1", f = "AdPlaylistControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class f$e extends SuspendLambda implements Function3<C6962OooOO0o, Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6686b;
    public /* synthetic */ Object c;
    public final /* synthetic */ OyIbF7L6XB d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$e(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super f$e> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.d = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable C6962OooOO0o oooOO0o, @Nullable Boolean bool, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        f$e f_e = new f$e(this.d, eyd3oxazgv);
        f_e.f6686b = oooOO0o;
        f_e.c = bool;
        return f_e.invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6962OooOO0o oooOO0o = (C6962OooOO0o) this.f6686b;
            return Boolean.valueOf(oooOO0o != null && oooOO0o.equals(OooOO0.o000OO(this.d.o0000OO0)) && !C8255OooO0o0.OooO0o((Boolean) this.c, Boolean.TRUE));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
