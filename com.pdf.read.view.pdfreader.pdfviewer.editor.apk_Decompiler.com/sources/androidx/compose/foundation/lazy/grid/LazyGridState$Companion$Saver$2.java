package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyGridState$Companion$Saver$2 extends Lambda implements Function1<List<? extends Integer>, SJowARcXwM> {
    public static final LazyGridState$Companion$Saver$2 INSTANCE = new LazyGridState$Companion$Saver$2();

    public LazyGridState$Companion$Saver$2() {
        super(1);
    }

    public final SJowARcXwM invoke(List<Integer> list) {
        C8255OooO0o0.OooOOO0(list, "it");
        return new SJowARcXwM(list.get(0).intValue(), list.get(1).intValue());
    }
}
