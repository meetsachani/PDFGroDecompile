package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isEnoughAreaVisibleFlow$1", f = "ViewVisibilityTracker.kt", l = {133, 134}, m = "invokeSuspend")
public final class ViewVisibilityTrackerKt$e extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6428b;
    public /* synthetic */ Object c;
    public final /* synthetic */ View d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewVisibilityTrackerKt$e(View view, C9872eyd3OXAZgV<? super ViewVisibilityTrackerKt$e> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = view;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewVisibilityTrackerKt$e) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ViewVisibilityTrackerKt$e viewVisibilityTrackerKt$e = new ViewVisibilityTrackerKt$e(this.d, eyd3oxazgv);
        viewVisibilityTrackerKt$e.c = obj;
        return viewVisibilityTrackerKt$e;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: oOOO0O0O.oO0oOoo0.cWbN6pumKk} */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006c A[RETURN] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f6428b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x002d
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r1 = r8.a
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r5 = r8.c
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r5 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x003a
        L_0x0019:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0021:
            java.lang.Object r1 = r8.a
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r5 = r8.c
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r5 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x005e
        L_0x002d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.c
            r5 = r9
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r5 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r5
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r4, r4, r4, r4)
        L_0x003a:
            android.view.View r9 = r8.d
            boolean r9 = r9.isShown()
            if (r9 == 0) goto L_0x004c
            android.view.View r9 = r8.d
            boolean r9 = r9.getGlobalVisibleRect(r1)
            if (r9 == 0) goto L_0x004c
            r9 = r3
            goto L_0x004d
        L_0x004c:
            r9 = r4
        L_0x004d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r8.c = r5
            r8.a = r1
            r8.f6428b = r3
            java.lang.Object r9 = r5.emit(r9, r8)
            if (r9 != r0) goto L_0x005e
            return r0
        L_0x005e:
            r8.c = r5
            r8.a = r1
            r8.f6428b = r2
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r6, r8)
            if (r9 != r0) goto L_0x003a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
