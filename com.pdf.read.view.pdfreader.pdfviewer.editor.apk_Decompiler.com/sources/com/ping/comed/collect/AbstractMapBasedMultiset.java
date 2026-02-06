package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.OooO00o;

abstract class AbstractMapBasedMultiset<E> extends OooO00o implements Serializable {
    private static final long serialVersionUID = -2250766705698539974L;
    /* access modifiers changed from: private */
    public transient Map<E, Count> backingMap;
    private transient long size = ((long) C7001Ooooo00.BsUTWEAMAI(this));

    public AbstractMapBasedMultiset(Map<E, Count> map) {
        map.getClass();
        this.backingMap = map;
    }

    public static /* synthetic */ long access$110(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        long j = abstractMapBasedMultiset.size;
        abstractMapBasedMultiset.size = j - 1;
        return j;
    }

    public static /* synthetic */ long access$122(AbstractMapBasedMultiset abstractMapBasedMultiset, long j) {
        long j2 = abstractMapBasedMultiset.size - j;
        abstractMapBasedMultiset.size = j2;
        return j2;
    }

    private static int getAndSet(Count count, int i) {
        if (count == null) {
            return 0;
        }
        return count.getAndSet(i);
    }

    private void readObjectNoData() throws ObjectStreamException {
        throw new InvalidObjectException("Stream data required");
    }

    public int add(E e, int i) {
        if (i == 0) {
            return count(e);
        }
        boolean z = true;
        int i2 = 0;
        C6887OooO0oo.OooOO0O(i > 0, "occurrences cannot be negative: %s", Integer.valueOf(i));
        Count count = this.backingMap.get(e);
        if (count == null) {
            this.backingMap.put(e, new Count(i));
        } else {
            int i3 = count.get();
            long j = ((long) i3) + ((long) i);
            if (j > 2147483647L) {
                z = false;
            }
            C6887OooO0oo.OooOO0O(z, "too many occurrences: %s", Long.valueOf(j));
            count.getAndAdd(i);
            i2 = i3;
        }
        this.size += (long) i;
        return i2;
    }

    public void clear() {
        for (Count count : this.backingMap.values()) {
            count.set(0);
        }
        this.backingMap.clear();
        this.size = 0;
    }

    public int count(Object obj) {
        Count count = (Count) C6997OoooOOo.SJowARcXwM(obj, this.backingMap);
        if (count == null) {
            return 0;
        }
        return count.get();
    }

    public int distinctElements() {
        return this.backingMap.size();
    }

    public Iterator<C9836o0000ooO> entryIterator() {
        return new Wja3o2vx62(this, this.backingMap.entrySet().iterator(), 4);
    }

    public Set<C9836o0000ooO> entrySet() {
        return super.entrySet();
    }

    public Iterator<E> iterator() {
        return new OooOO0O(this);
    }

    public int remove(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        C6887OooO0oo.OooOO0O(i > 0, "occurrences cannot be negative: %s", Integer.valueOf(i));
        Count count = this.backingMap.get(obj);
        if (count == null) {
            return 0;
        }
        int i2 = count.get();
        if (i2 <= i) {
            this.backingMap.remove(obj);
            i = i2;
        }
        count.addAndGet(-i);
        this.size -= (long) i;
        return i2;
    }

    public void setBackingMap(Map<E, Count> map) {
        this.backingMap = map;
    }

    public int setCount(E e, int i) {
        int i2;
        C9850o000Ooo.OyIbF7L6XB(i, "count");
        Map<E, Count> map = this.backingMap;
        if (i == 0) {
            i2 = getAndSet(map.remove(e), i);
        } else {
            Count count = map.get(e);
            int andSet = getAndSet(count, i);
            if (count == null) {
                this.backingMap.put(e, new Count(i));
            }
            i2 = andSet;
        }
        this.size += (long) (i - i2);
        return i2;
    }

    public int size() {
        return C7318Wja3o2vx62.HISPj7KHQ7(this.size);
    }
}
