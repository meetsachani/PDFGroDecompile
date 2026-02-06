package com.google.common.collect;

import com.google.common.collect.LinkedHashMultimap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o0Ooo.o00000OO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: com.google.common.collect.OoooOOO  reason: case insensitive filesystem */
public final class C4921OoooOOO implements Iterator {
    public LinkedHashMultimap.ValueEntry o0000OO;
    public o00000OO o0000OO0;
    public int o0000OOO;
    public final /* synthetic */ C4922OoooOOo o0000OOo;

    public C4921OoooOOO(C4922OoooOOo ooooOOo) {
        this.o0000OOo = ooooOOo;
        this.o0000OO0 = ooooOOo.firstEntry;
        this.o0000OOO = ooooOOo.modCount;
    }

    public final boolean hasNext() {
        C4922OoooOOo ooooOOo = this.o0000OOo;
        if (ooooOOo.modCount == this.o0000OOO) {
            return this.o0000OO0 != ooooOOo;
        }
        throw new ConcurrentModificationException();
    }

    public final Object next() {
        if (hasNext()) {
            LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.o0000OO0;
            Object value = valueEntry.getValue();
            this.o0000OO = valueEntry;
            this.o0000OO0 = valueEntry.getSuccessorInValueSet();
            return value;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C4922OoooOOo ooooOOo = this.o0000OOo;
        if (ooooOOo.modCount == this.o0000OOO) {
            C5505OooOOO0.OoooOoO(this.o0000OO != null, "no calls to next() since the last call to remove()");
            ooooOOo.remove(this.o0000OO.getValue());
            this.o0000OOO = ooooOOo.modCount;
            this.o0000OO = null;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
