package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ColumnKt$DefaultColumnMeasurePolicy$1 extends Lambda implements Function5<Integer, int[], LayoutDirection, C1491Wja3o2vx62, int[], Unit> {
    public static final ColumnKt$DefaultColumnMeasurePolicy$1 INSTANCE = new ColumnKt$DefaultColumnMeasurePolicy$1();

    public ColumnKt$DefaultColumnMeasurePolicy$1() {
        super(5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        invoke(((Number) obj).intValue(), (int[]) obj2, (LayoutDirection) obj3, (C1491Wja3o2vx62) obj4, (int[]) obj5);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int[] iArr, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62, int[] iArr2) {
        C8255OooO0o0.OooOOO0(iArr, "size");
        C8255OooO0o0.OooOOO0(layoutDirection, "<anonymous parameter 2>");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(iArr2, "outPosition");
        Wja3o2vx62.R7N8DF4OVS().Wja3o2vx62(wja3o2vx62, i, iArr, iArr2);
    }
}
