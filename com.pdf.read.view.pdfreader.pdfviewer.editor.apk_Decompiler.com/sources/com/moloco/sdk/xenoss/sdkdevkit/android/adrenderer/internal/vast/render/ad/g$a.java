package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImplKt$isLinearPlaylistItemPlayingFlow$1", f = "AdPlaylistControllerImpl.kt", l = {383}, m = "invokeSuspend")
public final class g$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8507R7N8DF4OVS f6690b;
    public final /* synthetic */ C8491OoooOO0 c;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImplKt$isLinearPlaylistItemPlayingFlow$1$1", f = "AdPlaylistControllerImpl.kt", l = {387}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C6962OooOO0o, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6691b;
        public final /* synthetic */ C8491OoooOO0 c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C8491OoooOO0 ooooOO0, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = ooooOO0;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@Nullable C6962OooOO0o oooOO0o, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOO0o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(this.c, eyd3oxazgv);
            aVar.f6691b = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C6962OooOO0o oooOO0o = (C6962OooOO0o) this.f6691b;
                if (oooOO0o instanceof OooOO0) {
                    C7031OooOo0o oooOo0o = ((OooOO0) oooOO0o).HISPj7KHQ7.o000Ooo;
                    OooO00o oooO00o = new OooO00o(this.c, 0);
                    this.a = 1;
                    if (oooOo0o.collect(oooO00o, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    ((C7031OooOo0o) this.c).OooO0Oo((Object) null);
                    return Unit.INSTANCE;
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
    public g$a(C8507R7N8DF4OVS r7n8df4ovs, C8491OoooOO0 ooooOO0, C9872eyd3OXAZgV<? super g$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6690b = r7n8df4ovs;
        this.c = ooooOO0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((g$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new g$a(this.f6690b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8507R7N8DF4OVS r7n8df4ovs = this.f6690b;
            a aVar = new a(this.c, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            if (BsUTWEAMAI.cWbN6pumKk(r7n8df4ovs, aVar, this) == coroutineSingletons) {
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
