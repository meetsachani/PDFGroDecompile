package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$collectLatestIsLifecycleResumed$2", f = "ViewVisibilityTracker.kt", l = {59, 62}, m = "invokeSuspend")
public final class ViewVisibilityTrackerKt$c extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6425b;
    public final /* synthetic */ C8524OooO0o0 c;
    public final /* synthetic */ View d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewVisibilityTrackerKt$c(C8524OooO0o0 oooO0o0, View view, C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO0o0;
        this.d = view;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable Boolean bool, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewVisibilityTrackerKt$c) create(bool, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ViewVisibilityTrackerKt$c viewVisibilityTrackerKt$c = new ViewVisibilityTrackerKt$c(this.c, this.d, eyd3oxazgv);
        viewVisibilityTrackerKt$c.f6425b = obj;
        return viewVisibilityTrackerKt$c;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Boolean bool = Boolean.FALSE;
            if (!C8255OooO0o0.OooO0o((Boolean) this.f6425b, bool)) {
                C8524OooO0o0 oooO0o0 = this.c;
                View view = this.d;
                this.a = 1;
                Object cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk(C8368OooOo0o.OooO0oo(new C8493OoooOOo(new ViewVisibilityTrackerKt$e(view, (C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$e>) null))), new ViewVisibilityTrackerKt$b(oooO0o0, (C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$b>) null), this);
                if (cWbN6pumKk != coroutineSingletons) {
                    cWbN6pumKk = Unit.INSTANCE;
                }
                if (cWbN6pumKk == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                C8524OooO0o0 oooO0o02 = this.c;
                this.a = 2;
                if (((C8529R7N8DF4OVS) oooO0o02).OooO0Oo(bool, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1 || i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
