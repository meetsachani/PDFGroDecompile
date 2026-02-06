package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.res.Resources;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearKt$Linear$2$5", f = "Linear.kt", l = {93}, m = "invokeSuspend")
public final class h$f extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6712b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ OyIbF7L6XB d;

    public static final class a extends Lambda implements Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> {
        public final /* synthetic */ Function0<Unit> a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OyIbF7L6XB f6713b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, OyIbF7L6XB oyIbF7L6XB) {
            super(2);
            this.a = function0;
            this.f6713b = oyIbF7L6XB;
        }

        public final void a(long j, long j2) {
            Unit unit;
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                OyIbF7L6XB oyIbF7L6XB = this.f6713b;
                R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(((float) ((int) eyd3OXAZgV.R7N8DF4OVS(j))) / Resources.getSystem().getDisplayMetrics().density, ((float) ((int) eyd3OXAZgV.cWbN6pumKk(j))) / Resources.getSystem().getDisplayMetrics().density);
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) oyIbF7L6XB;
                bsUTWEAMAI.getClass();
                bsUTWEAMAI.DxDJysLV5r(true, r7n8df4ovs);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((eyd3OXAZgV) obj).OooO0OO(), ((eyd3OXAZgV) obj2).OooO0OO());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$f(Function0<Unit> function0, OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super h$f> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = function0;
        this.d = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooOOOO oooOOOO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((h$f) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        h$f h_f = new h$f(this.c, this.d, eyd3oxazgv);
        h_f.f6712b = obj;
        return h_f;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            a aVar = new a(this.c, this.d);
            this.a = 1;
            if (HISPj7KHQ7.OooO0O0((OooOOOO) this.f6712b, aVar, this) == coroutineSingletons) {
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
