package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0833HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SuspendAnimationKt$animate$9 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ C0833HISPj7KHQ7 $animation;
    final /* synthetic */ Function1<C0885eyd3OXAZgV, Unit> $block;
    final /* synthetic */ float $durationScale;
    final /* synthetic */ Ref$ObjectRef<C0885eyd3OXAZgV> $lateInitScope;
    final /* synthetic */ C0831BsUTWEAMAI $this_animate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendAnimationKt$animate$9(Ref$ObjectRef<C0885eyd3OXAZgV> ref$ObjectRef, float f, C0833HISPj7KHQ7 hISPj7KHQ7, C0831BsUTWEAMAI bsUTWEAMAI, Function1<? super C0885eyd3OXAZgV, Unit> function1) {
        super(1);
        this.$lateInitScope = ref$ObjectRef;
        this.$durationScale = f;
        this.$animation = hISPj7KHQ7;
        this.$this_animate = bsUTWEAMAI;
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        T t = this.$lateInitScope.element;
        C8255OooO0o0.OooOO0(t);
        BsUTWEAMAI.OooO00o((C0885eyd3OXAZgV) t, j, this.$durationScale, this.$animation, this.$this_animate, this.$block);
    }
}
