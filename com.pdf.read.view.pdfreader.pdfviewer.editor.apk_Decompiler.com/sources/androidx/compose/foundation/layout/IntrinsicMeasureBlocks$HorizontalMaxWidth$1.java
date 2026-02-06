package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class IntrinsicMeasureBlocks$HorizontalMaxWidth$1 extends Lambda implements Function3<List<? extends OooO0O0>, Integer, Integer, Integer> {
    public static final IntrinsicMeasureBlocks$HorizontalMaxWidth$1 INSTANCE = new IntrinsicMeasureBlocks$HorizontalMaxWidth$1();

    public IntrinsicMeasureBlocks$HorizontalMaxWidth$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((List<? extends OooO0O0>) (List) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    public final Integer invoke(List<? extends OooO0O0> list, int i, int i2) {
        C8255OooO0o0.OooOOO0(list, "measurables");
        AnonymousClass1 r2 = AnonymousClass1.INSTANCE;
        AnonymousClass2 r3 = AnonymousClass2.INSTANCE;
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        return Integer.valueOf(Wja3o2vx62.SJowARcXwM(list, r2, r3, i, i2, layoutOrientation, layoutOrientation));
    }
}
