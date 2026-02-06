package androidx.compose.material;

import androidx.compose.foundation.C0290OooO0Oo;
import androidx.compose.foundation.gestures.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2615ooOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.ScrollableTabData$onLaidOut$1$1", f = "TabRow.kt", l = {475}, m = "invokeSuspend")
final class ScrollableTabData$onLaidOut$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ int $calculatedOffset;
    int label;
    final /* synthetic */ C0323Oooo00O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollableTabData$onLaidOut$1$1(C0323Oooo00O oooo00O, int i, C9872eyd3OXAZgV<? super ScrollableTabData$onLaidOut$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooo00O;
        this.$calculatedOffset = i;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ScrollableTabData$onLaidOut$1$1(this.this$0, this.$calculatedOffset, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C0290OooO0Oo HISPj7KHQ7 = this.this$0.scrollState;
            int i2 = this.$calculatedOffset;
            C0832DxDJysLV5r Wja3o2vx62 = C2615ooOO.ScrollableTabRowScrollSpec;
            this.label = 1;
            Object BsUTWEAMAI = cWbN6pumKk.BsUTWEAMAI(HISPj7KHQ7, (float) (i2 - HISPj7KHQ7.OyIbF7L6XB()), Wja3o2vx62, this);
            if (BsUTWEAMAI != coroutineSingletons) {
                BsUTWEAMAI = Unit.INSTANCE;
            }
            if (BsUTWEAMAI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScrollableTabData$onLaidOut$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
