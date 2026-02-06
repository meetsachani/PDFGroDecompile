package com.google.common.collect;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0Ooo.o000O0Oo;

/* renamed from: com.google.common.collect.o00000o0  reason: case insensitive filesystem */
public final class C4937o00000o0 extends o000O0Oo {
    public final /* synthetic */ StandardTable o0000OO0;

    public C4937o00000o0(StandardTable standardTable) {
        this.o0000OO0 = standardTable;
    }

    public final Collection BsUTWEAMAI() {
        return new o00000(this, 1);
    }

    public final Set HISPj7KHQ7() {
        return new o00000OO(this);
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO0.containsColumn(obj);
    }

    public final Object get(Object obj) {
        StandardTable standardTable = this.o0000OO0;
        if (!standardTable.containsColumn(obj)) {
            return null;
        }
        Objects.requireNonNull(obj);
        return standardTable.column(obj);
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
