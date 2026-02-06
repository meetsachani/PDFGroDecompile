package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.HISPj7KHQ7;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0857OooOoO;
import oOOO0O0O.Oooooo.C1009OooOOoo;
import oOOO0O0O.Oooooo.C1014cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1", f = "LazyGridItemPlacementAnimator.kt", l = {420}, m = "invokeSuspend")
final class LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0844OooOO0O $animationSpec;
    final /* synthetic */ C1009OooOOoo $placeableInfo;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1(C1009OooOOoo oooOOoo, C0844OooOO0O oooOO0O, C9872eyd3OXAZgV<? super LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$placeableInfo = oooOOoo;
        this.$animationSpec = oooOO0O;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1(this.$placeableInfo, this.$animationSpec, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        C0832DxDJysLV5r dxDJysLV5r;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.$placeableInfo.HISPj7KHQ7().OooO0O0()) {
                C0844OooOO0O oooOO0O = this.$animationSpec;
                dxDJysLV5r = oooOO0O instanceof C0857OooOoO ? (C0857OooOoO) oooOO0O : C1014cWbN6pumKk.InterruptionSpec;
            } else {
                dxDJysLV5r = this.$animationSpec;
            }
            C0832DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
            HISPj7KHQ7 HISPj7KHQ7 = this.$placeableInfo.HISPj7KHQ7();
            C1492cWbN6pumKk cwbn6pumkk = new C1492cWbN6pumKk(this.$placeableInfo.DxDJysLV5r());
            this.label = 1;
            if (HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ7, cwbn6pumkk, dxDJysLV5r2, (Float) null, (Function1) null, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (CancellationException unused) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$placeableInfo.BsUTWEAMAI(false);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
