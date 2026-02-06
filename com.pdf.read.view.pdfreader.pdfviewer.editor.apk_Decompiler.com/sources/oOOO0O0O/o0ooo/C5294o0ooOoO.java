package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableSortedMap;
import java.util.Comparator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo.o0ooOoO  reason: case insensitive filesystem */
public final /* synthetic */ class C5294o0ooOoO implements Comparator {
    public final /* synthetic */ Comparator o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5294o0ooOoO(Comparator comparator, int i) {
        this.o0000OO0 = i;
        this.o0000OO = comparator;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                return ImmutableSortedMap.lambda$fromEntries$0(this.o0000OO, (Map.Entry) obj, (Map.Entry) obj2);
            default:
                return this.o0000OO.compare(((o00000O0) obj).HISPj7KHQ7(), ((o00000O0) obj2).HISPj7KHQ7());
        }
    }
}
