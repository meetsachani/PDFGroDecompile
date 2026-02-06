package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0Ooo.OooO00o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

abstract class AbstractMapBasedMultiset<E> extends OooO00o implements Serializable {
    private static final long serialVersionUID = 0;
    transient C5255o000Oo0o backingMap;
    transient long size;

    public AbstractMapBasedMultiset(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        DxDJysLV5r.OooOo0o(this, objectInputStream, readInt);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        DxDJysLV5r.Oooo00O(this, objectOutputStream);
    }

    public final int add(E e, int i) {
        if (i == 0) {
            return count(e);
        }
        boolean z = true;
        C5505OooOOO0.Oooo0OO(i, "occurrences cannot be negative: %s", i > 0);
        int R7N8DF4OVS = this.backingMap.R7N8DF4OVS(e);
        if (R7N8DF4OVS == -1) {
            this.backingMap.OooO0OO(i, e);
            this.size += (long) i;
            return 0;
        }
        int BsUTWEAMAI = this.backingMap.BsUTWEAMAI(R7N8DF4OVS);
        long j = (long) i;
        long j2 = ((long) BsUTWEAMAI) + j;
        if (j2 > 2147483647L) {
            z = false;
        }
        C5505OooOOO0.Oooo0oo(z, "too many occurrences: %s", j2);
        C5255o000Oo0o o000oo0o = this.backingMap;
        C5505OooOOO0.OoooO0(R7N8DF4OVS, o000oo0o.eyd3OXAZgV);
        o000oo0o.Wja3o2vx62[R7N8DF4OVS] = (int) j2;
        this.size += j;
        return BsUTWEAMAI;
    }

    public void addTo(o000OOO o000ooo) {
        o000ooo.getClass();
        int eyd3OXAZgV = this.backingMap.eyd3OXAZgV();
        while (eyd3OXAZgV >= 0) {
            C5255o000Oo0o o000oo0o = this.backingMap;
            C5505OooOOO0.OoooO0(eyd3OXAZgV, o000oo0o.eyd3OXAZgV);
            o000ooo.add(o000oo0o.HISPj7KHQ7[eyd3OXAZgV], this.backingMap.BsUTWEAMAI(eyd3OXAZgV));
            eyd3OXAZgV = this.backingMap.OooO00o(eyd3OXAZgV);
        }
    }

    public final void clear() {
        this.backingMap.HISPj7KHQ7();
        this.size = 0;
    }

    public final int count(Object obj) {
        return this.backingMap.DxDJysLV5r(obj);
    }

    public final int distinctElements() {
        return this.backingMap.eyd3OXAZgV;
    }

    public final Iterator<E> elementIterator() {
        return new OooOOO(this, 0);
    }

    public final Iterator<C5250o000OO0o> entryIterator() {
        return new OooOOO(this, 1);
    }

    public final Iterator<E> iterator() {
        return C4924OoooOoO.OooO0oo(this);
    }

    public abstract C5255o000Oo0o newBackingMap(int i);

    public final int remove(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        C5505OooOOO0.Oooo0OO(i, "occurrences cannot be negative: %s", i > 0);
        int R7N8DF4OVS = this.backingMap.R7N8DF4OVS(obj);
        if (R7N8DF4OVS == -1) {
            return 0;
        }
        int BsUTWEAMAI = this.backingMap.BsUTWEAMAI(R7N8DF4OVS);
        if (BsUTWEAMAI > i) {
            C5255o000Oo0o o000oo0o = this.backingMap;
            C5505OooOOO0.OoooO0(R7N8DF4OVS, o000oo0o.eyd3OXAZgV);
            o000oo0o.Wja3o2vx62[R7N8DF4OVS] = BsUTWEAMAI - i;
        } else {
            this.backingMap.OooO0o0(R7N8DF4OVS);
            i = BsUTWEAMAI;
        }
        this.size -= (long) i;
        return BsUTWEAMAI;
    }

    public final int setCount(E e, int i) {
        int i2;
        C8275HISPj7KHQ7.OooO(i, "count");
        C5255o000Oo0o o000oo0o = this.backingMap;
        if (i == 0) {
            o000oo0o.getClass();
            i2 = o000oo0o.OooO0Oo(e, C5216Oooooo0.eyd3OXAZgV(e));
        } else {
            i2 = o000oo0o.OooO0OO(i, e);
        }
        this.size += (long) (i - i2);
        return i2;
    }

    public final int size() {
        return HISPj7KHQ7.DxDJysLV5r(this.size);
    }

    public final boolean setCount(E e, int i, int i2) {
        C8275HISPj7KHQ7.OooO(i, "oldCount");
        C8275HISPj7KHQ7.OooO(i2, "newCount");
        int R7N8DF4OVS = this.backingMap.R7N8DF4OVS(e);
        if (R7N8DF4OVS == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.OooO0OO(i2, e);
                this.size += (long) i2;
            }
            return true;
        } else if (this.backingMap.BsUTWEAMAI(R7N8DF4OVS) != i) {
            return false;
        } else {
            if (i2 == 0) {
                this.backingMap.OooO0o0(R7N8DF4OVS);
                this.size -= (long) i;
            } else {
                C5255o000Oo0o o000oo0o = this.backingMap;
                C5505OooOOO0.OoooO0(R7N8DF4OVS, o000oo0o.eyd3OXAZgV);
                o000oo0o.Wja3o2vx62[R7N8DF4OVS] = i2;
                this.size += (long) (i2 - i);
            }
            return true;
        }
    }
}
