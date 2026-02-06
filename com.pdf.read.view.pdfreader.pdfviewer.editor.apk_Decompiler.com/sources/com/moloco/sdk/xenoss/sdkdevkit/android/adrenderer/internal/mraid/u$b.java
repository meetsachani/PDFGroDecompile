package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidViewVisualMetricsTracker$layoutChangeListener$1$1", f = "MraidViewVisualMetricsTracker.kt", l = {41}, m = "invokeSuspend")
public final class u$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOO f6505b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u$b(OooOOO oooOOO, int i, int i2, int i3, int i4, C9872eyd3OXAZgV<? super u$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6505b = oooOOO;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((u$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new u$b(this.f6505b, this.c, this.d, this.e, this.f, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.a = 1;
            if (HISPj7KHQ7.DxDJysLV5r(200, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO oooOOO = this.f6505b;
        C7031OooOo0o oooOo0o = oooOOO.o0000Oo0;
        Boolean valueOf = Boolean.valueOf(oooOOO.o0000OO0.isShown());
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
        OooOOO oooOOO2 = this.f6505b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        int i5 = this.f;
        oooOOO2.getClass();
        Rect rect = new Rect(i2, i3, i4, i5);
        int width = rect.width();
        int height = rect.height();
        int i6 = i2 + width;
        int i7 = i3 + height;
        OooOO0O oooOO0O = oooOOO2.o0000OoO;
        Rect rect2 = oooOO0O.R7N8DF4OVS;
        rect2.set(i2, i3, i6, i7);
        oooOO0O.HISPj7KHQ7(rect2, oooOO0O.cWbN6pumKk);
        Rect rect3 = oooOO0O.SJowARcXwM;
        rect3.set(i2, i3, i6, i7);
        oooOO0O.HISPj7KHQ7(rect3, oooOO0O.OyIbF7L6XB);
        Rect rect4 = oooOO0O.DxDJysLV5r;
        rect4.set(i2, i3, i6, i7);
        oooOO0O.HISPj7KHQ7(rect4, oooOO0O.BsUTWEAMAI);
        Rect rect5 = oooOO0O.Wja3o2vx62;
        rect5.set(0, 0, width, height);
        oooOO0O.HISPj7KHQ7(rect5, oooOO0O.eyd3OXAZgV);
        OooOOO0 oooOOO0 = new OooOOO0(oooOO0O);
        C7031OooOo0o oooOo0o2 = oooOOO2.o0000o0;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, oooOOO0);
        return Unit.INSTANCE;
    }
}
