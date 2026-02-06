package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6912OooO0Oo;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1", f = "WebviewAd.kt", l = {76}, m = "invokeSuspend")
public final class a$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6525b;
    public final /* synthetic */ C6912OooO0Oo c;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1$error$1", f = "WebviewAd.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6526b;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a aVar, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            return ((a) create(aVar, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(eyd3oxazgv);
            aVar.f6526b = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                return Boolean.valueOf(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) this.f6526b) != null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$d(HISPj7KHQ7 hISPj7KHQ7, C6912OooO0Oo oooO0Oo, C9872eyd3OXAZgV<? super a$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6525b = hISPj7KHQ7;
        this.c = oooO0Oo;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((a$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new a$d(this.f6525b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7031OooOo0o oooOo0o = this.f6525b.o0000Oo;
            Boolean bool = Boolean.TRUE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
            C8501OooooOo unrecoverableError = this.f6525b.o0000OOO.getUnrecoverableError();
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
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) obj;
        if (aVar2 != null) {
            this.c.HISPj7KHQ7(aVar2);
        }
        return Unit.INSTANCE;
    }
}
