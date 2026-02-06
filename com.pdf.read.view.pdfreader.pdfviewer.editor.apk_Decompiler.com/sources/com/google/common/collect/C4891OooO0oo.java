package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: com.google.common.collect.OooO0oo  reason: case insensitive filesystem */
public class C4891OooO0oo extends AbstractCollection {
    public Collection o0000OO;
    public final Object o0000OO0;
    public final C4891OooO0oo o0000OOO;
    public final Collection o0000OOo;
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo0;

    public C4891OooO0oo(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Collection collection, C4891OooO0oo oooO0oo) {
        this.o0000Oo0 = abstractMapBasedMultimap;
        this.o0000OO0 = obj;
        this.o0000OO = collection;
        this.o0000OOO = oooO0oo;
        this.o0000OOo = oooO0oo == null ? null : oooO0oo.o0000OO;
    }

    public final void DxDJysLV5r() {
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo != null) {
            oooO0oo.DxDJysLV5r();
        } else if (this.o0000OO.isEmpty()) {
            this.o0000Oo0.map.remove(this.o0000OO0);
        }
    }

    public final void HISPj7KHQ7() {
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo != null) {
            oooO0oo.HISPj7KHQ7();
        } else {
            this.o0000Oo0.map.put(this.o0000OO0, this.o0000OO);
        }
    }

    public final void Wja3o2vx62() {
        Collection collection;
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo != null) {
            oooO0oo.Wja3o2vx62();
            if (oooO0oo.o0000OO != this.o0000OOo) {
                throw new ConcurrentModificationException();
            }
        } else if (this.o0000OO.isEmpty() && (collection = (Collection) this.o0000Oo0.map.get(this.o0000OO0)) != null) {
            this.o0000OO = collection;
        }
    }

    public final boolean add(Object obj) {
        Wja3o2vx62();
        boolean isEmpty = this.o0000OO.isEmpty();
        boolean add = this.o0000OO.add(obj);
        if (add) {
            AbstractMapBasedMultimap.access$208(this.o0000Oo0);
            if (isEmpty) {
                HISPj7KHQ7();
            }
        }
        return add;
    }

    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.o0000OO.addAll(collection);
        if (addAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OO.size() - size);
            if (size == 0) {
                HISPj7KHQ7();
            }
        }
        return addAll;
    }

    public final void clear() {
        int size = size();
        if (size != 0) {
            this.o0000OO.clear();
            AbstractMapBasedMultimap.access$220(this.o0000Oo0, size);
            DxDJysLV5r();
        }
    }

    public final boolean contains(Object obj) {
        Wja3o2vx62();
        return this.o0000OO.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        Wja3o2vx62();
        return this.o0000OO.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        Wja3o2vx62();
        return this.o0000OO.equals(obj);
    }

    public final int hashCode() {
        Wja3o2vx62();
        return this.o0000OO.hashCode();
    }

    public final Iterator iterator() {
        Wja3o2vx62();
        return new OyIbF7L6XB(this);
    }

    public final boolean remove(Object obj) {
        Wja3o2vx62();
        boolean remove = this.o0000OO.remove(obj);
        if (remove) {
            AbstractMapBasedMultimap.access$210(this.o0000Oo0);
            DxDJysLV5r();
        }
        return remove;
    }

    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.o0000OO.removeAll(collection);
        if (removeAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OO.size() - size);
            DxDJysLV5r();
        }
        return removeAll;
    }

    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.o0000OO.retainAll(collection);
        if (retainAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OO.size() - size);
            DxDJysLV5r();
        }
        return retainAll;
    }

    public final int size() {
        Wja3o2vx62();
        return this.o0000OO.size();
    }

    public final String toString() {
        Wja3o2vx62();
        return this.o0000OO.toString();
    }
}
