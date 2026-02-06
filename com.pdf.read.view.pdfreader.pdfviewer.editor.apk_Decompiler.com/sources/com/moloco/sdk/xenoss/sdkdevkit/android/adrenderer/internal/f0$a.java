package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.ortb.model.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1", f = "VastAdLoad.kt", l = {80, 94}, m = "invokeSuspend")
public final class f0$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6462b;
    public final /* synthetic */ OooO0o c;
    public final /* synthetic */ eyd3OXAZgV d;
    public final /* synthetic */ long e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1", f = "VastAdLoad.kt", l = {70}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6463b;
        public final /* synthetic */ OooOO0O c;
        public final /* synthetic */ OooO0o d;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", l = {72}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a$a$a  reason: collision with other inner class name */
        public static final class C0264a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ OooOO0O f6464b;
            public final /* synthetic */ OooO0o c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0264a(OooOO0O oooOO0O, OooO0o oooO0o, C9872eyd3OXAZgV<? super C0264a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6464b = oooOO0O;
                this.c = oooO0o;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOO0O> eyd3oxazgv) {
                return ((C0264a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new C0264a(this.f6464b, this.c, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    OooOO0O oooOO0O = this.f6464b;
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
            this.f6463b = j;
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
            return new a(this.f6463b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                long j = this.f6463b;
                C0264a aVar = new C0264a(this.c, this.d, (C9872eyd3OXAZgV<? super C0264a>) null);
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

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1", f = "VastAdLoad.kt", l = {62}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6465b;
        public final /* synthetic */ OooO0o c;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1$1", f = "VastAdLoad.kt", l = {63}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ OooO0o f6466b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(OooO0o oooO0o, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6466b = oooO0o;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
                return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new a(this.f6466b, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    OooO0o oooO0o = this.f6466b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV eyd3oxazgv = oooO0o.o0000OOO;
                    R7N8DF4OVS r7n8df4ovs = oooO0o.o0000OO0;
                    String str = r7n8df4ovs.HISPj7KHQ7;
                    String str2 = r7n8df4ovs.DxDJysLV5r.Wja3o2vx62;
                    if (str2 == null) {
                        str2 = "UNKNOWN_MTID";
                    }
                    this.a = 1;
                    obj = ((OooO0OO) eyd3oxazgv).OyIbF7L6XB(str, str2, false, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(long j, OooO0o oooO0o, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6465b = j;
            this.c = oooO0o;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
            return ((b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new b(this.f6465b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                long j = this.f6465b;
                a aVar = new a(this.c, (C9872eyd3OXAZgV<? super a>) null);
                this.a = 1;
                obj = HISPj7KHQ7.OooO0o0(HISPj7KHQ7.OooO0OO(j), aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0$a(OooO0o oooO0o, eyd3OXAZgV eyd3oxazgv, long j, C9872eyd3OXAZgV<? super f0$a> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.c = oooO0o;
        this.d = eyd3oxazgv;
        this.e = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f0$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f0$a f0_a = new f0$a(this.c, this.d, this.e, eyd3oxazgv);
        f0_a.f6462b = obj;
        return f0_a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        r6 = (r6 = r6.HISPj7KHQ7).OyIbF7L6XB;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r4) goto L_0x001e
            if (r1 != r3) goto L_0x0016
            java.lang.Object r0 = r13.f6462b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0095
        L_0x0016:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x001e:
            java.lang.Object r1 = r13.f6462b
            oOOO0O0O.oO0oOoO0.OooOoO0 r1 = (oOOO0O0O.oO0oOoO0.C8370OooOoO0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ TimeoutCancellationException -> 0x00cf }
            goto L_0x007c
        L_0x0026:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            java.lang.Object r14 = r13.f6462b
            oOOO0O0O.oO0oOoO0.OooOo0 r14 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r1 = r13.c
            com.moloco.sdk.internal.OooOOO0 r5 = r1.o0000Oo
            boolean r5 = r5 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x003f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.d
            if (r14 == 0) goto L_0x003c
            r14.a()
        L_0x003c:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x003f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a$b r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a$b
            long r6 = r13.e
            r5.<init>(r6, r1, r2)
            r1 = 3
            oOOO0O0O.oO0oOoO0.OooOoO r5 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r14, r2, r5, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r6 = r13.c
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r6 = r6.o0000OO0
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r6 = r6.DxDJysLV5r
            if (r6 == 0) goto L_0x0061
            com.moloco.sdk.internal.ortb.model.OooOOoo r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0061
            com.moloco.sdk.internal.ortb.model.OooO0oo r6 = r6.OyIbF7L6XB
            if (r6 == 0) goto L_0x0061
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r6 = oOOO0O0O.o00O0O.SJowARcXwM.DxDJysLV5r(r6)
            r10 = r6
            goto L_0x0062
        L_0x0061:
            r10 = r2
        L_0x0062:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a$a r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a$a
            long r8 = r13.e
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r11 = r13.c
            r12 = 0
            r7 = r6
            r7.<init>(r8, r10, r11, r12)
            oOOO0O0O.oO0oOoO0.OooOoO r1 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r14, r2, r6, r1)
            r13.f6462b = r1     // Catch:{ TimeoutCancellationException -> 0x00cf }
            r13.a = r4     // Catch:{ TimeoutCancellationException -> 0x00cf }
            java.lang.Object r14 = r5.OooOOo0(r13)     // Catch:{ TimeoutCancellationException -> 0x00cf }
            if (r14 != r0) goto L_0x007c
            return r0
        L_0x007c:
            com.moloco.sdk.internal.OooOOO0 r14 = (com.moloco.sdk.internal.OooOOO0) r14     // Catch:{ TimeoutCancellationException -> 0x00cf }
            boolean r4 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r4 == 0) goto L_0x00bb
            com.moloco.sdk.internal.OooOO0o r14 = (com.moloco.sdk.internal.C6861OooOO0o) r14
            java.lang.Object r14 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r14
            r13.f6462b = r14
            r13.a = r3
            java.lang.Object r1 = r1.OooO0oo(r13)
            if (r1 != r0) goto L_0x0093
            return r0
        L_0x0093:
            r0 = r14
            r14 = r1
        L_0x0095:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r14 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7.HISPj7KHQ7(r0, r14)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.c
            com.moloco.sdk.internal.OooOO0o r1 = new com.moloco.sdk.internal.OooOO0o
            r1.<init>(r14)
            r0.getClass()
            r0.o0000Oo = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r14 = r13.c
            kotlinx.coroutines.flow.OooOo0o r14 = r14.o0000OoO
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r14.getClass()
            r14.OooO0o0(r2, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.d
            if (r14 == 0) goto L_0x00cc
            r14.a()
            goto L_0x00cc
        L_0x00bb:
            boolean r0 = r14 instanceof com.moloco.sdk.internal.OooOO0O
            if (r0 == 0) goto L_0x00cc
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r2 = r13.d
            com.moloco.sdk.internal.OooOO0O r14 = (com.moloco.sdk.internal.OooOO0O) r14
            java.lang.Object r14 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o.Wja3o2vx62(r0, r1, r2, r14)
        L_0x00cc:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x00cf:
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r5 = "main VAST ad didn't load due to timeout"
            r6 = 0
            java.lang.String r4 = "VastAdLoad"
            r7 = 4
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r3, r4, r5, r6, r7, r8)
            kotlinx.coroutines.OyIbF7L6XB r1 = (kotlinx.coroutines.OyIbF7L6XB) r1
            r1.Wja3o2vx62(r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a r14 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.VAST_AD_LOAD_INTERNAL_TIMEOUT_ERROR
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r0 = r13.c
            com.moloco.sdk.internal.OooOO0O r1 = new com.moloco.sdk.internal.OooOO0O
            r1.<init>(r14)
            r0.getClass()
            r0.o0000Oo = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r0 = r13.d
            if (r0 == 0) goto L_0x00f5
            r0.Wja3o2vx62(r14)
        L_0x00f5:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
