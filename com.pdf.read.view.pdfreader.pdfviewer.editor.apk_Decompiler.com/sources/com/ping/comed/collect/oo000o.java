package com.ping.comed.collect;

import java.util.Collection;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;

public final class oo000o extends C9824o0000OoO {
    public final /* synthetic */ StandardTable o0000OO0;

    public oo000o(StandardTable standardTable) {
        this.o0000OO0 = standardTable;
    }

    public final Collection BsUTWEAMAI() {
        return new o00O0O(this, 1);
    }

    public final Set HISPj7KHQ7() {
        return new C7010o00o0O(this);
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO0.containsColumn(obj);
    }

    public final Object get(Object obj) {
        StandardTable standardTable = this.o0000OO0;
        if (standardTable.containsColumn(obj)) {
            return standardTable.column(obj);
        }
        return null;
    }

    public final Set keySet() {
        return this.o0000OO0.columnKeySet();
    }

    public final Object remove(Object obj) {
        StandardTable standardTable = this.o0000OO0;
        if (standardTable.containsColumn(obj)) {
            return standardTable.removeColumn(obj);
        }
        return null;
    }
}
