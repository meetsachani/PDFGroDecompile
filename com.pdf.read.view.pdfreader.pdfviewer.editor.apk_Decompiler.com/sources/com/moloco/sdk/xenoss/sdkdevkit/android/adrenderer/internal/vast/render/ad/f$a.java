package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$1", f = "AdPlaylistControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class f$a extends SuspendLambda implements Function2<BsUTWEAMAI, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6682b;
    public final /* synthetic */ OyIbF7L6XB c;
    public final /* synthetic */ C6962OooOO0o d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$a(OyIbF7L6XB oyIbF7L6XB, C6962OooOO0o oooOO0o, C9872eyd3OXAZgV<? super f$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oyIbF7L6XB;
        this.d = oooOO0o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull BsUTWEAMAI bsUTWEAMAI, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f$a) create(bsUTWEAMAI, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f$a f_a = new f$a(this.c, this.d, eyd3oxazgv);
        f_a.f6682b = obj;
        return f_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.f6682b;
            if (bsUTWEAMAI instanceof DxDJysLV5r) {
                com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI2 = this.c.o0000OO;
                if (bsUTWEAMAI2 != null) {
                    x xVar = x.Companion;
                    List list = (List) bsUTWEAMAI2.o0000OOo;
                    if (list != null) {
                        C6938OooO0o0.cWbN6pumKk((C6940OooO0oo) bsUTWEAMAI2.o0000Oo0, list, xVar, 12);
                    }
                }
                this.c.cWbN6pumKk(new eyd3OXAZgV(((DxDJysLV5r) bsUTWEAMAI).HISPj7KHQ7));
            } else if (bsUTWEAMAI instanceof HISPj7KHQ7) {
                this.c.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7);
            } else if (bsUTWEAMAI instanceof eyd3OXAZgV) {
                com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI3 = this.c.o0000OO;
                if (bsUTWEAMAI3 != null) {
                    bsUTWEAMAI3.SJowARcXwM();
                }
                this.c.cWbN6pumKk(Wja3o2vx62.Wja3o2vx62);
            } else if (bsUTWEAMAI instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.Wja3o2vx62) {
                ((C6961OooO0oo) this.d).HISPj7KHQ7.destroy();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
