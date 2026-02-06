package oOOO0O0O.o0Ooooo0;

import com.google.common.collect.C4925OoooOoo;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

public abstract class OooOOO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final ThreadLocal<ArrayList<OooOOO0>> acquiredLocks = new ThreadLocal<>();
    private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, OooOOO0>> lockGraphNodesPerType;
    /* access modifiers changed from: private */
    public static final C5535OooOoO logger = new C5535OooOoO(OooOOO.class);

    static {
        C4925OoooOoo ooooOoo = new C4925OoooOoo();
        ooooOoo.BsUTWEAMAI();
        lockGraphNodesPerType = ooooOoo.eyd3OXAZgV();
    }

    public static void Wja3o2vx62(C5527OooOO0o oooOO0o) {
        if (!oooOO0o.isAcquiredByCurrentThread()) {
            ArrayList arrayList = acquiredLocks.get();
            Objects.requireNonNull(arrayList);
            oooOO0o.getLockGraphNode();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                    return;
                }
            }
        }
    }
}
