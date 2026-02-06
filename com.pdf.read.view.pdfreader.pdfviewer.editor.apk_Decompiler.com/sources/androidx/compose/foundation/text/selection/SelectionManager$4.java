package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00Oo0.C2356OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionManager$4 extends Lambda implements Function5<C1174OooO0Oo, eyd3OXAZgV, eyd3OXAZgV, Boolean, C2356OooO0Oo, Boolean> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$4(BsUTWEAMAI bsUTWEAMAI) {
        super(5);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m133invoke5iVPX68((C1174OooO0Oo) obj, ((eyd3OXAZgV) obj2).OooO0OO(), ((eyd3OXAZgV) obj3).OooO0OO(), ((Boolean) obj4).booleanValue(), (C2356OooO0Oo) obj5);
    }

    /* renamed from: invoke-5iVPX68  reason: not valid java name */
    public final Boolean m133invoke5iVPX68(C1174OooO0Oo oooO0Oo, long j, long j2, boolean z, C2356OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "layoutCoordinates");
        C8255OooO0o0.OooOOO0(oooO0Oo2, "selectionMode");
        return Boolean.valueOf(this.this$0.OooOoo(this.this$0.DxDJysLV5r(oooO0Oo, j), this.this$0.DxDJysLV5r(oooO0Oo, j2), z, oooO0Oo2));
    }
}
