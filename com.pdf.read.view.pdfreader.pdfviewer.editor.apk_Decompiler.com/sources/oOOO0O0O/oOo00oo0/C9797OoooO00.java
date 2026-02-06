package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C7001Ooooo00;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooO00  reason: case insensitive filesystem */
public abstract class C9797OoooO00 extends C9792Oooo0o0 implements o000 {
    public int add(Object obj, int i) {
        return delegate().add(obj, i);
    }

    public int count(Object obj) {
        return delegate().count(obj);
    }

    public abstract o000 delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public int remove(Object obj, int i) {
        return delegate().remove(obj, i);
    }

    public int setCount(Object obj, int i) {
        return delegate().setCount(obj, i);
    }

    public boolean standardAdd(Object obj) {
        add(obj, 1);
        return true;
    }

    public boolean standardAddAll(Collection<Object> collection) {
        return C7001Ooooo00.HISPj7KHQ7(this, collection);
    }

    public void standardClear() {
        o0OOO0o.Wja3o2vx62(entrySet().iterator());
    }

    public boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    public int standardCount(Object obj) {
        for (C9836o0000ooO o0000ooo : entrySet()) {
            if (C9591OooOO0o.OooO0oo(o0000ooo.getElement(), obj)) {
                return o0000ooo.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(Object obj) {
        return C7001Ooooo00.Wja3o2vx62(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<Object> standardIterator() {
        return C7001Ooooo00.DxDJysLV5r(this);
    }

    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        int i = C7001Ooooo00.HISPj7KHQ7;
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        int i = C7001Ooooo00.HISPj7KHQ7;
        collection.getClass();
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public int standardSetCount(Object obj, int i) {
        int i2 = C7001Ooooo00.HISPj7KHQ7;
        C9850o000Ooo.OyIbF7L6XB(i, "count");
        int count = count(obj);
        int i3 = i - count;
        if (i3 > 0) {
            add(obj, i3);
        } else if (i3 < 0) {
            remove(obj, -i3);
        }
        return count;
    }

    public int standardSize() {
        return C7001Ooooo00.BsUTWEAMAI(this);
    }

    public String standardToString() {
        return entrySet().toString();
    }

    public boolean setCount(Object obj, int i, int i2) {
        return delegate().setCount(obj, i, i2);
    }

    public boolean standardSetCount(Object obj, int i, int i2) {
        int i3 = C7001Ooooo00.HISPj7KHQ7;
        C9850o000Ooo.OyIbF7L6XB(i, "oldCount");
        C9850o000Ooo.OyIbF7L6XB(i2, "newCount");
        if (count(obj) != i) {
            return false;
        }
        setCount(obj, i2);
        return true;
    }
}
