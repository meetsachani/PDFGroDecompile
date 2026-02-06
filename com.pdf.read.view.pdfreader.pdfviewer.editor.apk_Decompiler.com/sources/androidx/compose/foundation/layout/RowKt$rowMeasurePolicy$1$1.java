package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RowKt$rowMeasurePolicy$1$1 extends Lambda implements Function5<Integer, int[], LayoutDirection, C1491Wja3o2vx62, int[], Unit> {
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RowKt$rowMeasurePolicy$1$1(C0992R7N8DF4OVS r7n8df4ovs) {
        super(5);
        this.$horizontalArrangement = r7n8df4ovs;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        invoke(((Number) obj).intValue(), (int[]) obj2, (LayoutDirection) obj3, (C1491Wja3o2vx62) obj4, (int[]) obj5);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int[] iArr, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62, int[] iArr2) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        this.$horizontalArrangement.eyd3OXAZgV(i, iArr, layoutDirection, wja3o2vx62, iArr2);
    }
}
