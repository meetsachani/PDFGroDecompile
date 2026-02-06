package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$4", f = "Companion.kt", l = {60}, m = "invokeSuspend")
public final class a$d extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6698b;
    public final /* synthetic */ OooO00o c;
    public final /* synthetic */ Function0<Unit> d;

    public static final class a extends Lambda implements Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> {
        public final /* synthetic */ OooO00o a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f6699b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooO00o oooO00o, Function0<Unit> function0) {
            super(2);
            this.a = oooO00o;
            this.f6699b = function0;
        }

        public final void a(long j, long j2) {
            Unit unit;
            OooO00o oooO00o = this.a;
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(C8255OooO0o0.OooO0O0((int) eyd3OXAZgV.R7N8DF4OVS(j)), C8255OooO0o0.OooO0O0((int) eyd3OXAZgV.cWbN6pumKk(j)));
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS r7n8df4ovs2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS) oooO00o;
            r7n8df4ovs2.getClass();
            r7n8df4ovs2.o0000o0 = r7n8df4ovs;
            Function0<Unit> function0 = this.f6699b;
            if (function0 != null) {
                function0.invoke();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS) this.a).DxDJysLV5r(new R7N8DF4OVS(C8255OooO0o0.OooO0O0((int) eyd3OXAZgV.R7N8DF4OVS(j)), C8255OooO0o0.OooO0O0((int) eyd3OXAZgV.cWbN6pumKk(j))));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((eyd3OXAZgV) obj).OooO0OO(), ((eyd3OXAZgV) obj2).OooO0OO());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$d(OooO00o oooO00o, Function0<Unit> function0, C9872eyd3OXAZgV<? super a$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO00o;
        this.d = function0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooOOOO oooOOOO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((a$d) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        a$d a_d = new a$d(this.c, this.d, eyd3oxazgv);
        a_d.f6698b = obj;
        return a_d;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            a aVar = new a(this.c, this.d);
            this.a = 1;
            if (HISPj7KHQ7.OooO0O0((OooOOOO) this.f6698b, aVar, this) == coroutineSingletons) {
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
