package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00Oo0.C2356OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionManager$2 extends Lambda implements Function3<C1174OooO0Oo, eyd3OXAZgV, C2356OooO0Oo, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$2(BsUTWEAMAI bsUTWEAMAI) {
        super(3);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m132invoked4ec7I((C1174OooO0Oo) obj, ((eyd3OXAZgV) obj2).OooO0OO(), (C2356OooO0Oo) obj3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final void m132invoked4ec7I(C1174OooO0Oo oooO0Oo, long j, C2356OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "layoutCoordinates");
        C8255OooO0o0.OooOOO0(oooO0Oo2, "selectionMode");
        eyd3OXAZgV DxDJysLV5r = this.this$0.DxDJysLV5r(oooO0Oo, j);
        if (DxDJysLV5r != null) {
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            long OooO0OO = DxDJysLV5r.OooO0OO();
            bsUTWEAMAI.OooOoo0(OooO0OO, OooO0OO, (eyd3OXAZgV) null, false, oooO0Oo2);
            this.this$0.OooO0Oo().eyd3OXAZgV();
            this.this$0.OooOO0();
        }
    }
}
