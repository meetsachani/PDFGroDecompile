package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isAttachedToWindowFlow$1", f = "ViewVisibilityTracker.kt", l = {75, 91}, m = "invokeSuspend")
public final class ViewVisibilityTrackerKt$d extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6426b;
    public final /* synthetic */ View c;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ View a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ HISPj7KHQ7 f6427b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view, HISPj7KHQ7 hISPj7KHQ7) {
            super(0);
            this.a = view;
            this.f6427b = hISPj7KHQ7;
        }

        public final void a() {
            this.a.removeOnAttachStateChangeListener(this.f6427b);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewVisibilityTrackerKt$d(View view, C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = view;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewVisibilityTrackerKt$d) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ViewVisibilityTrackerKt$d viewVisibilityTrackerKt$d = new ViewVisibilityTrackerKt$d(this.c, eyd3oxazgv);
        viewVisibilityTrackerKt$d.f6426b = obj;
        return viewVisibilityTrackerKt$d;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0oOooo.OooO0o0} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x005d
        L_0x0010:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0018:
            java.lang.Object r1 = r5.f6426b
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0040
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r5.f6426b
            r1 = r6
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            android.view.View r6 = r5.c
            boolean r6 = r6.isAttachedToWindow()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.f6426b = r1
            r5.a = r3
            r3 = r1
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r3 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r3
            java.lang.Object r6 = r3.OooO0Oo(r6, r5)
            if (r6 != r0) goto L_0x0040
            return r0
        L_0x0040:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.HISPj7KHQ7 r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.HISPj7KHQ7
            r6.<init>(r1)
            android.view.View r3 = r5.c
            r3.addOnAttachStateChangeListener(r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$d$a r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$d$a
            android.view.View r4 = r5.c
            r3.<init>(r4, r6)
            r6 = 0
            r5.f6426b = r6
            r5.a = r2
            java.lang.Object r6 = kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(r1, r3, r5)
            if (r6 != r0) goto L_0x005d
            return r0
        L_0x005d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
