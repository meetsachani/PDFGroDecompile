package com.google.common.collect;

import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0Ooo.o000O0Oo;

/* renamed from: com.google.common.collect.o00000oO  reason: case insensitive filesystem */
public class C4938o00000oO extends o000O0Oo {
    public final /* synthetic */ StandardTable o0000OO0;

    public C4938o00000oO(StandardTable standardTable) {
        this.o0000OO0 = standardTable;
    }

    public final Set HISPj7KHQ7() {
        return new o00000OO(this);
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO0.containsRow(obj);
    }

    public final Object get(Object obj) {
        StandardTable standardTable = this.o0000OO0;
        if (!standardTable.containsRow(obj)) {
            return null;
        }
        Objects.requireNonNull(obj);
        return standardTable.row(obj);
    }

    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.o0000OO0.backingMap.remove(obj);
    }
}
