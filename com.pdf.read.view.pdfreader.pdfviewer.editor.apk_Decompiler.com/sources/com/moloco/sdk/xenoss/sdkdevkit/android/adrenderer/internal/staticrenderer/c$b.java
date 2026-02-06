package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.internal.services.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.WebViewClientImpl$shouldOverrideUrlLoading$1$1$1", f = "WebViewClientImpl.kt", l = {79}, m = "invokeSuspend")
public final class c$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ eyd3OXAZgV f6522b;
    public final /* synthetic */ String c;
    public final /* synthetic */ HISPj7KHQ7 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$b(eyd3OXAZgV eyd3oxazgv, String str, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super c$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6522b = eyd3oxazgv;
        this.c = str;
        this.d = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$b(this.f6522b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3OXAZgV eyd3oxazgv = this.f6522b;
            C6902OooOO0o oooOO0o = eyd3oxazgv.o0000OO;
            String str = this.c;
            HISPj7KHQ7 hISPj7KHQ7 = this.d;
            C7028OooOOoo oooOOoo = eyd3oxazgv.o0000o0o;
            this.a = 1;
            if (((OooOOO0) oooOO0o).HISPj7KHQ7(str, hISPj7KHQ7, eyd3oxazgv.o0000OOO, oooOOoo, this) == coroutineSingletons) {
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
