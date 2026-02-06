package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import com.moloco.sdk.internal.publisher.OooO0O0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$fireAdLoadFailedEventOnUiThread$2", f = "NativeAdLoader.kt", l = {}, m = "invokeSuspend")
public final class c$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6893OooOo0 f6325b;
    public final /* synthetic */ C6860OooO0oo c;
    public final /* synthetic */ C6877OooOo0o d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$d(C6893OooOo0 oooOo0, C6860OooO0oo oooO0oo, C6877OooOo0o oooOo0o, C9872eyd3OXAZgV<? super c$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6325b = oooOo0;
        this.c = oooO0oo;
        this.d = oooOo0o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$d(this.f6325b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            ((OooO0O0) this.f6325b).HISPj7KHQ7(this.c, this.d);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
