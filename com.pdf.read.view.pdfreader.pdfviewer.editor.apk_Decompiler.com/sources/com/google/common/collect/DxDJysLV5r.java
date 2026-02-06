package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5211Ooooo0o;
import oOOO0O0O.o0Ooo.o00O0000;

public final class DxDJysLV5r extends C5211Ooooo0o {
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
        return new o00O0000(this.o0000OO0.entrySet().iterator(), 0);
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
