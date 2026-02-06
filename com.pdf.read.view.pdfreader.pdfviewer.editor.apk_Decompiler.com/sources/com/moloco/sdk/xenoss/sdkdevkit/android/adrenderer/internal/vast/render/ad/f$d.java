package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.l;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$4", f = "AdPlaylistControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class f$d extends SuspendLambda implements Function2<l, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6685b;
    public final /* synthetic */ OyIbF7L6XB c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$d(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super f$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull l lVar, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f$d) create(lVar, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f$d f_d = new f$d(this.c, eyd3oxazgv);
        f_d.f6685b = obj;
        return f_d;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i = R7N8DF4OVS.HISPj7KHQ7[((l) this.f6685b).ordinal()];
            if (i == 1) {
                this.c.cWbN6pumKk(Wja3o2vx62.SJowARcXwM);
                this.c.DxDJysLV5r();
            } else if (i == 2) {
                this.c.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
