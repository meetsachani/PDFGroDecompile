package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$2", f = "AdPlaylistControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class f$b extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6683b;
    public final /* synthetic */ OyIbF7L6XB c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$b(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super f$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f$b) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f$b f_b = new f$b(this.c, eyd3oxazgv);
        f_b.f6683b = obj;
        return f_b;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.f6683b;
            if (dxDJysLV5r instanceof eyd3OXAZgV) {
                BsUTWEAMAI bsUTWEAMAI = this.c.o0000OO;
                if (bsUTWEAMAI != null) {
                    x xVar = x.Linear;
                    List list = (List) bsUTWEAMAI.o0000OOo;
                    if (list != null) {
                        C6938OooO0o0.cWbN6pumKk((C6940OooO0oo) bsUTWEAMAI.o0000Oo0, list, xVar, 12);
                    }
                }
                this.c.cWbN6pumKk(new eyd3OXAZgV(((eyd3OXAZgV) dxDJysLV5r).HISPj7KHQ7));
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62.HISPj7KHQ7)) {
                this.c.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7);
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62.DxDJysLV5r)) {
                this.c.cWbN6pumKk(Wja3o2vx62.SJowARcXwM);
                this.c.DxDJysLV5r();
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62.Wja3o2vx62)) {
                this.c.cWbN6pumKk(Wja3o2vx62.eyd3OXAZgV);
                OyIbF7L6XB oyIbF7L6XB = this.c;
                Object value = oyIbF7L6XB.o0000OOo.getValue();
                List list2 = oyIbF7L6XB.o0000OO0;
                C6962OooOO0o oooOO0o = (C6962OooOO0o) OooOO0.o0000O00(OooOO0.o0000oo(value, list2) + 1, list2);
                if (oooOO0o != null) {
                    oyIbF7L6XB.SJowARcXwM(oooOO0o);
                }
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62.eyd3OXAZgV)) {
                BsUTWEAMAI bsUTWEAMAI2 = this.c.o0000OO;
                if (bsUTWEAMAI2 != null) {
                    bsUTWEAMAI2.SJowARcXwM();
                }
                this.c.cWbN6pumKk(Wja3o2vx62.R7N8DF4OVS);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
