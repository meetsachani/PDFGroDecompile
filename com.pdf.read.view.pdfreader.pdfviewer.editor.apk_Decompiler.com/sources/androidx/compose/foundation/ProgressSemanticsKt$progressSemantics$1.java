package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1293DxDJysLV5r;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

final class ProgressSemanticsKt$progressSemantics$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ int $steps;
    final /* synthetic */ float $value;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressSemanticsKt$progressSemantics$1(float f, C8295BsUTWEAMAI bsUTWEAMAI, int i) {
        super(1);
        this.$value = f;
        this.$valueRange = bsUTWEAMAI;
        this.$steps = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        OooO0OO.OooO0oo(oooO0Oo, new C1293DxDJysLV5r(((Number) C6676OooO0o.OoooO(Float.valueOf(this.$value), this.$valueRange)).floatValue(), this.$valueRange, this.$steps));
    }
}
