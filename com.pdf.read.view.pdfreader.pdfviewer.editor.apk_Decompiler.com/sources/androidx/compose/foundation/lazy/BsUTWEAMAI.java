package androidx.compose.foundation.lazy;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.Oooooo0.C1017DxDJysLV5r;
import oOOO0O0O.OoooooO.C1051OooO0o;
import oOOO0O0O.OoooooO.C1060eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

public final class BsUTWEAMAI {
    private final List<Integer> headerIndexes;
    private final C1060eyd3OXAZgV intervals;
    private final Map<Object, Integer> keyToIndexMap;

    public BsUTWEAMAI(C1060eyd3OXAZgV eyd3oxazgv, List list, C8302SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "intervals");
        C8255OooO0o0.OooOOO0(list, "headerIndexes");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "nearestItemsRange");
        this.intervals = eyd3oxazgv;
        this.headerIndexes = list;
        int HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7();
        if (HISPj7KHQ7 >= 0) {
            C1051OooO0o oooO0o = (C1051OooO0o) eyd3oxazgv;
            int min = Math.min(sJowARcXwM.DxDJysLV5r(), oooO0o.DxDJysLV5r() - 1);
            if (min < HISPj7KHQ7) {
                this.keyToIndexMap = HISPj7KHQ7.BsUTWEAMAI();
            } else {
                oooO0o.Wja3o2vx62(HISPj7KHQ7, min, new LazyListItemProviderImplKt$generateKeyToIndexMap$1$1(HISPj7KHQ7, min, new HashMap()));
                throw null;
            }
        } else {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void BsUTWEAMAI(int i) {
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final int DxDJysLV5r() {
        return ((C1051OooO0o) this.intervals).DxDJysLV5r();
    }

    public final void HISPj7KHQ7(C1017DxDJysLV5r dxDJysLV5r, int i, C3061cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        ((DxDJysLV5r) cwbn6pumkk).o0ooOOo(1922528915);
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final Map R7N8DF4OVS() {
        return this.keyToIndexMap;
    }

    public final void Wja3o2vx62(int i) {
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final List eyd3OXAZgV() {
        return this.headerIndexes;
    }
}
