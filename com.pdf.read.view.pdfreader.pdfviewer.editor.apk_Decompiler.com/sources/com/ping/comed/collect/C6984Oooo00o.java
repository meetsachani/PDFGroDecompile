package com.ping.comed.collect;

import com.ping.comed.collect.LinkedHashMultimap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o0Oo0oo;

/* renamed from: com.ping.comed.collect.Oooo00o  reason: case insensitive filesystem */
public final class C6984Oooo00o implements Iterator {
    public o0Oo0oo o0000OO;
    public int o0000OO0;
    public final /* synthetic */ Oooo0 o0000OOO;
    public LinkedHashMultimap.ValueEntry o0000OOo;

    public C6984Oooo00o(Oooo0 oooo0) {
        this.o0000OOO = oooo0;
        this.o0000OO = oooo0.firstEntry;
        this.o0000OO0 = oooo0.modCount;
    }

    public final boolean hasNext() {
        Oooo0 oooo0 = this.o0000OOO;
        if (oooo0.modCount == this.o0000OO0) {
            return this.o0000OO != oooo0;
        }
        throw new ConcurrentModificationException();
    }

    public final Object next() {
        if (hasNext()) {
            LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.o0000OO;
            Object value = valueEntry.getValue();
            this.o0000OOo = valueEntry;
            this.o0000OO = valueEntry.getSuccessorInValueSet();
            return value;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        Oooo0 oooo0 = this.o0000OOO;
        if (oooo0.modCount == this.o0000OO0) {
            C9850o000Ooo.OooO00o(this.o0000OOo != null);
            oooo0.remove(this.o0000OOo.getValue());
            this.o0000OO0 = oooo0.modCount;
            this.o0000OOo = null;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
