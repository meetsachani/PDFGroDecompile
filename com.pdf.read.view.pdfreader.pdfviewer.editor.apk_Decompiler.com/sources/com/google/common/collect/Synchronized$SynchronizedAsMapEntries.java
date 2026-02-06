package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0Ooo.C5244o0000oo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class Synchronized$SynchronizedAsMapEntries<K, V> extends Synchronized$SynchronizedSet<Map.Entry<K, Collection<V>>> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> set, Object obj) {
        super(set, obj);
    }

    public boolean contains(Object obj) {
        boolean z;
        synchronized (this.mutex) {
            Set delegate = delegate();
            if (!(obj instanceof Map.Entry)) {
                z = false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                z = delegate.contains(new C5244o0000oo0(entry));
            }
        }
        return z;
    }

    public boolean containsAll(Collection<?> collection) {
        boolean OooOo0O;
        synchronized (this.mutex) {
            OooOo0O = C8368OooOo0o.OooOo0O(delegate(), collection);
        }
        return OooOo0O;
    }

    public boolean equals(Object obj) {
        boolean OooO00o;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            OooO00o = C4924OoooOoO.OooO00o(delegate(), obj);
        }
        return OooO00o;
    }

    public Iterator<Map.Entry<K, Collection<V>>> iterator() {
        return new oo000o(this, super.iterator(), 1);
    }

    public boolean remove(Object obj) {
        boolean z;
        synchronized (this.mutex) {
            Set delegate = delegate();
            if (!(obj instanceof Map.Entry)) {
                z = false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                z = delegate.remove(new C5244o0000oo0(entry));
            }
        }
        return z;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean Oooo;
        synchronized (this.mutex) {
            Oooo = C6887OooO0oo.Oooo(collection, delegate().iterator());
        }
        return Oooo;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean z;
        synchronized (this.mutex) {
            Iterator it2 = delegate().iterator();
            collection.getClass();
            z = false;
            while (it2.hasNext()) {
                if (!collection.contains(it2.next())) {
                    it2.remove();
                    z = true;
                }
            }
        }
        return z;
    }

    public Object[] toArray() {
        Object[] objArr;
        synchronized (this.mutex) {
            Set delegate = delegate();
            objArr = new Object[delegate.size()];
            eyd3OXAZgV.OooO(delegate, objArr);
        }
        return objArr;
    }

    public <T> T[] toArray(T[] tArr) {
        T[] OooOo00;
        synchronized (this.mutex) {
            OooOo00 = eyd3OXAZgV.OooOo00(delegate(), tArr);
        }
        return OooOo00;
    }
}
