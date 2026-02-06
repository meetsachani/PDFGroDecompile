package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import com.google.common.primitives.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo.OoooOoO  reason: case insensitive filesystem */
public abstract class C5208OoooOoO extends C5204OoooOO0 implements o000OOO {
    public int add(Object obj, int i) {
        return delegate().add(obj, i);
    }

    public int count(Object obj) {
        return delegate().count(obj);
    }

    public abstract o000OOO delegate();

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
        return C4924OoooOoO.BsUTWEAMAI(this, collection);
    }

    public void standardClear() {
        C6887OooO0oo.OooOo00(entrySet().iterator());
    }

    public boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    public int standardCount(Object obj) {
        for (C5250o000OO0o o000oo0o : entrySet()) {
            if (C4651Wja3o2vx62.OooOo00(o000oo0o.getElement(), obj)) {
                return o000oo0o.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(Object obj) {
        return C4924OoooOoO.OooO0O0(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<Object> standardIterator() {
        return C4924OoooOoO.OooO0oo(this);
    }

    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        if (collection instanceof o000OOO) {
            collection = ((o000OOO) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof o000OOO) {
            collection = ((o000OOO) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean standardSetCount(Object obj, int i, int i2) {
        return C4924OoooOoO.OooOOoo(this, obj, i, i2);
    }

    public int standardSize() {
        long j = 0;
        for (C5250o000OO0o count : entrySet()) {
            j += (long) count.getCount();
        }
        return HISPj7KHQ7.DxDJysLV5r(j);
    }

    public String standardToString() {
        return entrySet().toString();
    }

    public boolean setCount(Object obj, int i, int i2) {
        return delegate().setCount(obj, i, i2);
    }

    public int standardSetCount(Object obj, int i) {
        C8275HISPj7KHQ7.OooO(i, "count");
        int count = count(obj);
        int i2 = i - count;
        if (i2 > 0) {
            add(obj, i2);
        } else if (i2 < 0) {
            remove(obj, -i2);
        }
        return count;
    }
}
