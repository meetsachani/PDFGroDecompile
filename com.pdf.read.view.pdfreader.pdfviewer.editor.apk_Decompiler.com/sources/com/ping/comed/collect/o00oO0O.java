package com.ping.comed.collect;

import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;

public class o00oO0O extends C9824o0000OoO {
    public final /* synthetic */ StandardTable o0000OO0;

    public o00oO0O(StandardTable standardTable) {
        this.o0000OO0 = standardTable;
    }

    public final Set HISPj7KHQ7() {
        return new C7010o00o0O(this);
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO0.containsRow(obj);
    }

    public final Object get(Object obj) {
        StandardTable standardTable = this.o0000OO0;
        if (standardTable.containsRow(obj)) {
            return standardTable.row(obj);
        }
        return null;
    }

    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.o0000OO0.backingMap.remove(obj);
    }
}
