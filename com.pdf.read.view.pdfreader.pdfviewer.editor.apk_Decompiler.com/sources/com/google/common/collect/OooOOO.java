package com.google.common.collect;

import oOOO0O0O.o0Ooo.C5254o000Oo0O;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class OooOOO extends OooOOOO {
    public final /* synthetic */ int o0000Oo;
    public final /* synthetic */ AbstractMapBasedMultiset o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooOOO(AbstractMapBasedMultiset abstractMapBasedMultiset, int i) {
        super(abstractMapBasedMultiset);
        this.o0000Oo = i;
        this.o0000OoO = abstractMapBasedMultiset;
    }

    public final Object Wja3o2vx62(int i) {
        switch (this.o0000Oo) {
            case 0:
                C5255o000Oo0o o000oo0o = this.o0000OoO.backingMap;
                C5505OooOOO0.OoooO0(i, o000oo0o.eyd3OXAZgV);
                return o000oo0o.HISPj7KHQ7[i];
            default:
                C5255o000Oo0o o000oo0o2 = this.o0000OoO.backingMap;
                C5505OooOOO0.OoooO0(i, o000oo0o2.eyd3OXAZgV);
                return new C5254o000Oo0O(o000oo0o2, i);
        }
    }
}
