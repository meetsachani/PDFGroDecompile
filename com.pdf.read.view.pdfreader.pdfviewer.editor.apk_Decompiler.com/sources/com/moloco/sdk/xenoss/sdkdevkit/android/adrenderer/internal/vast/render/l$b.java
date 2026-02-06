package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.PreparedVastResourceKt$prepareVastResource$2", f = "PreparedVastResource.kt", l = {}, m = "invokeSuspend")
public final class l$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef<String> f6768b;
    public final /* synthetic */ C6952OooOo0o c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l$b(Ref$ObjectRef<String> ref$ObjectRef, C6952OooOo0o oooOo0o, C9872eyd3OXAZgV<? super l$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6768b = ref$ObjectRef;
        this.c = oooOo0o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((l$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new l$b(this.f6768b, this.c, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005a, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, oOOO0O0O.oO0OOO0O.C7804OooO0Oo.AD_MRAID_JS_FILE_NAME, true) != false) goto L_0x005e;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r6.a
            if (r0 != 0) goto L_0x0069
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r7 = r6.f6768b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0o r0 = r6.c
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = r0 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00
            r2 = 1
            java.lang.String r3 = "mraid.js"
            java.lang.String r4 = "adm"
            if (r1 == 0) goto L_0x002d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00) r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o0 r0 = r0.HISPj7KHQ7
            java.lang.String r1 = r0.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r1, r3, r2)
            if (r1 == 0) goto L_0x005d
            java.lang.String r0 = r0.HISPj7KHQ7
            goto L_0x005e
        L_0x002d:
            boolean r1 = r0 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6950OooOo0
            if (r1 == 0) goto L_0x0043
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6950OooOo0) r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o r0 = r0.HISPj7KHQ7
            java.lang.String r1 = r0.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r1, r3, r2)
            if (r1 == 0) goto L_0x005d
            java.lang.String r0 = r0.HISPj7KHQ7
            goto L_0x005e
        L_0x0043:
            boolean r1 = r0 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6951OooOo0O
            if (r1 == 0) goto L_0x0063
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0O r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6951OooOo0O) r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo0 r0 = r0.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i r1 = r0.Wja3o2vx62
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i r5 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i.JS
            if (r1 != r5) goto L_0x005d
            java.lang.String r0 = r0.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, r3, r2)
            if (r1 == 0) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r0 = 0
        L_0x005e:
            r7.element = r0
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0063:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L_0x0069:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
