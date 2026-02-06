package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1284OyIbF7L6XB;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BorderKt$drawRectBorder$1 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ C1089OooO0Oo $brush;
    final /* synthetic */ long $rectTopLeft;
    final /* synthetic */ long $size;
    final /* synthetic */ C1284OyIbF7L6XB $style;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BorderKt$drawRectBorder$1(C1089OooO0Oo oooO0Oo, long j, long j2, C1284OyIbF7L6XB oyIbF7L6XB) {
        super(1);
        this.$brush = oooO0Oo;
        this.$rectTopLeft = j;
        this.$size = j2;
        this.$style = oyIbF7L6XB;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$onDrawWithContent");
        ((C1200OooO0oO) bsUTWEAMAI).DxDJysLV5r();
        C1286SJowARcXwM.Oooo00o(bsUTWEAMAI, this.$brush, this.$rectTopLeft, this.$size, 0.0f, this.$style, 104);
    }
}
