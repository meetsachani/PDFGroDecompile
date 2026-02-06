package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.XenossBannerView$load$1", f = "XenossBannerView.kt", l = {59}, m = "invokeSuspend")
public final class c0$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BsUTWEAMAI f6420b;
    public final /* synthetic */ long c;
    public final /* synthetic */ eyd3OXAZgV d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.XenossBannerView$load$1$1", f = "XenossBannerView.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ boolean f6421b;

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
            aVar.f6421b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                return Boolean.valueOf(this.f6421b);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0$c(BsUTWEAMAI bsUTWEAMAI, long j, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super c0$c> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6420b = bsUTWEAMAI;
        this.c = j;
        this.d = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c0$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c0$c(this.f6420b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6420b.getAdLoader().HISPj7KHQ7(this.c, this.d);
            C8501OooooOo isLoaded = this.f6420b.isLoaded();
            a aVar = new a((C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            if (BsUTWEAMAI.OooO00o(isLoaded, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f6420b.Wja3o2vx62();
        return Unit.INSTANCE;
    }
}
