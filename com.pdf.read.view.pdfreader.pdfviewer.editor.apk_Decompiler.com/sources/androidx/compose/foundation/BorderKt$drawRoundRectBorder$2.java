package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BorderKt$drawRoundRectBorder$2 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ C1089OooO0Oo $brush;
    final /* synthetic */ C1101OooOoO $roundedRectPath;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BorderKt$drawRoundRectBorder$2(C1101OooOoO oooOoO, C1089OooO0Oo oooO0Oo) {
        super(1);
        this.$roundedRectPath = oooOoO;
        this.$brush = oooO0Oo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$onDrawWithContent");
        ((C1200OooO0oO) bsUTWEAMAI).DxDJysLV5r();
        C1286SJowARcXwM.OooOo0o(bsUTWEAMAI, this.$roundedRectPath, this.$brush, 0.0f, (C1283OooO0Oo) null, 0, 60);
    }
}
