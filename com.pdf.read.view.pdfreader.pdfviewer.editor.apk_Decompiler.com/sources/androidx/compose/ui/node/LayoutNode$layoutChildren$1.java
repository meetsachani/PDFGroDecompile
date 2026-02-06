package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

final class LayoutNode$layoutChildren$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNode$layoutChildren$1(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final void invoke() {
        this.this$0.nextChildPlaceOrder = 0;
        BsUTWEAMAI o000oOoO = this.this$0.o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        int i = 0;
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i2 = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i2];
                bsUTWEAMAI.previousPlaceOrder = bsUTWEAMAI.OoooO00();
                bsUTWEAMAI.placeOrder = Integer.MAX_VALUE;
                bsUTWEAMAI.OooOOo0().OooO(false);
                if (bsUTWEAMAI.Oooo0() == LayoutNode$UsageByParent.InLayoutBlock) {
                    bsUTWEAMAI.o00000(LayoutNode$UsageByParent.NotUsed);
                }
                i2++;
            } while (i2 < OooO0Oo);
        }
        this.this$0.OooOoO0().o0OOO0o().eyd3OXAZgV();
        BsUTWEAMAI o000oOoO2 = this.this$0.o000oOoO();
        BsUTWEAMAI bsUTWEAMAI2 = this.this$0;
        int OooO0Oo2 = o000oOoO2.OooO0Oo();
        if (OooO0Oo2 > 0) {
            Object[] OooO0OO2 = o000oOoO2.OooO0OO();
            do {
                BsUTWEAMAI bsUTWEAMAI3 = (BsUTWEAMAI) OooO0OO2[i];
                if (bsUTWEAMAI3.previousPlaceOrder != bsUTWEAMAI3.OoooO00()) {
                    bsUTWEAMAI2.o00o0O();
                    bsUTWEAMAI2.OoooOoo();
                    if (bsUTWEAMAI3.OoooO00() == Integer.MAX_VALUE) {
                        bsUTWEAMAI3.Ooooooo();
                    }
                }
                bsUTWEAMAI3.OooOOo0().OooO0o(bsUTWEAMAI3.OooOOo0().SJowARcXwM());
                i++;
            } while (i < OooO0Oo2);
        }
    }
}
