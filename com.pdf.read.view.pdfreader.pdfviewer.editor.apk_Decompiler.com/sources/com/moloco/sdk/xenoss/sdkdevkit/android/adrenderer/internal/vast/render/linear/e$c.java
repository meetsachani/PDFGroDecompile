package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$vastPrivacyIcon$1", f = "LinearControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class e$c extends SuspendLambda implements Function3<Boolean, OooOO0, C9872eyd3OXAZgV<? super OooOO0>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6774b;
    public /* synthetic */ Object c;

    public e$c(C9872eyd3OXAZgV<? super e$c> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    @Nullable
    public final Object a(boolean z, @Nullable OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super OooOO0> eyd3oxazgv) {
        e$c e_c = new e$c(eyd3oxazgv);
        e_c.f6774b = z;
        e_c.c = oooOO0;
        return e_c.invokeSuspend(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(((Boolean) obj).booleanValue(), (OooOO0) obj2, (C9872eyd3OXAZgV) obj3);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            boolean z = this.f6774b;
            OooOO0 oooOO0 = (OooOO0) this.c;
            if (z) {
                return oooOO0;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
