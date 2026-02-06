package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1", f = "ViewVisibilityTracker.kt", l = {36}, m = "invokeSuspend")
public final class l0$a extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6476b;
    public final /* synthetic */ View c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l0$a(View view, C9872eyd3OXAZgV<? super l0$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = view;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((l0$a) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        l0$a l0_a = new l0$a(this.c, eyd3oxazgv);
        l0_a.f6476b = obj;
        return l0_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            View view = this.c;
            this.a = 1;
            Object cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk(C8368OooOo0o.OooO0oo(BsUTWEAMAI.BsUTWEAMAI(new ViewVisibilityTrackerKt$d(view, (C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$d>) null))), new ViewVisibilityTrackerKt$a((C8524OooO0o0) this.f6476b, view, (C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$a>) null), this);
            if (cWbN6pumKk != coroutineSingletons) {
                cWbN6pumKk = Unit.INSTANCE;
            }
            if (cWbN6pumKk == coroutineSingletons) {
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
