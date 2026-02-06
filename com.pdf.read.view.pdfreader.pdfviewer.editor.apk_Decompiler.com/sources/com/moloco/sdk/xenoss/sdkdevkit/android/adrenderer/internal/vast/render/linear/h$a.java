package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6924OooOo0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1", f = "LinearGoNextAction.kt", l = {126}, m = "invokeSuspend")
public final class h$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cWbN6pumKk f6775b;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1$1", f = "LinearGoNextAction.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8207OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ int f6776b;
        public final /* synthetic */ cWbN6pumKk c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = cwbn6pumkk;
        }

        @Nullable
        public final Object a(int i, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(new C8207OooO0oO(i), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(this.c, eyd3oxazgv);
            aVar.f6776b = ((C8207OooO0oO) obj).HISPj7KHQ7();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((C8207OooO0oO) obj).HISPj7KHQ7(), (C9872eyd3OXAZgV) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                int i = this.f6776b;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                this.c.getClass();
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", "Updating countdown to " + String.valueOf(((long) i) & 4294967295L), (Throwable) null, false, 12, (Object) null);
                this.c.o0000Oo0 = i;
                StringBuilder sb = new StringBuilder("Propagating state: ");
                Object obj2 = eyd3OXAZgV.HISPj7KHQ7;
                sb.append(i == 0 ? obj2 : new DxDJysLV5r(i));
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", sb.toString(), (Throwable) null, false, 12, (Object) null);
                C7031OooOo0o oooOo0o = this.c.o0000Oo;
                if (i != 0) {
                    obj2 = new DxDJysLV5r(i);
                }
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, obj2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$a(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super h$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6775b = cwbn6pumkk;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((h$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new h$a(this.f6775b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C8492OoooOOO ooooOOO;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            cWbN6pumKk cwbn6pumkk = this.f6775b;
            C6924OooOo0 oooOo0 = cwbn6pumkk.o0000OOO;
            if (oooOo0 == null) {
                cwbn6pumkk.o0000OOO = new C6924OooOo0(cwbn6pumkk.o0000Oo0, cwbn6pumkk.o0000OO);
            } else {
                C8492OoooOOO DxDJysLV5r = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.DxDJysLV5r(cwbn6pumkk.o0000Oo0, oooOo0.HISPj7KHQ7);
                C7031OooOo0o oooOo0o = oooOo0.Wja3o2vx62;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, DxDJysLV5r);
            }
            cWbN6pumKk cwbn6pumkk2 = this.f6775b;
            C6924OooOo0 oooOo02 = cwbn6pumkk2.o0000OOO;
            if (!(oooOo02 == null || (ooooOOO = oooOo02.eyd3OXAZgV) == null)) {
                a aVar = new a(cwbn6pumkk2, (C9872eyd3OXAZgV<? super a>) null);
                this.a = 1;
                if (BsUTWEAMAI.cWbN6pumKk(ooooOOO, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
