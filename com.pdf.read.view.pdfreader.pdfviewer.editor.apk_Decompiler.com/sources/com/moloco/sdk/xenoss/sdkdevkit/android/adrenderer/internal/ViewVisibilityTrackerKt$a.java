package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$collectLatestIsAttachedWindow$2", f = "ViewVisibilityTracker.kt", l = {46, 49}, m = "invokeSuspend")
public final class ViewVisibilityTrackerKt$a extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6423b;
    public final /* synthetic */ C8524OooO0o0 c;
    public final /* synthetic */ View d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewVisibilityTrackerKt$a(C8524OooO0o0 oooO0o0, View view, C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO0o0;
        this.d = view;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewVisibilityTrackerKt$a) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ViewVisibilityTrackerKt$a viewVisibilityTrackerKt$a = new ViewVisibilityTrackerKt$a(this.c, this.d, eyd3oxazgv);
        viewVisibilityTrackerKt$a.f6423b = ((Boolean) obj).booleanValue();
        return viewVisibilityTrackerKt$a;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        r2 = r2.getLifecycle();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 == r3) goto L_0x0015
            if (r1 != r2) goto L_0x000d
            goto L_0x0015
        L_0x000d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0015:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x006d
        L_0x0019:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            boolean r6 = r5.f6423b
            if (r6 == 0) goto L_0x005e
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = r5.c
            android.view.View r1 = r5.d
            r5.a = r3
            androidx.lifecycle.LifecycleOwner r2 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r1)
            r3 = 0
            if (r2 == 0) goto L_0x0042
            androidx.lifecycle.Lifecycle r2 = r2.getLifecycle()
            if (r2 != 0) goto L_0x0034
            goto L_0x0042
        L_0x0034:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isLifecycleResumedFlow$1 r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isLifecycleResumedFlow$1
            r4.<init>(r2, r3)
            kotlinx.coroutines.flow.Wja3o2vx62 r2 = kotlinx.coroutines.flow.BsUTWEAMAI.BsUTWEAMAI(r4)
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0oo(r2)
            goto L_0x004d
        L_0x0042:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$f r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$f
            r2.<init>(r3)
            oOOO0O0O.oO0oOoo0.OoooOOo r4 = new oOOO0O0O.oO0oOoo0.OoooOOo
            r4.<init>(r2)
            r2 = r4
        L_0x004d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$c r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$c
            r4.<init>(r6, r1, r3)
            java.lang.Object r6 = kotlinx.coroutines.flow.BsUTWEAMAI.cWbN6pumKk(r2, r4, r5)
            if (r6 != r0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L_0x005b:
            if (r6 != r0) goto L_0x006d
            return r0
        L_0x005e:
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = r5.c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.a = r2
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r6 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r6
            java.lang.Object r6 = r6.OooO0Oo(r1, r5)
            if (r6 != r0) goto L_0x006d
            return r0
        L_0x006d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
