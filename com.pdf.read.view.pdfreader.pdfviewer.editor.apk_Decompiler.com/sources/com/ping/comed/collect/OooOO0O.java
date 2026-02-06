package com.ping.comed.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

public final class OooOO0O implements Iterator {
    public Map.Entry o0000OO;
    public boolean o0000OO0;
    public final Iterator o0000OOO;
    public int o0000OOo;
    public final /* synthetic */ AbstractMapBasedMultiset o0000Oo0;

    public OooOO0O(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        this.o0000Oo0 = abstractMapBasedMultiset;
        this.o0000OOO = abstractMapBasedMultiset.backingMap.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.o0000OOo > 0 || this.o0000OOO.hasNext();
    }

    public final Object next() {
        if (this.o0000OOo == 0) {
            Map.Entry entry = (Map.Entry) this.o0000OOO.next();
            this.o0000OO = entry;
            this.o0000OOo = ((Count) entry.getValue()).get();
        }
        this.o0000OOo--;
        this.o0000OO0 = true;
        return this.o0000OO.getKey();
    }

    public final void remove() {
        C9850o000Ooo.OooO00o(this.o0000OO0);
        if (((Count) this.o0000OO.getValue()).get() > 0) {
            if (((Count) this.o0000OO.getValue()).addAndGet(-1) == 0) {
                this.o0000OOO.remove();
            }
            AbstractMapBasedMultiset.access$110(this.o0000Oo0);
            this.o0000OO0 = false;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
