package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000ooO.C1398Wja3o2vx62;
import oOOO0O0O.o0000ooO.C1399eyd3OXAZgV;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$LocaleListSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, C1399eyd3OXAZgV, Object> {
    public static final SaversKt$LocaleListSaver$1 INSTANCE = new SaversKt$LocaleListSaver$1();

    public SaversKt$LocaleListSaver$1() {
        super(2);
    }

    public final Object invoke(C1442R7N8DF4OVS r7n8df4ovs, C1399eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "$this$Saver");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "it");
        List DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
        ArrayList arrayList = new ArrayList(DxDJysLV5r.size());
        int size = DxDJysLV5r.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(DxDJysLV5r.OooOO0((C1398Wja3o2vx62) DxDJysLV5r.get(i), DxDJysLV5r.OyIbF7L6XB(), r7n8df4ovs));
        }
        return arrayList;
    }
}
