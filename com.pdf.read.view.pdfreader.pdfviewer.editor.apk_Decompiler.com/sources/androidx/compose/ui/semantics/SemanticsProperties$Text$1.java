package androidx.compose.ui.semantics;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SemanticsProperties$Text$1 extends Lambda implements Function2<List<? extends DxDJysLV5r>, List<? extends DxDJysLV5r>, List<? extends DxDJysLV5r>> {
    public static final SemanticsProperties$Text$1 INSTANCE = new SemanticsProperties$Text$1();

    public SemanticsProperties$Text$1() {
        super(2);
    }

    public final List<DxDJysLV5r> invoke(List<DxDJysLV5r> list, List<DxDJysLV5r> list2) {
        C8255OooO0o0.OooOOO0(list2, "childValue");
        if (list == null) {
            return list2;
        }
        ArrayList o0000ooO = OooOO0.o0000ooO(list);
        o0000ooO.addAll(list2);
        return o0000ooO;
    }
}
