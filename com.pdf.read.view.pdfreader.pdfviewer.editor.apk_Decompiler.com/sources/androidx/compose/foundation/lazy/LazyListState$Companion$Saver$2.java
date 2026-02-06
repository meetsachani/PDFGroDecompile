package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyListState$Companion$Saver$2 extends Lambda implements Function1<List<? extends Integer>, R7N8DF4OVS> {
    public static final LazyListState$Companion$Saver$2 INSTANCE = new LazyListState$Companion$Saver$2();

    public LazyListState$Companion$Saver$2() {
        super(1);
    }

    public final R7N8DF4OVS invoke(List<Integer> list) {
        C8255OooO0o0.OooOOO0(list, "it");
        return new R7N8DF4OVS(list.get(0).intValue(), list.get(1).intValue());
    }
}
