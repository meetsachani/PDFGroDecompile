package com.ping.comed.collect;

import java.util.Collection;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.o000O0;
import oOOO0O0O.oOo00Oo0.o000OOo0;

/* renamed from: com.ping.comed.collect.OoooooO  reason: case insensitive filesystem */
public abstract class C7008OoooooO extends C6983Oooo00O {
    public abstract Object BsUTWEAMAI(int i);

    public abstract o000OOo0 DxDJysLV5r(int i);

    public final Set createCellSet() {
        return isEmpty() ? ImmutableSet.of() : new RegularImmutableTable$CellSet(this, (o000O0) null);
    }

    public final Collection createValues() {
        return isEmpty() ? ImmutableList.of() : new RegularImmutableTable$Values(this, (o000O0) null);
    }
}
