package androidx.compose.ui.semantics;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SemanticsProperties$ContentDescription$1 extends Lambda implements Function2<List<? extends String>, List<? extends String>, List<? extends String>> {
    public static final SemanticsProperties$ContentDescription$1 INSTANCE = new SemanticsProperties$ContentDescription$1();

    public SemanticsProperties$ContentDescription$1() {
        super(2);
    }

    public final List<String> invoke(List<String> list, List<String> list2) {
        C8255OooO0o0.OooOOO0(list2, "childValue");
        if (list == null) {
            return list2;
        }
        ArrayList o0000ooO = OooOO0.o0000ooO(list);
        o0000ooO.addAll(list2);
        return o0000ooO;
    }
}
