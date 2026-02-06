package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ScrollingLayoutModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ int $side;
    final /* synthetic */ C0291OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollingLayoutModifier$measure$1(C0291OooO0o0 oooO0o0, int i, C1186OooOoO oooOoO) {
        super(1);
        this.this$0 = oooO0o0;
        this.$side = i;
        this.$placeable = oooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        this.this$0.R7N8DF4OVS().OooO00o(this.$side);
        int i = 0;
        int OoooO00 = C6676OooO0o.OoooO00(this.this$0.R7N8DF4OVS().OyIbF7L6XB(), 0, this.$side);
        int i2 = this.this$0.SJowARcXwM() ? OoooO00 - this.$side : -OoooO00;
        int i3 = this.this$0.OooO0O0() ? 0 : i2;
        if (this.this$0.OooO0O0()) {
            i = i2;
        }
        C1187OooOoO0.OooO0O0(oooOoO0, this.$placeable, i3, i);
    }
}
