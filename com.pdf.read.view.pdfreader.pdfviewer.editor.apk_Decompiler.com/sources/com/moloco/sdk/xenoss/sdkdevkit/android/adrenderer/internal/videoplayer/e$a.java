package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.VisibilityAwareVideoPlayer$1", f = "VisibilityAwareVideoPlayer.kt", l = {}, m = "invokeSuspend")
public final class e$a extends SuspendLambda implements Function3<Boolean, Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6784b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ OyIbF7L6XB d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$a(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super e$a> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.d = oyIbF7L6XB;
    }

    @Nullable
    public final Object a(boolean z, boolean z2, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        e$a e_a = new e$a(this.d, eyd3oxazgv);
        e_a.f6784b = z;
        e_a.c = z2;
        return e_a.invokeSuspend(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (C9872eyd3OXAZgV) obj3);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            boolean z = this.f6784b;
            boolean z2 = this.c;
            if (!z || !z2) {
                this.d.o0000OO0.pause();
            } else {
                this.d.o0000OO0.play();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
