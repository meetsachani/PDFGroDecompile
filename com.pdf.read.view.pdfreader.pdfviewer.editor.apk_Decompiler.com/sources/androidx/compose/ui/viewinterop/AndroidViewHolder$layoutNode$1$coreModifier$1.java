package androidx.compose.ui.viewinterop;

import android.graphics.Canvas;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidViewHolder$layoutNode$1$coreModifier$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ BsUTWEAMAI $layoutNode;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$coreModifier$1(BsUTWEAMAI bsUTWEAMAI, eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$layoutNode = bsUTWEAMAI;
        this.this$0 = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$drawBehind");
        BsUTWEAMAI bsUTWEAMAI = this.$layoutNode;
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).HISPj7KHQ7();
        C1208OooOo0O Oooo0oo = bsUTWEAMAI.Oooo0oo();
        eyd3OXAZgV eyd3oxazgv2 = Oooo0oo instanceof eyd3OXAZgV ? (eyd3OXAZgV) Oooo0oo : null;
        if (eyd3oxazgv2 != null) {
            Canvas Wja3o2vx62 = C1123eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7);
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "view");
            C8255OooO0o0.OooOOO0(Wja3o2vx62, "canvas");
            eyd3oxazgv2.getAndroidViewsHandler$ui_release().getClass();
            eyd3oxazgv.draw(Wja3o2vx62);
        }
    }
}
