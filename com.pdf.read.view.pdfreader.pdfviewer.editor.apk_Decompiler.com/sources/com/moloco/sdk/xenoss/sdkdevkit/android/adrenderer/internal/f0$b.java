package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.ortb.model.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1", f = "VastAdLoad.kt", l = {118, 133, 135}, m = "invokeSuspend")
public final class f0$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6467b;
    public /* synthetic */ Object c;
    public final /* synthetic */ OooO0o d;
    public final /* synthetic */ eyd3OXAZgV e;
    public final /* synthetic */ long f;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1", f = "VastAdLoad.kt", l = {122}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6468b;
        public final /* synthetic */ OooOO0O c;
        public final /* synthetic */ OooO0o d;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", l = {124}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$b$a$a  reason: collision with other inner class name */
        public static final class C0265a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ OooOO0O f6469b;
            public final /* synthetic */ OooO0o c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0265a(OooOO0O oooOO0O, OooO0o oooO0o, C9872eyd3OXAZgV<? super C0265a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6469b = oooOO0O;
                this.c = oooO0o;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOO0O> eyd3oxazgv) {
                return ((C0265a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new C0265a(this.f6469b, this.c, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    OooOO0O oooOO0O = this.f6469b;
                    String str = null;
                    if (oooOO0O == null) {
                        return null;
                    }
                    OooO0o oooO0o = this.c;
                    OooOOO0 oooOOO0 = oooO0o.o0000OOo;
                    SJowARcXwM sJowARcXwM = oooO0o.o0000OO0.DxDJysLV5r;
                    if (sJowARcXwM != null) {
                        str = sJowARcXwM.Wja3o2vx62;
                    }
                    this.a = 1;
                    obj = oooOOO0.HISPj7KHQ7(oooOO0O, str, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (OooOO0O) obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(long j, OooOO0O oooOO0O, OooO0o oooO0o, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6468b = j;
            this.c = oooOO0O;
            this.d = oooO0o;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOO0O> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6468b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                long j = this.f6468b;
                C0265a aVar = new C0265a(this.c, this.d, (C9872eyd3OXAZgV<? super C0265a>) null);
                this.a = 1;
                obj = HISPj7KHQ7.OooO0oO(j, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OooOO0O oooOO0O = (OooOO0O) obj;
            return oooOO0O == null ? this.c : oooOO0O;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0$b(OooO0o oooO0o, eyd3OXAZgV eyd3oxazgv, long j, C9872eyd3OXAZgV<? super f0$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.d = oooO0o;
        this.e = eyd3oxazgv;
        this.f = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f0$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f0$b f0_b = new f0$b(this.d, this.e, this.f, eyd3oxazgv);
        f0_b.c = obj;
        return f0_b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: oOOO0O0O.oO0oOoO0.OooOo0} */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007d, code lost:
        r5 = (r5 = r5.HISPj7KHQ7).OyIbF7L6XB;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00fd  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.f6467b
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x003a
            if (r1 == r5) goto L_0x0032
            if (r1 == r4) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            java.lang.Object r0 = r13.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r0
            java.lang.Object r1 = r13.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00d9
        L_0x001d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0025:
            java.lang.Object r1 = r13.a
            oOOO0O0O.oO0oOoO0.OooOoO0 r1 = (oOOO0O0O.oO0oOoO0.C8370OooOoO0) r1
            java.lang.Object r4 = r13.c
            com.moloco.sdk.internal.OooOOO0 r4 = (com.moloco.sdk.internal.OooOOO0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00ba
        L_0x0032:
            java.lang.Object r1 = r13.c
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x006f
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            java.lang.Object r14 = r13.c
            r1 = r14
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r14 = r13.d
            com.moloco.sdk.internal.OooOOO0 r6 = r14.o0000Oo
            boolean r6 = r6 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r6 == 0) goto L_0x0054
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.e
            if (r14 == 0) goto L_0x0051
            r14.a()
        L_0x0051:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0054:
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r6 = r14.o0000OO0
            java.lang.String r7 = r6.HISPj7KHQ7
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r6 = r6.DxDJysLV5r
            java.lang.String r6 = r6.Wja3o2vx62
            if (r6 != 0) goto L_0x0060
            java.lang.String r6 = "UNKNOWN_MTID"
        L_0x0060:
            r13.c = r1
            r13.f6467b = r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV r14 = r14.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO) r14
            java.lang.Object r14 = r14.OyIbF7L6XB(r7, r6, r5, r13)
            if (r14 != r0) goto L_0x006f
            return r0
        L_0x006f:
            com.moloco.sdk.internal.OooOOO0 r14 = (com.moloco.sdk.internal.OooOOO0) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r5 = r13.d
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r5 = r5.o0000OO0
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x0087
            com.moloco.sdk.internal.ortb.model.OooOOoo r5 = r5.HISPj7KHQ7
            if (r5 == 0) goto L_0x0087
            com.moloco.sdk.internal.ortb.model.OooO0oo r5 = r5.OyIbF7L6XB
            if (r5 == 0) goto L_0x0087
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r5 = oOOO0O0O.o00O0O.SJowARcXwM.DxDJysLV5r(r5)
            r9 = r5
            goto L_0x0088
        L_0x0087:
            r9 = r3
        L_0x0088:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$b$a r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$b$a
            long r7 = r13.f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r10 = r13.d
            r11 = 0
            r6 = r5
            r6.<init>(r7, r9, r10, r11)
            oOOO0O0O.oO0oOoO0.OooOoO r1 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r1, r3, r5, r2)
            boolean r5 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x0144
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r5 = r13.d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV r5 = r5.o0000OOO
            r6 = r14
            com.moloco.sdk.internal.OooOO0o r6 = (com.moloco.sdk.internal.C6861OooOO0o) r6
            java.lang.Object r6 = r6.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r6
            long r7 = r13.f
            r13.c = r14
            r13.a = r1
            r13.f6467b = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO) r5
            java.lang.Object r4 = r5.SJowARcXwM(r6, r7, r13)
            if (r4 != r0) goto L_0x00b7
            return r0
        L_0x00b7:
            r12 = r4
            r4 = r14
            r14 = r12
        L_0x00ba:
            com.moloco.sdk.internal.OooOOO0 r14 = (com.moloco.sdk.internal.OooOOO0) r14
            boolean r5 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x00fd
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r14 = r13.d
            com.moloco.sdk.internal.OooOO0o r4 = (com.moloco.sdk.internal.C6861OooOO0o) r4
            java.lang.Object r4 = r4.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r4
            r13.c = r14
            r13.a = r4
            r13.f6467b = r2
            java.lang.Object r1 = r1.OooO0oo(r13)
            if (r1 != r0) goto L_0x00d5
            return r0
        L_0x00d5:
            r0 = r4
            r12 = r1
            r1 = r14
            r14 = r12
        L_0x00d9:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r14 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7.HISPj7KHQ7(r0, r14)
            com.moloco.sdk.internal.OooOO0o r0 = new com.moloco.sdk.internal.OooOO0o
            r0.<init>(r14)
            r1.getClass()
            r1.o0000Oo = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r14 = r13.d
            kotlinx.coroutines.flow.OooOo0o r14 = r14.o0000OoO
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r14.getClass()
            r14.OooO0o0(r3, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.e
            if (r14 == 0) goto L_0x0158
            r14.a()
            goto L_0x0158
        L_0x00fd:
            boolean r0 = r14 instanceof com.moloco.sdk.internal.OooOO0O
            if (r0 == 0) goto L_0x0158
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r6 = "main VAST ad didn't load due to failure or timeout"
            r7 = 0
            java.lang.String r5 = "VastAdLoad"
            r8 = 4
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r4, r5, r6, r7, r8, r9)
            com.moloco.sdk.internal.OooOO0O r14 = (com.moloco.sdk.internal.OooOO0O) r14
            java.lang.Object r0 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k) r0
            boolean r0 = r0.c()
            java.lang.Object r14 = r14.HISPj7KHQ7
            if (r0 == 0) goto L_0x0138
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r2 = r13.e
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r14
            r0.getClass()
            kotlinx.coroutines.OyIbF7L6XB r1 = (kotlinx.coroutines.OyIbF7L6XB) r1
            r1.Wja3o2vx62(r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.VAST_AD_LOAD_INTERNAL_TIMEOUT_ERROR
            com.moloco.sdk.internal.OooOO0O r3 = new com.moloco.sdk.internal.OooOO0O
            r3.<init>(r14)
            r0.o0000Oo = r3
            if (r2 == 0) goto L_0x0141
            r2.Wja3o2vx62(r1)
            goto L_0x0141
        L_0x0138:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r2 = r13.e
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o.Wja3o2vx62(r0, r1, r2, r14)
        L_0x0141:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0144:
            boolean r0 = r14 instanceof com.moloco.sdk.internal.OooOO0O
            if (r0 == 0) goto L_0x0158
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r2 = r13.e
            com.moloco.sdk.internal.OooOO0O r14 = (com.moloco.sdk.internal.OooOO0O) r14
            java.lang.Object r14 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o.Wja3o2vx62(r0, r1, r2, r14)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0158:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
