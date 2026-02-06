package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.ortb.model.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1", f = "MraidAdLoad.kt", l = {60, 80}, m = "invokeSuspend")
public final class s$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6510b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C6921OooOOo d;
    public final /* synthetic */ eyd3OXAZgV e;
    public final /* synthetic */ long f;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1", f = "MraidAdLoad.kt", l = {48}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6511b;
        public final /* synthetic */ OooOO0O c;
        public final /* synthetic */ C6921OooOOo d;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1$1", f = "MraidAdLoad.kt", l = {51}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a$a$a  reason: collision with other inner class name */
        public static final class C0267a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOO0O>, Object> {
            public Object a;

            /* renamed from: b  reason: collision with root package name */
            public int f6512b;
            public final /* synthetic */ OooOO0O c;
            public final /* synthetic */ C6921OooOOo d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0267a(OooOO0O oooOO0O, C6921OooOOo oooOOo, C9872eyd3OXAZgV<? super C0267a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.c = oooOO0O;
                this.d = oooOOo;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOO0O> eyd3oxazgv) {
                return ((C0267a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new C0267a(this.c, this.d, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                OooOO0O oooOO0O;
                SJowARcXwM sJowARcXwM;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.f6512b;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    OooOO0O oooOO0O2 = this.c;
                    String str = null;
                    if (oooOO0O2 == null) {
                        return null;
                    }
                    C6921OooOOo oooOOo = this.d;
                    try {
                        OooOOO0 oooOOO0 = oooOOo.o0000OOO;
                        R7N8DF4OVS r7n8df4ovs = oooOOo.o0000OO;
                        if (!(r7n8df4ovs == null || (sJowARcXwM = r7n8df4ovs.DxDJysLV5r) == null)) {
                            str = sJowARcXwM.Wja3o2vx62;
                        }
                        this.a = oooOO0O2;
                        this.f6512b = 1;
                        Object HISPj7KHQ7 = oooOOO0.HISPj7KHQ7(oooOO0O2, str, this);
                        if (HISPj7KHQ7 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        oooOO0O = oooOO0O2;
                        obj = HISPj7KHQ7;
                    } catch (Exception unused) {
                        return oooOO0O2;
                    }
                } else if (i == 1) {
                    oooOO0O = (OooOO0O) this.a;
                    try {
                        Wja3o2vx62.Wja3o2vx62(obj);
                    } catch (Exception unused2) {
                        return oooOO0O;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (OooOO0O) obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(long j, OooOO0O oooOO0O, C6921OooOOo oooOOo, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6511b = j;
            this.c = oooOO0O;
            this.d = oooOOo;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOO0O> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6511b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                long j = this.f6511b;
                C0267a aVar = new C0267a(this.c, this.d, (C9872eyd3OXAZgV<? super C0267a>) null);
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

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1", f = "MraidAdLoad.kt", l = {39}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6513b;
        public final /* synthetic */ C6921OooOOo c;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1$1", f = "MraidAdLoad.kt", l = {40}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ C6921OooOOo f6514b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(C6921OooOOo oooOOo, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6514b = oooOOo;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
                return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new a(this.f6514b, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Function1 function1 = this.f6514b.o0000OOo;
                    this.a = 1;
                    obj = function1.invoke(this);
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
        public b(long j, C6921OooOOo oooOOo, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6513b = j;
            this.c = oooOOo;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
            return ((b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new b(this.f6513b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                long j = this.f6513b;
                a aVar = new a(this.c, (C9872eyd3OXAZgV<? super a>) null);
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
            return obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s$a(C6921OooOOo oooOOo, eyd3OXAZgV eyd3oxazgv, long j, C9872eyd3OXAZgV<? super s$a> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.d = oooOOo;
        this.e = eyd3oxazgv;
        this.f = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((s$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        s$a s_a = new s$a(this.d, this.e, this.f, eyd3oxazgv);
        s_a.c = obj;
        return s_a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005d, code lost:
        r6 = (r6 = (r6 = r6.DxDJysLV5r).HISPj7KHQ7).OyIbF7L6XB;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00e7  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.f6510b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x002a
            if (r1 == r4) goto L_0x0022
            if (r1 != r3) goto L_0x001a
            java.lang.Object r0 = r13.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV) r0
            java.lang.Object r1 = r13.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6921OooOOo) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00c3
        L_0x001a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0022:
            java.lang.Object r1 = r13.c
            oOOO0O0O.oO0oOoO0.OooOoO0 r1 = (oOOO0O0O.oO0oOoO0.C8370OooOoO0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ TimeoutCancellationException -> 0x00ed }
            goto L_0x0082
        L_0x002a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            java.lang.Object r14 = r13.c
            oOOO0O0O.oO0oOoO0.OooOo0 r14 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r1 = r13.d
            com.moloco.sdk.internal.OooOOO0 r5 = r1.o0000OoO
            boolean r5 = r5 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x0043
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.e
            if (r14 == 0) goto L_0x0040
            r14.a()
        L_0x0040:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0043:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a$b r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a$b
            long r6 = r13.f
            r5.<init>(r6, r1, r2)
            r1 = 3
            oOOO0O0O.oO0oOoO0.OooOoO r5 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r14, r2, r5, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r6 = r13.d
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r6 = r6.o0000OO
            if (r6 == 0) goto L_0x0067
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r6 = r6.DxDJysLV5r
            if (r6 == 0) goto L_0x0067
            com.moloco.sdk.internal.ortb.model.OooOOoo r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0067
            com.moloco.sdk.internal.ortb.model.OooO0oo r6 = r6.OyIbF7L6XB
            if (r6 == 0) goto L_0x0067
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r6 = oOOO0O0O.o00O0O.SJowARcXwM.DxDJysLV5r(r6)
            r10 = r6
            goto L_0x0068
        L_0x0067:
            r10 = r2
        L_0x0068:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a$a r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a$a
            long r8 = r13.f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r11 = r13.d
            r12 = 0
            r7 = r6
            r7.<init>(r8, r10, r11, r12)
            oOOO0O0O.oO0oOoO0.OooOoO r1 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r14, r2, r6, r1)
            r13.c = r1     // Catch:{ TimeoutCancellationException -> 0x00ed }
            r13.f6510b = r4     // Catch:{ TimeoutCancellationException -> 0x00ed }
            java.lang.Object r14 = r5.OooOOo0(r13)     // Catch:{ TimeoutCancellationException -> 0x00ed }
            if (r14 != r0) goto L_0x0082
            return r0
        L_0x0082:
            com.moloco.sdk.internal.OooOOO0 r14 = (com.moloco.sdk.internal.OooOOO0) r14     // Catch:{ TimeoutCancellationException -> 0x00ed }
            if (r14 != 0) goto L_0x0090
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.e
            if (r14 == 0) goto L_0x00ea
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_AD_LOAD_INTERNAL_TIMEOUT_ERROR
            r14.Wja3o2vx62(r0)
            goto L_0x00ea
        L_0x0090:
            boolean r4 = r14 instanceof com.moloco.sdk.internal.OooOO0O
            if (r4 == 0) goto L_0x00a7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r0 = r13.e
            if (r0 == 0) goto L_0x00a1
            com.moloco.sdk.internal.OooOO0O r14 = (com.moloco.sdk.internal.OooOO0O) r14
            java.lang.Object r14 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r14
            r0.HISPj7KHQ7(r14)
        L_0x00a1:
            kotlinx.coroutines.OyIbF7L6XB r1 = (kotlinx.coroutines.OyIbF7L6XB) r1
            r1.Wja3o2vx62(r2)
            goto L_0x00ea
        L_0x00a7:
            boolean r4 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r4 == 0) goto L_0x00ea
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r4 = r13.d
            com.moloco.sdk.internal.OooOO0o r14 = (com.moloco.sdk.internal.C6861OooOO0o) r14
            java.lang.Object r14 = r14.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV) r14
            r13.c = r4
            r13.a = r14
            r13.f6510b = r3
            java.lang.Object r1 = r1.OooO0oo(r13)
            if (r1 != r0) goto L_0x00c0
            return r0
        L_0x00c0:
            r0 = r14
            r14 = r1
            r1 = r4
        L_0x00c3:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O) r14
            r0.getClass()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV
            r0.<init>(r14)
            com.moloco.sdk.internal.OooOO0o r14 = new com.moloco.sdk.internal.OooOO0o
            r14.<init>(r0)
            r1.getClass()
            r1.o0000OoO = r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r14 = r13.d
            kotlinx.coroutines.flow.OooOo0o r14 = r14.o0000Oo0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r14.getClass()
            r14.OooO0o0(r2, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r14 = r13.e
            if (r14 == 0) goto L_0x00ea
            r14.a()
        L_0x00ea:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x00ed:
            kotlinx.coroutines.OyIbF7L6XB r1 = (kotlinx.coroutines.OyIbF7L6XB) r1
            r1.Wja3o2vx62(r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a r14 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r0 = r13.d
            com.moloco.sdk.internal.OooOO0O r1 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR
            r1.<init>(r2)
            r0.getClass()
            r0.o0000OoO = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV r0 = r13.e
            if (r0 == 0) goto L_0x0109
            r0.Wja3o2vx62(r14)
        L_0x0109:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
