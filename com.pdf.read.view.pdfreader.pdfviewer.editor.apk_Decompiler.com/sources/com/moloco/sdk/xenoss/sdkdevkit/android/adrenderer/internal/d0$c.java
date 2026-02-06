package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.os.Handler;
import android.os.Looper;
import com.facebook.appevents.DxDJysLV5r;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.OooOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1", f = "TemplateFullscreenAd.kt", l = {90}, m = "invokeSuspend")
public final class d0$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6450b;
    public final /* synthetic */ C6915OooO0Oo c;
    public final /* synthetic */ OooO0OO d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1$1", f = "TemplateFullscreenAd.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<Unit, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List<C8395OoooOoO> f6451b;
        public final /* synthetic */ C6915OooO0Oo c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(List<? extends C8395OoooOoO> list, C6915OooO0Oo oooO0Oo, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6451b = list;
            this.c = oooO0Oo;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull Unit unit, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(unit, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6451b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                for (C8395OoooOoO Wja3o2vx62 : this.f6451b) {
                    Wja3o2vx62.Wja3o2vx62((CancellationException) null);
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Calling close()", (Throwable) null, false, 12, (Object) null);
                WeakReference weakReference = FullscreenWebviewActivity.o0000OOO;
                HISPj7KHQ7.OooO0o();
                new Handler(Looper.getMainLooper()).postDelayed(new DxDJysLV5r(this.c, 11), 1000);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public static final void a(C6915OooO0Oo oooO0Oo) {
            oooO0Oo.destroy();
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1$eventHandlers$1", f = "TemplateFullscreenAd.kt", l = {84}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ C6915OooO0Oo f6452b;
        public final /* synthetic */ OooO0OO c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(C6915OooO0Oo oooO0Oo, OooO0OO oooO0OO, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6452b = oooO0Oo;
            this.c = oooO0OO;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new b(this.f6452b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C7028OooOOoo oooOOoo = this.f6452b.o0000Oo0.DxDJysLV5r;
                OooOO0 oooOO0 = new OooOO0(this.c, 2);
                this.a = 1;
                oooOOoo.getClass();
                if (C7028OooOOoo.OooO0oO(oooOOoo, oooOO0, this) == coroutineSingletons) {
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
    public d0$c(C6915OooO0Oo oooO0Oo, OooO0OO oooO0OO, C9872eyd3OXAZgV<? super d0$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO0Oo;
        this.d = oooO0OO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d0$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        d0$c d0_c = new d0$c(this.c, this.d, eyd3oxazgv);
        d0_c.f6450b = obj;
        return d0_c;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            List Oooo0o0 = C8368OooOo0o.Oooo0o0(kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM((C8365OooOo0) this.f6450b, (C9869SJowARcXwM) null, (CoroutineStart) null, new b(this.c, this.d, (C9872eyd3OXAZgV<? super b>) null), 3));
            C6915OooO0Oo oooO0Oo = this.c;
            C7028OooOOoo oooOOoo = oooO0Oo.o0000OOo.eyd3OXAZgV;
            a aVar = new a(Oooo0o0, oooO0Oo, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            if (BsUTWEAMAI.cWbN6pumKk(oooOOoo, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
