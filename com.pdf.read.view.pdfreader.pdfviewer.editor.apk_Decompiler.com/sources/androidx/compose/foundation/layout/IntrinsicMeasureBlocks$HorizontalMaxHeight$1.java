package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class IntrinsicMeasureBlocks$HorizontalMaxHeight$1 extends Lambda implements Function3<List<? extends OooO0O0>, Integer, Integer, Integer> {
    public static final IntrinsicMeasureBlocks$HorizontalMaxHeight$1 INSTANCE = new IntrinsicMeasureBlocks$HorizontalMaxHeight$1();

    public IntrinsicMeasureBlocks$HorizontalMaxHeight$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((List<? extends OooO0O0>) (List) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    public final Integer invoke(List<? extends OooO0O0> list, int i, int i2) {
        C8255OooO0o0.OooOOO0(list, "measurables");
        return Integer.valueOf(Wja3o2vx62.SJowARcXwM(list, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE, i, i2, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
    }
}
