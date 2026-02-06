package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class EnterExitTransitionKt$slideInVertically$2 extends Lambda implements Function1<C1488OyIbF7L6XB, C1492cWbN6pumKk> {
    final /* synthetic */ Function1<Integer, Integer> $initialOffsetY;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$slideInVertically$2(Function1<? super Integer, Integer> function1) {
        super(1);
        this.$initialOffsetY = function1;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C1492cWbN6pumKk(m21invokemHKZG7I(((C1488OyIbF7L6XB) obj).DxDJysLV5r()));
    }

    /* renamed from: invoke-mHKZG7I  reason: not valid java name */
    public final long m21invokemHKZG7I(long j) {
        return Wja3o2vx62.HISPj7KHQ7(0, this.$initialOffsetY.invoke(Integer.valueOf((int) (j & 4294967295L))).intValue());
    }
}
