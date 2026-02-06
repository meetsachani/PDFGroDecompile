package com.moloco.sdk.acm;

import com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI;
import com.moloco.sdk.acm.eventprocessing.DxDJysLV5r;
import com.moloco.sdk.acm.eventprocessing.i$b;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.AndroidClientMetrics$recordCountEvent$1", f = "AndroidClientMetrics.kt", l = {190}, m = "invokeSuspend")
public final class AndroidClientMetrics$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f4137b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidClientMetrics$c(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super AndroidClientMetrics$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f4137b = dxDJysLV5r;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AndroidClientMetrics$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AndroidClientMetrics$c(this.f4137b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DxDJysLV5r eyd3OXAZgV = HISPj7KHQ7.eventProcessor;
            if (eyd3OXAZgV != null) {
                DxDJysLV5r dxDJysLV5r = this.f4137b;
                this.a = 1;
                Object OooO0Oo = HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new i$b((BsUTWEAMAI) eyd3OXAZgV, dxDJysLV5r, (C9872eyd3OXAZgV<? super i$b>) null), this);
                if (OooO0Oo != coroutineSingletons) {
                    OooO0Oo = Unit.INSTANCE;
                }
                if (OooO0Oo == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                C8255OooO0o0.Ooooo00("eventProcessor");
                throw null;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
