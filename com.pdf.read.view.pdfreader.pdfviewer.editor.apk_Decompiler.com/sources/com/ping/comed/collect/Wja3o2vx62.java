package com.ping.comed.collect;

import com.ping.comed.collect.LinkedHashMultimap;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public class Wja3o2vx62 implements Iterator {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;
    public final Object o0000OOo;

    public Wja3o2vx62(OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = 1;
        this.o0000OOo = oyIbF7L6XB;
        this.o0000OO = oyIbF7L6XB.o0000OO0.entrySet().iterator();
    }

    public void HISPj7KHQ7() {
        C6964OooO0o0 oooO0o0 = (C6964OooO0o0) this.o0000OOo;
        oooO0o0.Wja3o2vx62();
        if (oooO0o0.o0000OOO != ((Collection) this.o0000OOO)) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return ((Iterator) this.o0000OO).hasNext();
            case 1:
                return ((Iterator) this.o0000OO).hasNext();
            case 2:
                return ((Iterator) this.o0000OO).hasNext();
            case 3:
                HISPj7KHQ7();
                return ((Iterator) this.o0000OO).hasNext();
            case 4:
                return ((Iterator) this.o0000OO).hasNext();
            case 5:
                return ((LinkedHashMultimap.ValueEntry) this.o0000OOO) != ((LinkedHashMultimap) this.o0000OOo).multimapHeaderEntry;
            default:
                return ((Iterator) this.o0000OOo).hasNext() || ((Iterator) this.o0000OO).hasNext();
        }
    }

    public final Object next() {
        Object obj = this.o0000OOo;
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) ((Iterator) this.o0000OO).next();
                this.o0000OOO = entry;
                return new HISPj7KHQ7(this, entry, 0);
            case 1:
                Map.Entry entry2 = (Map.Entry) ((Iterator) this.o0000OO).next();
                this.o0000OOO = (Collection) entry2.getValue();
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
                oyIbF7L6XB.getClass();
                Object key = entry2.getKey();
                Collection wrapCollection = oyIbF7L6XB.o0000OO.wrapCollection(key, (Collection) entry2.getValue());
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return new ImmutableEntry(key, wrapCollection);
            case 2:
                Map.Entry entry3 = (Map.Entry) ((Iterator) this.o0000OO).next();
                this.o0000OOO = entry3;
                return entry3.getKey();
            case 3:
                HISPj7KHQ7();
                return ((Iterator) this.o0000OO).next();
            case 4:
                Map.Entry entry4 = (Map.Entry) ((Iterator) this.o0000OO).next();
                this.o0000OOO = entry4;
                return new OooOO0(this, entry4);
            case 5:
                if (hasNext()) {
                    LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.o0000OOO;
                    this.o0000OO = valueEntry;
                    this.o0000OOO = valueEntry.successorInMultimap;
                    return valueEntry;
                }
                throw new NoSuchElementException();
            default:
                if (!((Iterator) this.o0000OO).hasNext()) {
                    Map.Entry entry5 = (Map.Entry) ((Iterator) obj).next();
                    this.o0000OOO = entry5;
                    this.o0000OO = ((Map) entry5.getValue()).entrySet().iterator();
                }
                Map.Entry entry6 = (Map.Entry) ((Iterator) this.o0000OO).next();
                return new Tables$ImmutableCell(((Map.Entry) this.o0000OOO).getKey(), entry6.getKey(), entry6.getValue());
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                C9850o000Ooo.OooO00o(((Map.Entry) this.o0000OOO) != null);
                Object value = ((Map.Entry) this.o0000OOO).getValue();
                ((Iterator) this.o0000OO).remove();
                ((eyd3OXAZgV) this.o0000OOo).o0000OO.removeFromInverseMap(value);
                return;
            case 1:
                ((Iterator) this.o0000OO).remove();
                AbstractMapBasedMultimap.access$220(((OyIbF7L6XB) this.o0000OOo).o0000OO, ((Collection) this.o0000OOO).size());
                ((Collection) this.o0000OOO).clear();
                return;
            case 2:
                C9850o000Ooo.OooO00o(((Map.Entry) this.o0000OOO) != null);
                Collection collection = (Collection) ((Map.Entry) this.o0000OOO).getValue();
                ((Iterator) this.o0000OO).remove();
                AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) ((OooO0O0) this.o0000OOo).o0000Oo0, collection.size());
                collection.clear();
                return;
            case 3:
                ((Iterator) this.o0000OO).remove();
                C6964OooO0o0 oooO0o0 = (C6964OooO0o0) this.o0000OOo;
                AbstractMapBasedMultimap.access$210(oooO0o0.o0000Oo0);
                oooO0o0.DxDJysLV5r();
                return;
            case 4:
                C9850o000Ooo.OooO00o(((Map.Entry) this.o0000OOO) != null);
                AbstractMapBasedMultiset.access$122((AbstractMapBasedMultiset) this.o0000OOo, (long) ((Count) ((Map.Entry) this.o0000OOO).getValue()).getAndSet(0));
                ((Iterator) this.o0000OO).remove();
                this.o0000OOO = null;
                return;
            case 5:
                C9850o000Ooo.OooO00o(((LinkedHashMultimap.ValueEntry) this.o0000OO) != null);
                ((LinkedHashMultimap) this.o0000OOo).remove(((LinkedHashMultimap.ValueEntry) this.o0000OO).getKey(), ((LinkedHashMultimap.ValueEntry) this.o0000OO).getValue());
                this.o0000OO = null;
                return;
            default:
                ((Iterator) this.o0000OO).remove();
                if (((Map) ((Map.Entry) this.o0000OOO).getValue()).isEmpty()) {
                    ((Iterator) this.o0000OOo).remove();
                    return;
                }
                return;
        }
    }

    public Wja3o2vx62(C6964OooO0o0 oooO0o0) {
        this.o0000OO0 = 3;
        this.o0000OOo = oooO0o0;
        Collection collection = oooO0o0.o0000OOO;
        this.o0000OOO = collection;
        this.o0000OO = oooO0o0.o0000Oo0.iteratorOrListIterator(collection);
    }

    public Wja3o2vx62(C6964OooO0o0 oooO0o0, ListIterator listIterator) {
        this.o0000OO0 = 3;
        this.o0000OOo = oooO0o0;
        this.o0000OOO = oooO0o0.o0000OOO;
        this.o0000OO = listIterator;
    }

    public Wja3o2vx62(LinkedHashMultimap linkedHashMultimap) {
        this.o0000OO0 = 5;
        this.o0000OOo = linkedHashMultimap;
        this.o0000OOO = linkedHashMultimap.multimapHeaderEntry.successorInMultimap;
    }

    public Wja3o2vx62(StandardTable standardTable) {
        this.o0000OO0 = 6;
        this.o0000OOo = standardTable.backingMap.entrySet().iterator();
        this.o0000OO = o0OOO0o.DxDJysLV5r();
    }

    public /* synthetic */ Wja3o2vx62(Collection collection, Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = collection;
        this.o0000OO = it2;
    }
}
