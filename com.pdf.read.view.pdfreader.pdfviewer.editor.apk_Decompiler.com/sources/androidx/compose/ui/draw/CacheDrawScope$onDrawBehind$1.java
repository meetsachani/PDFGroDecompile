package androidx.compose.ui.draw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CacheDrawScope$onDrawBehind$1 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ Function1<C1286SJowARcXwM, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CacheDrawScope$onDrawBehind$1(Function1<? super C1286SJowARcXwM, Unit> function1) {
        super(1);
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$onDrawWithContent");
        this.$block.invoke(bsUTWEAMAI);
        ((C1200OooO0oO) bsUTWEAMAI).DxDJysLV5r();
    }
}
