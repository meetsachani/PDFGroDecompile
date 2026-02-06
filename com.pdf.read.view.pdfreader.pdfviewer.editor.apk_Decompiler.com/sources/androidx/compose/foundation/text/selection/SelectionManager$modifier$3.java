package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionManager$modifier$3 extends Lambda implements Function1<OooO, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$modifier$3(BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooO oooO) {
        C8255OooO0o0.OooOOO0(oooO, "focusState");
        if (!oooO.isFocused() && this.this$0.OooO0o0()) {
            this.this$0.OooOO0O();
        }
        this.this$0.OooOo00(oooO.isFocused());
    }
}
