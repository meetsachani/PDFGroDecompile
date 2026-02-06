package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0Oo0OOo.C4611OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class q$a extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    public final /* synthetic */ SJowARcXwM a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8365OooOo0 f6747b;
    public final /* synthetic */ C3036Oooo0oO c;
    public final /* synthetic */ C3036Oooo0oO d;
    public final /* synthetic */ o00000O e;
    public final /* synthetic */ o00000O f;
    public final /* synthetic */ o00000O g;
    public final /* synthetic */ o00000O h;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$1$jobs$1", f = "VastVideoPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6748b;
        public final /* synthetic */ C3036Oooo0oO c;
        public final /* synthetic */ C3036Oooo0oO d;
        public final /* synthetic */ SJowARcXwM e;
        public final /* synthetic */ o00000O f;
        public final /* synthetic */ o00000O g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, SJowARcXwM sJowARcXwM, o00000O o00000o, o00000O o00000o2, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = oooo0oO;
            this.d = oooo0oO2;
            this.e = sJowARcXwM;
            this.f = o00000o;
            this.g = o00000o2;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull eyd3OXAZgV eyd3oxazgv, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
            return ((b) create(eyd3oxazgv, eyd3oxazgv2)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            b bVar = new b(this.c, this.d, this.e, this.f, this.g, eyd3oxazgv);
            bVar.f6748b = obj;
            return bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.f6748b;
                o00000O o00000o = this.f;
                o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
                ((Function1) o00000o.getValue()).invoke(Boolean.valueOf(eyd3oxazgv.HISPj7KHQ7));
                this.c.setValue(Boolean.valueOf(eyd3oxazgv.HISPj7KHQ7));
                C3036Oooo0oO oooo0oO = this.d;
                boolean z = eyd3oxazgv.eyd3OXAZgV;
                oooo0oO.setValue(Boolean.valueOf(z));
                ((Function1) this.g.getValue()).invoke(Boolean.valueOf(eyd3oxazgv.Wja3o2vx62));
                C4611OooOoO0 BsUTWEAMAI = this.e.BsUTWEAMAI();
                if (BsUTWEAMAI != null) {
                    BsUTWEAMAI.setKeepScreenOn(z);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$1$jobs$2", f = "VastVideoPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<C6955OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6749b;
        public final /* synthetic */ o00000O c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(o00000O o00000o, C9872eyd3OXAZgV<? super c> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = o00000o;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C6955OooO0oO oooO0oO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((c) create(oooO0oO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            c cVar = new c(this.c, eyd3oxazgv);
            cVar.f6749b = obj;
            return cVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                o00000O o00000o = this.c;
                o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
                ((Function1) o00000o.getValue()).invoke((C6955OooO0oO) this.f6749b);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$1$jobs$3", f = "VastVideoPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<l, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6750b;
        public final /* synthetic */ o00000O c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(o00000O o00000o, C9872eyd3OXAZgV<? super d> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = o00000o;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull l lVar, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((d) create(lVar, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            d dVar = new d(this.c, eyd3oxazgv);
            dVar.f6750b = obj;
            return dVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                o00000O o00000o = this.c;
                o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
                ((Function1) o00000o.getValue()).invoke((l) this.f6750b);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q$a(SJowARcXwM sJowARcXwM, C8365OooOo0 oooOo0, C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, o00000O o00000o, o00000O o00000o2, o00000O o00000o3, o00000O o00000o4) {
        super(1);
        this.a = sJowARcXwM;
        this.f6747b = oooOo0;
        this.c = oooo0oO;
        this.d = oooo0oO2;
        this.e = o00000o;
        this.f = o00000o2;
        this.g = o00000o3;
        this.h = o00000o4;
    }

    @NotNull
    /* renamed from: a */
    public final C3019OooOo00 invoke(@NotNull C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new OooO00o(OooOO0O.o00Ooo(BsUTWEAMAI.OooO0o(new C8462OooOOo0(this.a.isPlaying(), new b(this.c, this.d, this.a, this.e, this.f, (C9872eyd3OXAZgV<? super b>) null), 1), this.f6747b), BsUTWEAMAI.OooO0o(new C8462OooOOo0(this.a.p(), new c(this.g, (C9872eyd3OXAZgV<? super c>) null), 1), this.f6747b), BsUTWEAMAI.OooO0o(new C8462OooOOo0(new OyIbF7L6XB(this.a.f(), 9), new d(this.h, (C9872eyd3OXAZgV<? super d>) null), 1), this.f6747b)), 0, this.a, this.e);
    }
}
