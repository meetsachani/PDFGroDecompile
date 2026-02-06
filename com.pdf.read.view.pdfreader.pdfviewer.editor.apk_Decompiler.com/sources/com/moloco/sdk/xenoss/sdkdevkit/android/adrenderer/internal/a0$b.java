package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.publisher.OooOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8494OoooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1", f = "StaticFullscreenAd.kt", l = {100}, m = "invokeSuspend")
public final class a0$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6433b;
    public final /* synthetic */ DxDJysLV5r c;
    public final /* synthetic */ cWbN6pumKk d;
    public final /* synthetic */ R7N8DF4OVS e;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, DxDJysLV5r.class, "onClose", "onClose()V", 0);
        }

        public final void a() {
            C7031OooOo0o oooOo0o = ((DxDJysLV5r) this.receiver).o0000OoO;
            Boolean bool = Boolean.FALSE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$1", f = "StaticFullscreenAd.kt", l = {86}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ DxDJysLV5r f6434b;
        public final /* synthetic */ R7N8DF4OVS c;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$1$error$1", f = "StaticFullscreenAd.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<g, C9872eyd3OXAZgV<? super Boolean>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f6435b;

            public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@Nullable g gVar, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
                return ((a) create(gVar, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                a aVar = new a(eyd3oxazgv);
                aVar.f6435b = obj;
                return aVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    return Boolean.valueOf(((g) this.f6435b) != null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6434b = dxDJysLV5r;
            this.c = r7n8df4ovs;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new b(this.f6434b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            R7N8DF4OVS r7n8df4ovs;
            j jVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8501OooooOo unrecoverableError = this.f6434b.o0000Oo0.getUnrecoverableError();
                a aVar = new a((C9872eyd3OXAZgV<? super a>) null);
                this.a = 1;
                obj = BsUTWEAMAI.OooO00o(unrecoverableError, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g gVar = (g) obj;
            if (!(gVar == null || (r7n8df4ovs = this.c) == null)) {
                int i2 = eyd3OXAZgV.HISPj7KHQ7[gVar.ordinal()];
                if (i2 == 1) {
                    jVar = j.STATIC_FULLSCREEN_AD_UNKNOWN_ERROR;
                } else if (i2 == 2) {
                    jVar = j.STATIC_FULLSCREEN_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR;
                } else if (i2 == 3) {
                    jVar = j.STATIC_FULLSCREEN_AD_WEBVIEW_RECEIVED_ERROR;
                } else if (i2 == 4) {
                    jVar = j.STATIC_FULLSCREEN_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                r7n8df4ovs.HISPj7KHQ7(jVar);
            }
            return Unit.INSTANCE;
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$2", f = "StaticFullscreenAd.kt", l = {92}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ DxDJysLV5r f6436b;
        public final /* synthetic */ R7N8DF4OVS c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super c> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6436b = dxDJysLV5r;
            this.c = r7n8df4ovs;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new c(this.f6436b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8494OoooOo0 clickthroughEvent = this.f6436b.o0000Oo0.getClickthroughEvent();
                OooOO0 oooOO0 = new OooOO0(this.c, 1);
                this.a = 1;
                if (clickthroughEvent.collect(oooOO0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                Wja3o2vx62.Wja3o2vx62(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0$b(DxDJysLV5r dxDJysLV5r, cWbN6pumKk cwbn6pumkk, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super a0$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = dxDJysLV5r;
        this.d = cwbn6pumkk;
        this.e = r7n8df4ovs;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((a0$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        a0$b a0_b = new a0$b(this.c, this.d, this.e, eyd3oxazgv);
        a0_b.f6433b = obj;
        return a0_b;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        List<C8395OoooOoO> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.f6433b;
            List o00Ooo = OooOO0O.o00Ooo(HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new b(this.c, this.e, (C9872eyd3OXAZgV<? super b>) null), 3), HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new c(this.c, this.e, (C9872eyd3OXAZgV<? super c>) null), 3));
            try {
                C7031OooOo0o oooOo0o = this.c.o0000OoO;
                Boolean bool = Boolean.TRUE;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.HISPj7KHQ7 hISPj7KHQ7 = StaticAdActivity.o0000OO;
                DxDJysLV5r dxDJysLV5r = this.c;
                Context context = dxDJysLV5r.o0000OO0;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62 wja3o2vx62 = dxDJysLV5r.o0000Oo0;
                a aVar = new a(this.c);
                cWbN6pumKk cwbn6pumkk = this.d;
                C6914OooO0oO oooO0oO = this.c.o0000OO;
                this.f6433b = o00Ooo;
                this.a = 1;
                if (hISPj7KHQ7.HISPj7KHQ7(context, wja3o2vx62, aVar, cwbn6pumkk, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) oooO0oO, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                list = o00Ooo;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                list = o00Ooo;
                th = th3;
                for (C8395OoooOoO Wja3o2vx62 : list) {
                    Wja3o2vx62.Wja3o2vx62((CancellationException) null);
                }
                C7031OooOo0o oooOo0o2 = this.c.o0000OoO;
                Boolean bool2 = Boolean.FALSE;
                oooOo0o2.getClass();
                oooOo0o2.OooO0o0((Object) null, bool2);
                throw th;
            }
        } else if (i == 1) {
            list = (List) this.f6433b;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        for (C8395OoooOoO Wja3o2vx622 : list) {
            Wja3o2vx622.Wja3o2vx62((CancellationException) null);
        }
        C7031OooOo0o oooOo0o3 = this.c.o0000OoO;
        Boolean bool3 = Boolean.FALSE;
        oooOo0o3.getClass();
        oooOo0o3.OooO0o0((Object) null, bool3);
        return Unit.INSTANCE;
    }
}
