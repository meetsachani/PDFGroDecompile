package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidViewHolder$layoutNode$1$1 extends Lambda implements Function1<OooO0O0, Unit> {
    final /* synthetic */ OooO0O0 $coreModifier;
    final /* synthetic */ BsUTWEAMAI $layoutNode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$1(BsUTWEAMAI bsUTWEAMAI, OooO0O0 oooO0O0) {
        super(1);
        this.$layoutNode = bsUTWEAMAI;
        this.$coreModifier = oooO0O0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO0O0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "it");
        this.$layoutNode.o00000O0(oooO0O0.OoooO0O(this.$coreModifier));
    }
}
