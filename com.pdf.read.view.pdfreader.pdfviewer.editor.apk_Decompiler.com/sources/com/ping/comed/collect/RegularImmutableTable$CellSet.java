package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.C9859o0OoO0o;
import oOOO0O0O.oOo00Oo0.o000O0;
import oOOO0O0O.oOo00Oo0.o000OOo0;

final class RegularImmutableTable$CellSet extends ImmutableSet<o000OOo0> {
    final /* synthetic */ C7008OoooooO this$0;

    private RegularImmutableTable$CellSet(C7008OoooooO ooooooO) {
        this.this$0 = ooooooO;
    }

    public boolean contains(Object obj) {
        if (obj instanceof o000OOo0) {
            o000OOo0 o000ooo0 = (o000OOo0) obj;
            Object obj2 = this.this$0.get(o000ooo0.getRowKey(), o000ooo0.getColumnKey());
            return obj2 != null && obj2.equals(o000ooo0.getValue());
        }
    }

    public ImmutableList<o000OOo0> createAsList() {
        return new ImmutableAsList<o000OOo0>() {
            public ImmutableCollection<o000OOo0> delegateCollection() {
                return RegularImmutableTable$CellSet.this;
            }

            public o000OOo0 get(int i) {
                return RegularImmutableTable$CellSet.this.this$0.DxDJysLV5r(i);
            }
        };
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return ((C9859o0OoO0o) this.this$0).size();
    }

    public /* synthetic */ RegularImmutableTable$CellSet(C7008OoooooO ooooooO, o000O0 o000o0) {
        this(ooooooO);
    }

    public C9852o000OooO iterator() {
        return asList().iterator();
    }
}
