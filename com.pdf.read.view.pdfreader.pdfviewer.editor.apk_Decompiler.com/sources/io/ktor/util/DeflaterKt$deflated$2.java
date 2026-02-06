package io.ktor.util;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7735OooO0oo;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.DeflaterKt$deflated$2", f = "Deflater.kt", l = {123}, m = "invokeSuspend")
final class DeflaterKt$deflated$2 extends SuspendLambda implements Function2<C7735OooO0oo, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $gzip;
    final /* synthetic */ BsUTWEAMAI $pool;
    final /* synthetic */ cWbN6pumKk $this_deflated;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DeflaterKt$deflated$2(cWbN6pumKk cwbn6pumkk, boolean z, BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super DeflaterKt$deflated$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_deflated = cwbn6pumkk;
        this.$gzip = z;
        this.$pool = bsUTWEAMAI;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DeflaterKt$deflated$2 deflaterKt$deflated$2 = new DeflaterKt$deflated$2(this.$this_deflated, this.$gzip, this.$pool, eyd3oxazgv);
        deflaterKt$deflated$2.L$0 = obj;
        return deflaterKt$deflated$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7736Wja3o2vx62 Wja3o2vx62 = ((OooO00o) ((C7735OooO0oo) this.L$0)).Wja3o2vx62();
            cWbN6pumKk cwbn6pumkk = this.$this_deflated;
            boolean z = this.$gzip;
            BsUTWEAMAI bsUTWEAMAI = this.$pool;
            this.label = 1;
            if (DxDJysLV5r.HISPj7KHQ7(Wja3o2vx62, cwbn6pumkk, z, bsUTWEAMAI, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7735OooO0oo oooO0oo, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DeflaterKt$deflated$2) create(oooO0oo, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
