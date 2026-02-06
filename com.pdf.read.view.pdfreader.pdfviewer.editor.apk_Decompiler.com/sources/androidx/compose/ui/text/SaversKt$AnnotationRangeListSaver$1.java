package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$AnnotationRangeListSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, List<? extends eyd3OXAZgV>, Object> {
    public static final SaversKt$AnnotationRangeListSaver$1 INSTANCE = new SaversKt$AnnotationRangeListSaver$1();

    public SaversKt$AnnotationRangeListSaver$1() {
        super(2);
    }

    public final Object invoke(C1442R7N8DF4OVS r7n8df4ovs, List<? extends eyd3OXAZgV> list) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "$this$Saver");
        C8255OooO0o0.OooOOO0(list, "it");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(DxDJysLV5r.OooOO0((eyd3OXAZgV) list.get(i), DxDJysLV5r.AnnotationRangeSaver, r7n8df4ovs));
        }
        return arrayList;
    }
}
