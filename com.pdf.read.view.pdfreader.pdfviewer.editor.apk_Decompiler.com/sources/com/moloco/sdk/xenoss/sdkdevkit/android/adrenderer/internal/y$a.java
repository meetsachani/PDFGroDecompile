package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticAdLoad$load$1", f = "StaticAdLoad.kt", l = {23}, m = "invokeSuspend")
public final class y$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6925OooOo0O f6802b;
    public final /* synthetic */ long c;
    public final /* synthetic */ eyd3OXAZgV d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y$a(C6925OooOo0O oooOo0O, long j, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super y$a> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6802b = oooOo0O;
        this.c = j;
        this.d = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((y$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new y$a(this.f6802b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        eyd3OXAZgV eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6925OooOo0O oooOo0O = this.f6802b;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62 wja3o2vx62 = oooOo0O.o0000OOO;
            long j = this.c;
            this.a = 1;
            wja3o2vx62.getClass();
            int i2 = C8374OooOooO.HISPj7KHQ7;
            obj = HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7, new a$a(wja3o2vx62, oooOo0O.o0000OO0, j, (C9872eyd3OXAZgV<? super a$a>) null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        if (oooOOO0 instanceof C6861OooOO0o) {
            C7031OooOo0o oooOo0o = this.f6802b.o0000OOo;
            Boolean bool = Boolean.TRUE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
            eyd3OXAZgV eyd3oxazgv2 = this.d;
            if (eyd3oxazgv2 != null) {
                eyd3oxazgv2.a();
            }
        } else if ((oooOOO0 instanceof OooOO0O) && (eyd3oxazgv = this.d) != null) {
            eyd3oxazgv.HISPj7KHQ7((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) ((OooOO0O) oooOOO0).HISPj7KHQ7);
        }
        return Unit.INSTANCE;
    }
}
