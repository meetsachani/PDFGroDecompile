package com.google.common.collect;

import com.google.common.collect.LinkedHashMultimap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o000oOoO implements Iterator {
    public LinkedHashMultimap.ValueEntry o0000OO;
    public LinkedHashMultimap.ValueEntry o0000OO0;
    public final /* synthetic */ LinkedHashMultimap o0000OOO;

    public o000oOoO(LinkedHashMultimap linkedHashMultimap) {
        this.o0000OOO = linkedHashMultimap;
        this.o0000OO0 = linkedHashMultimap.multimapHeaderEntry.getSuccessorInMultimap();
    }

    public final boolean hasNext() {
        return this.o0000OO0 != this.o0000OOO.multimapHeaderEntry;
    }

    public final Object next() {
        if (hasNext()) {
            LinkedHashMultimap.ValueEntry valueEntry = this.o0000OO0;
            this.o0000OO = valueEntry;
            this.o0000OO0 = valueEntry.getSuccessorInMultimap();
            return valueEntry;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C5505OooOOO0.OoooOoO(this.o0000OO != null, "no calls to next() since the last call to remove()");
        this.o0000OOO.remove(this.o0000OO.getKey(), this.o0000OO.getValue());
        this.o0000OO = null;
    }
}
