package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$3", f = "VastVideoPlayer.kt", l = {121}, m = "invokeSuspend")
public final class q$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6752b;
    public final /* synthetic */ String c;
    public final /* synthetic */ C6957OooOO0o d;
    public final /* synthetic */ C6957OooOO0o e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$3$1", f = "VastVideoPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SJowARcXwM f6753b;
        public final /* synthetic */ String c;
        public final /* synthetic */ C6957OooOO0o d;
        public final /* synthetic */ C6957OooOO0o e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(SJowARcXwM sJowARcXwM, String str, C6957OooOO0o oooOO0o, C6957OooOO0o oooOO0o2, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6753b = sJowARcXwM;
            this.c = str;
            this.d = oooOO0o;
            this.e = oooOO0o2;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6753b, this.c, this.d, this.e, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                SJowARcXwM sJowARcXwM = this.f6753b;
                String str = this.c;
                C6957OooOO0o oooOO0o = this.d;
                C6957OooOO0o oooOO0o2 = this.e;
                sJowARcXwM.a(str);
                sJowARcXwM.seekTo(((Number) oooOO0o.HISPj7KHQ7).longValue());
                o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
                if (((Boolean) oooOO0o2.HISPj7KHQ7).booleanValue()) {
                    sJowARcXwM.play();
                } else {
                    sJowARcXwM.pause();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q$c(SJowARcXwM sJowARcXwM, String str, C6957OooOO0o oooOO0o, C6957OooOO0o oooOO0o2, C9872eyd3OXAZgV<? super q$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6752b = sJowARcXwM;
        this.c = str;
        this.d = oooOO0o;
        this.e = oooOO0o2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((q$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new q$c(this.f6752b, this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
            a aVar = new a(this.f6752b, this.c, this.d, this.e, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            if (HISPj7KHQ7.OooO0Oo(o00o0o, aVar, this) == coroutineSingletons) {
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
