package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9847o000OoO;

public final class OooOO0 extends C9847o000OoO {
    public final /* synthetic */ Map.Entry o0000OO;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public OooOO0(Wja3o2vx62 wja3o2vx62, Map.Entry entry) {
        this.o0000OO0 = wja3o2vx62;
        this.o0000OO = entry;
    }

    public final int getCount() {
        Count count;
        Map.Entry entry = this.o0000OO;
        Count count2 = (Count) entry.getValue();
        if ((count2 == null || count2.get() == 0) && (count = (Count) ((AbstractMapBasedMultiset) this.o0000OO0.o0000OOo).backingMap.get(entry.getKey())) != null) {
            return count.get();
        }
        if (count2 == null) {
            return 0;
        }
        return count2.get();
    }

    public final Object getElement() {
        return this.o0000OO.getKey();
    }
}
