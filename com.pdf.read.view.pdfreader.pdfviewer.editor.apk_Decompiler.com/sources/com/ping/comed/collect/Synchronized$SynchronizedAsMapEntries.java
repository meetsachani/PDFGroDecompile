package com.ping.comed.collect;

import com.ping.comed.base.BsUTWEAMAI;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.C9772OooOOOo;
import oOOO0O0O.oOo00Oo0.C9821o0000OOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

class Synchronized$SynchronizedAsMapEntries<K, V> extends Synchronized$SynchronizedSet<Map.Entry<K, Collection<V>>> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> set, Object obj) {
        super(set, obj);
    }

    public boolean contains(Object obj) {
        boolean Wja3o2vx62;
        synchronized (this.mutex) {
            Wja3o2vx62 = C6997OoooOOo.Wja3o2vx62(obj, delegate());
        }
        return Wja3o2vx62;
    }

    public boolean containsAll(Collection<?> collection) {
        boolean HISPj7KHQ7;
        synchronized (this.mutex) {
            HISPj7KHQ7 = C9772OooOOOo.HISPj7KHQ7(delegate(), collection);
        }
        return HISPj7KHQ7;
    }

    public boolean equals(Object obj) {
        boolean OooO0OO;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            OooO0OO = C9850o000Ooo.OooO0OO(delegate(), obj);
        }
        return OooO0OO;
    }

    public Iterator<Map.Entry<K, Collection<V>>> iterator() {
        return new C7013o0ooOO0(this, super.iterator(), 0);
    }

    public boolean remove(Object obj) {
        boolean z;
        synchronized (this.mutex) {
            Set delegate = delegate();
            OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
            if (!(obj instanceof Map.Entry)) {
                z = false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                z = delegate.remove(new C9821o0000OOo(entry));
            }
        }
        return z;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean z;
        synchronized (this.mutex) {
            Iterator it2 = delegate().iterator();
            OooOO0O BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(collection);
            z = false;
            while (it2.hasNext()) {
                if (BsUTWEAMAI.apply(it2.next())) {
                    it2.remove();
                    z = true;
                }
            }
        }
        return z;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean z;
        synchronized (this.mutex) {
            Iterator it2 = delegate().iterator();
            OooOO0O R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.BsUTWEAMAI(collection));
            z = false;
            while (it2.hasNext()) {
                if (R7N8DF4OVS.apply(it2.next())) {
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
            Set<Object> delegate = delegate();
            objArr = new Object[delegate.size()];
            int i = 0;
            for (Object obj : delegate) {
                objArr[i] = obj;
                i++;
            }
        }
        return objArr;
    }

    public <T> T[] toArray(T[] tArr) {
        synchronized (this.mutex) {
            Set<T> delegate = delegate();
            int size = delegate.size();
            if (tArr.length < size) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size);
            }
            int i = 0;
            for (T t : delegate) {
                tArr[i] = t;
                i++;
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
        }
        return tArr;
    }
}
