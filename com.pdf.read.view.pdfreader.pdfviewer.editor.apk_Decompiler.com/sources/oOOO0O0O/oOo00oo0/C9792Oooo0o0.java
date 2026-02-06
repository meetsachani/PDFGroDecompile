package oOOO0O0O.oOo00Oo0;

import com.ping.comed.base.BsUTWEAMAI;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooo0o0  reason: case insensitive filesystem */
public abstract class C9792Oooo0o0 extends C9796OoooO0 implements Collection {
    public boolean add(Object obj) {
        return delegate().add(obj);
    }

    public boolean addAll(Collection<Object> collection) {
        return delegate().addAll(collection);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(Object obj) {
        return delegate().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return delegate().containsAll(collection);
    }

    public abstract Collection delegate();

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<Object> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        return delegate().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return delegate().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return delegate().retainAll(collection);
    }

    public int size() {
        return delegate().size();
    }

    public boolean standardAddAll(Collection<Object> collection) {
        return o0OOO0o.HISPj7KHQ7(this, collection.iterator());
    }

    public void standardClear() {
        o0OOO0o.Wja3o2vx62(iterator());
    }

    public boolean standardContains(Object obj) {
        return o0OOO0o.eyd3OXAZgV(obj, iterator());
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return C9772OooOOOo.HISPj7KHQ7(this, collection);
    }

    public boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    public boolean standardRemove(Object obj) {
        Iterator<Object> it2 = iterator();
        while (it2.hasNext()) {
            if (C9591OooOO0o.OooO0oo(it2.next(), obj)) {
                it2.remove();
                return true;
            }
        }
        return false;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        Iterator<Object> it2 = iterator();
        OooOO0O BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(collection);
        boolean z = false;
        while (it2.hasNext()) {
            if (BsUTWEAMAI.apply(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public boolean standardRetainAll(Collection<?> collection) {
        Iterator<Object> it2 = iterator();
        OooOO0O R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.BsUTWEAMAI(collection));
        boolean z = false;
        while (it2.hasNext()) {
            if (R7N8DF4OVS.apply(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public String standardToString() {
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        int size = size();
        C9850o000Ooo.OyIbF7L6XB(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb.append('[');
        C7289OooO0o0 oooO0o02 = C9772OooOOOo.HISPj7KHQ7;
        o00Ooo o00ooo = new o00Ooo(this, new C3471R7N8DF4OVS(this, 21), 1);
        oooO0o02.getClass();
        oooO0o02.Wja3o2vx62(sb, o00ooo.iterator());
        sb.append(']');
        return sb.toString();
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    public <T> T[] standardToArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size);
        }
        Iterator it2 = iterator();
        int i = 0;
        while (it2.hasNext()) {
            tArr[i] = it2.next();
            i++;
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    public <T> T[] toArray(T[] tArr) {
        return delegate().toArray(tArr);
    }
}
