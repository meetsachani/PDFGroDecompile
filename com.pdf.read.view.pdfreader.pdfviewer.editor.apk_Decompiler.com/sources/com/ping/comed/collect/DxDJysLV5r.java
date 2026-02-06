package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9795OoooO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public final class DxDJysLV5r extends C9795OoooO {
    public final /* synthetic */ AbstractBiMap o0000OO0;

    public DxDJysLV5r(AbstractBiMap abstractBiMap) {
        this.o0000OO0 = abstractBiMap;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final Set delegate() {
        return this.o0000OO0.delegate.keySet();
    }

    public final Iterator iterator() {
        Iterator it2 = this.o0000OO0.entrySet().iterator();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.KEY);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Object unused = this.o0000OO0.removeFromBothMaps(obj);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        return standardRemoveAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        return standardRetainAll(collection);
    }
}
