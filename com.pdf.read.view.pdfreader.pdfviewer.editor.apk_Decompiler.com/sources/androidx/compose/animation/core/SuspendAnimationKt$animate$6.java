package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0833HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.Ooooo00.Oooo0;

final class SuspendAnimationKt$animate$6 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ C0833HISPj7KHQ7 $animation;
    final /* synthetic */ Function1<C0885eyd3OXAZgV, Unit> $block;
    final /* synthetic */ float $durationScale;
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ C0880OyIbF7L6XB $initialVelocityVector;
    final /* synthetic */ Ref$ObjectRef<C0885eyd3OXAZgV> $lateInitScope;
    final /* synthetic */ C0831BsUTWEAMAI $this_animate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendAnimationKt$animate$6(Ref$ObjectRef<C0885eyd3OXAZgV> ref$ObjectRef, Object obj, C0833HISPj7KHQ7 hISPj7KHQ7, C0880OyIbF7L6XB oyIbF7L6XB, C0831BsUTWEAMAI bsUTWEAMAI, float f, Function1<? super C0885eyd3OXAZgV, Unit> function1) {
        super(1);
        this.$lateInitScope = ref$ObjectRef;
        this.$initialValue = obj;
        this.$animation = hISPj7KHQ7;
        this.$initialVelocityVector = oyIbF7L6XB;
        this.$this_animate = bsUTWEAMAI;
        this.$durationScale = f;
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        Ref$ObjectRef<C0885eyd3OXAZgV> ref$ObjectRef = this.$lateInitScope;
        Object obj = this.$initialValue;
        Oooo0 BsUTWEAMAI = this.$animation.BsUTWEAMAI();
        C0880OyIbF7L6XB oyIbF7L6XB = this.$initialVelocityVector;
        Object cWbN6pumKk = this.$animation.cWbN6pumKk();
        final C0831BsUTWEAMAI bsUTWEAMAI = this.$this_animate;
        C0885eyd3OXAZgV eyd3oxazgv = new C0885eyd3OXAZgV(obj, BsUTWEAMAI, oyIbF7L6XB, j, cWbN6pumKk, j, new Function0<Unit>() {
            public final void invoke() {
                bsUTWEAMAI.OooO0O0(false);
            }
        });
        BsUTWEAMAI.OooO00o(eyd3oxazgv, j, this.$durationScale, this.$animation, this.$this_animate, this.$block);
        ref$ObjectRef.element = eyd3oxazgv;
    }
}
