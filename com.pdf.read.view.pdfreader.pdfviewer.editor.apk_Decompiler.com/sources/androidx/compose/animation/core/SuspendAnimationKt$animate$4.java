package androidx.compose.animation.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0833HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", l = {233, 272}, m = "animate")
final class SuspendAnimationKt$animate$4<T, V extends C0880OyIbF7L6XB> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public SuspendAnimationKt$animate$4(C9872eyd3OXAZgV<? super SuspendAnimationKt$animate$4> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BsUTWEAMAI.HISPj7KHQ7((C0831BsUTWEAMAI) null, (C0833HISPj7KHQ7) null, 0, (Function1) null, this);
    }
}
