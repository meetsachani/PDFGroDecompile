package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.MraidCommunicationHubImpl$startListeningToVisualMetricsChanges$1", f = "MraidCommunicationHub.kt", l = {}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6530b;
    public final /* synthetic */ Wja3o2vx62 c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = wja3o2vx62;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$b) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        b$b b_b = new b$b(this.c, eyd3oxazgv);
        b_b.f6530b = ((Boolean) obj).booleanValue();
        return b_b;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            boolean z = this.f6530b;
            DxDJysLV5r dxDJysLV5r = this.c.BsUTWEAMAI;
            dxDJysLV5r.getClass();
            dxDJysLV5r.DxDJysLV5r("mraidbridge.setIsViewable(" + z + ')');
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
