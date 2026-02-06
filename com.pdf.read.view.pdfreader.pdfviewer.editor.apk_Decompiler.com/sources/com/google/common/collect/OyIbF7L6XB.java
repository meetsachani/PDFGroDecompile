package com.google.common.collect;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public class OyIbF7L6XB implements Iterator {
    public final Iterator o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public Object o0000OOO;
    public Object o0000OOo;

    public OyIbF7L6XB(StandardTable standardTable) {
        this.o0000OO = standardTable.backingMap.entrySet().iterator();
        this.o0000OOo = Iterators$EmptyModifiableIterator.INSTANCE;
    }

    public void HISPj7KHQ7() {
        C4891OooO0oo oooO0oo = (C4891OooO0oo) this.o0000OOo;
        oooO0oo.Wja3o2vx62();
        if (oooO0oo.o0000OO != ((Collection) this.o0000OOO)) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.hasNext();
            case 1:
                return this.o0000OO.hasNext();
            case 2:
                HISPj7KHQ7();
                return this.o0000OO.hasNext();
            default:
                return this.o0000OO.hasNext() || ((Iterator) this.o0000OOo).hasNext();
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) this.o0000OO.next();
                this.o0000OOO = (Collection) entry.getValue();
                return ((OooO00o) this.o0000OOo).R7N8DF4OVS(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.o0000OO.next();
                this.o0000OOO = entry2;
                return entry2.getKey();
            case 2:
                HISPj7KHQ7();
                return this.o0000OO.next();
            default:
                if (!((Iterator) this.o0000OOo).hasNext()) {
                    Map.Entry entry3 = (Map.Entry) this.o0000OO.next();
                    this.o0000OOO = entry3;
                    this.o0000OOo = ((Map) entry3.getValue()).entrySet().iterator();
                }
                Objects.requireNonNull((Map.Entry) this.o0000OOO);
                Map.Entry entry4 = (Map.Entry) ((Iterator) this.o0000OOo).next();
                return new Tables$ImmutableCell(((Map.Entry) this.o0000OOO).getKey(), entry4.getKey(), entry4.getValue());
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                C5505OooOOO0.OoooOoO(((Collection) this.o0000OOO) != null, "no calls to next() since the last call to remove()");
                this.o0000OO.remove();
                AbstractMapBasedMultimap.access$220(((OooO00o) this.o0000OOo).o0000OO, ((Collection) this.o0000OOO).size());
                ((Collection) this.o0000OOO).clear();
                this.o0000OOO = null;
                return;
            case 1:
                C5505OooOOO0.OoooOoO(((Map.Entry) this.o0000OOO) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.o0000OOO).getValue();
                this.o0000OO.remove();
                AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) ((OooO0OO) this.o0000OOo).o0000Oo0, collection.size());
                collection.clear();
                this.o0000OOO = null;
                return;
            case 2:
                this.o0000OO.remove();
                C4891OooO0oo oooO0oo = (C4891OooO0oo) this.o0000OOo;
                AbstractMapBasedMultimap.access$210(oooO0oo.o0000Oo0);
                oooO0oo.DxDJysLV5r();
                return;
            default:
                ((Iterator) this.o0000OOo).remove();
                Map.Entry entry = (Map.Entry) this.o0000OOO;
                Objects.requireNonNull(entry);
                if (((Map) entry.getValue()).isEmpty()) {
                    this.o0000OO.remove();
                    this.o0000OOO = null;
                    return;
                }
                return;
        }
    }

    public OyIbF7L6XB(C4891OooO0oo oooO0oo) {
        this.o0000OOo = oooO0oo;
        Collection collection = oooO0oo.o0000OO;
        this.o0000OOO = collection;
        this.o0000OO = AbstractMapBasedMultimap.iteratorOrListIterator(collection);
    }

    public OyIbF7L6XB(C4891OooO0oo oooO0oo, Iterator it2) {
        this.o0000OOo = oooO0oo;
        this.o0000OOO = oooO0oo.o0000OO;
        this.o0000OO = it2;
    }

    public OyIbF7L6XB(OooO0OO oooO0OO, Iterator it2) {
        this.o0000OOo = oooO0OO;
        this.o0000OO = it2;
    }

    public OyIbF7L6XB(OooO00o oooO00o) {
        this.o0000OOo = oooO00o;
        this.o0000OO = oooO00o.o0000OO0.entrySet().iterator();
    }
}
