package com.ping.comed.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: com.ping.comed.collect.OooO0o0  reason: case insensitive filesystem */
public class C6964OooO0o0 extends AbstractCollection {
    public final Collection o0000OO;
    public final C6964OooO0o0 o0000OO0;
    public Collection o0000OOO;
    public final Object o0000OOo;
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo0;

    public C6964OooO0o0(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Collection collection, C6964OooO0o0 oooO0o0) {
        this.o0000Oo0 = abstractMapBasedMultimap;
        this.o0000OOo = obj;
        this.o0000OOO = collection;
        this.o0000OO0 = oooO0o0;
        this.o0000OO = oooO0o0 == null ? null : oooO0o0.o0000OOO;
    }

    public final void DxDJysLV5r() {
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 != null) {
            oooO0o0.DxDJysLV5r();
        } else if (this.o0000OOO.isEmpty()) {
            this.o0000Oo0.map.remove(this.o0000OOo);
        }
    }

    public final void HISPj7KHQ7() {
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 != null) {
            oooO0o0.HISPj7KHQ7();
        } else {
            this.o0000Oo0.map.put(this.o0000OOo, this.o0000OOO);
        }
    }

    public final void Wja3o2vx62() {
        Collection collection;
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 != null) {
            oooO0o0.Wja3o2vx62();
            if (oooO0o0.o0000OOO != this.o0000OO) {
                throw new ConcurrentModificationException();
            }
        } else if (this.o0000OOO.isEmpty() && (collection = (Collection) this.o0000Oo0.map.get(this.o0000OOo)) != null) {
            this.o0000OOO = collection;
        }
    }

    public final boolean add(Object obj) {
        Wja3o2vx62();
        boolean isEmpty = this.o0000OOO.isEmpty();
        boolean add = this.o0000OOO.add(obj);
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
        boolean addAll = this.o0000OOO.addAll(collection);
        if (addAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OOO.size() - size);
            if (size == 0) {
                HISPj7KHQ7();
            }
        }
        return addAll;
    }

    public final void clear() {
        int size = size();
        if (size != 0) {
            this.o0000OOO.clear();
            AbstractMapBasedMultimap.access$220(this.o0000Oo0, size);
            DxDJysLV5r();
        }
    }

    public final boolean contains(Object obj) {
        Wja3o2vx62();
        return this.o0000OOO.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        Wja3o2vx62();
        return this.o0000OOO.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        Wja3o2vx62();
        return this.o0000OOO.equals(obj);
    }

    public final int hashCode() {
        Wja3o2vx62();
        return this.o0000OOO.hashCode();
    }

    public final Iterator iterator() {
        Wja3o2vx62();
        return new Wja3o2vx62(this);
    }

    public final boolean remove(Object obj) {
        Wja3o2vx62();
        boolean remove = this.o0000OOO.remove(obj);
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
        boolean removeAll = this.o0000OOO.removeAll(collection);
        if (removeAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OOO.size() - size);
            DxDJysLV5r();
        }
        return removeAll;
    }

    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.o0000OOO.retainAll(collection);
        if (retainAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo0, this.o0000OOO.size() - size);
            DxDJysLV5r();
        }
        return retainAll;
    }

    public final int size() {
        Wja3o2vx62();
        return this.o0000OOO.size();
    }

    public final String toString() {
        Wja3o2vx62();
        return this.o0000OOO.toString();
    }
}
