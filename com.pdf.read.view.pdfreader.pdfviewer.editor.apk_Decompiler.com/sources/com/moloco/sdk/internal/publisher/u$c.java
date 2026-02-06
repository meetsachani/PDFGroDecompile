package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1", f = "FullscreenAdImpl.kt", l = {263, 265}, m = "invokeSuspend")
public final class u$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Wja3o2vx62 f6349b;
    public final /* synthetic */ C6894OooOo0O c;
    public final /* synthetic */ C6892OooOOoo d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$1", f = "FullscreenAdImpl.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ boolean f6350b;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
        }

        @Nullable
        public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            return ((a) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(eyd3oxazgv);
            aVar.f6350b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                return Boolean.valueOf(this.f6350b);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$2", f = "FullscreenAdImpl.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ boolean f6351b;

        public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
        }

        @Nullable
        public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            return ((b) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            b bVar = new b(eyd3oxazgv);
            bVar.f6351b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                return Boolean.valueOf(!this.f6351b);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u$c(Wja3o2vx62 wja3o2vx62, C6894OooOo0O oooOo0O, C6892OooOOoo oooOOoo, C9872eyd3OXAZgV<? super u$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6349b = wja3o2vx62;
        this.c = oooOo0O;
        this.d = oooOOoo;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((u$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new u$c(this.f6349b, this.c, this.d, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005b  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.a
            r2 = 1
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L_0x001d
            if (r1 == r2) goto L_0x0019
            if (r1 != r3) goto L_0x0011
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0057
        L_0x0011:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0019:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0034
        L_0x001d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.Wja3o2vx62 r6 = r5.f6349b
            oOOO0O0O.oO0oOoo0.OooooOo r6 = r6.m()
            com.moloco.sdk.internal.publisher.u$c$a r1 = new com.moloco.sdk.internal.publisher.u$c$a
            r1.<init>(r4)
            r5.a = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(r6, r1, r5)
            if (r6 != r0) goto L_0x0034
            return r0
        L_0x0034:
            com.moloco.sdk.internal.publisher.OooOo0O r6 = r5.c
            if (r6 == 0) goto L_0x0043
            com.moloco.sdk.internal.publisher.OooOOoo r1 = r5.d
            java.lang.String r1 = r1.o0000OOo
            com.moloco.sdk.publisher.MolocoAd r1 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r1, r4, r3, r4)
            r6.onAdShowSuccess(r1)
        L_0x0043:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.Wja3o2vx62 r6 = r5.f6349b
            oOOO0O0O.oO0oOoo0.OooooOo r6 = r6.m()
            com.moloco.sdk.internal.publisher.u$c$b r1 = new com.moloco.sdk.internal.publisher.u$c$b
            r1.<init>(r4)
            r5.a = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(r6, r1, r5)
            if (r6 != r0) goto L_0x0057
            return r0
        L_0x0057:
            com.moloco.sdk.internal.publisher.OooOo0O r6 = r5.c
            if (r6 == 0) goto L_0x0066
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r5.d
            java.lang.String r0 = r0.o0000OOo
            com.moloco.sdk.publisher.MolocoAd r0 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r0, r4, r3, r4)
            r6.onAdHidden(r0)
        L_0x0066:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.u$c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
