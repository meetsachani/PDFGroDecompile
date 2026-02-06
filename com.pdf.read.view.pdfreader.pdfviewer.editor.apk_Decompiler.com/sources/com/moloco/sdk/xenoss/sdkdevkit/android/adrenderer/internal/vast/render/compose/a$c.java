package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.res.Resources;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$3", f = "Companion.kt", l = {51}, m = "invokeSuspend")
public final class a$c extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6697b;
    public final /* synthetic */ OooO00o c;

    public static final class a extends Lambda implements Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> {
        public final /* synthetic */ OooO00o a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooO00o oooO00o) {
            super(2);
            this.a = oooO00o;
        }

        public final void a(long j, long j2) {
            OooO00o oooO00o = this.a;
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(((float) ((int) eyd3OXAZgV.R7N8DF4OVS(j))) / Resources.getSystem().getDisplayMetrics().density, ((float) ((int) eyd3OXAZgV.cWbN6pumKk(j))) / Resources.getSystem().getDisplayMetrics().density);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS r7n8df4ovs2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS) oooO00o;
            r7n8df4ovs2.getClass();
            r7n8df4ovs2.o0000o0 = r7n8df4ovs;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((eyd3OXAZgV) obj).OooO0OO(), ((eyd3OXAZgV) obj2).OooO0OO());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$c(OooO00o oooO00o, C9872eyd3OXAZgV<? super a$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO00o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooOOOO oooOOOO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((a$c) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        a$c a_c = new a$c(this.c, eyd3oxazgv);
        a_c.f6697b = obj;
        return a_c;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            a aVar = new a(this.c);
            this.a = 1;
            if (HISPj7KHQ7.OooO0O0((OooOOOO) this.f6697b, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
