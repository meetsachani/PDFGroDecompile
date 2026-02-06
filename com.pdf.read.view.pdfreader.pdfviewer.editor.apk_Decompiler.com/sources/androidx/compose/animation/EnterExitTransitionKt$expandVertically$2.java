package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class EnterExitTransitionKt$expandVertically$2 extends Lambda implements Function1<C1488OyIbF7L6XB, C1488OyIbF7L6XB> {
    final /* synthetic */ Function1<Integer, Integer> $initialHeight;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$expandVertically$2(Function1<? super Integer, Integer> function1) {
        super(1);
        this.$initialHeight = function1;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C1488OyIbF7L6XB(m12invokemzRDjE0(((C1488OyIbF7L6XB) obj).DxDJysLV5r()));
    }

    /* renamed from: invoke-mzRDjE0  reason: not valid java name */
    public final long m12invokemzRDjE0(long j) {
        return C9591OooOO0o.eyd3OXAZgV((int) (j >> 32), this.$initialHeight.invoke(Integer.valueOf((int) (j & 4294967295L))).intValue());
    }
}
