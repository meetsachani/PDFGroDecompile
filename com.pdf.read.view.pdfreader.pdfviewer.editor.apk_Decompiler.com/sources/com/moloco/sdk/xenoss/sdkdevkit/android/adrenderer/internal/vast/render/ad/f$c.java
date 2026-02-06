package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.b;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$3", f = "AdPlaylistControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class f$c extends SuspendLambda implements Function2<b, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6684b;
    public final /* synthetic */ OyIbF7L6XB c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$c(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super f$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull b bVar, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f$c) create(bVar, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f$c f_c = new f$c(this.c, eyd3oxazgv);
        f_c.f6684b = obj;
        return f_c;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i = BsUTWEAMAI.HISPj7KHQ7[((b) this.f6684b).ordinal()];
            if (i == 1) {
                this.c.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7);
            } else if (i == 2) {
                BsUTWEAMAI bsUTWEAMAI = this.c.o0000OO;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.SJowARcXwM();
                }
                this.c.cWbN6pumKk(Wja3o2vx62.DxDJysLV5r);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
