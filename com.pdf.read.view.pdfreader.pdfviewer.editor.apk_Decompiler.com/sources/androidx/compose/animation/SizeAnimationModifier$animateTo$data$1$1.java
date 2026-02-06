package androidx.compose.animation;

import androidx.compose.animation.core.AnimationEndReason;
import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0818OooOOO0;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.Ooooo00.C0883Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.SizeAnimationModifier$animateTo$data$1$1", f = "AnimationModifier.kt", l = {121}, m = "invokeSuspend")
final class SizeAnimationModifier$animateTo$data$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $targetSize;
    final /* synthetic */ C0818OooOOO0 $this_apply;
    int label;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SizeAnimationModifier$animateTo$data$1$1(C0818OooOOO0 oooOOO0, long j, OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super SizeAnimationModifier$animateTo$data$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_apply = oooOOO0;
        this.$targetSize = j;
        this.this$0 = oyIbF7L6XB;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SizeAnimationModifier$animateTo$data$1$1(this.$this_apply, this.$targetSize, this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        Function2 SJowARcXwM;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 HISPj7KHQ7 = this.$this_apply.HISPj7KHQ7();
            C1488OyIbF7L6XB oyIbF7L6XB = new C1488OyIbF7L6XB(this.$targetSize);
            C0832DxDJysLV5r R7N8DF4OVS = this.this$0.R7N8DF4OVS();
            this.label = 1;
            obj = HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ7, oyIbF7L6XB, R7N8DF4OVS, (Float) null, (Function1) null, this, 12);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C0883Wja3o2vx62 wja3o2vx62 = (C0883Wja3o2vx62) obj;
        if (wja3o2vx62.HISPj7KHQ7() == AnimationEndReason.Finished && (SJowARcXwM = this.this$0.SJowARcXwM()) != null) {
            SJowARcXwM.invoke(new C1488OyIbF7L6XB(this.$this_apply.Wja3o2vx62()), wja3o2vx62.Wja3o2vx62().getValue());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SizeAnimationModifier$animateTo$data$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
