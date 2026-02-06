package com.google.common.collect;

import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class OooOOOO implements Iterator {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public int o0000OOO;
    public int o0000OOo;
    public final /* synthetic */ Serializable o0000Oo0;

    public OooOOOO(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        this.o0000Oo0 = abstractMapBasedMultiset;
        this.o0000OO = abstractMapBasedMultiset.backingMap.eyd3OXAZgV();
        this.o0000OOO = -1;
        this.o0000OOo = abstractMapBasedMultiset.backingMap.DxDJysLV5r;
    }

    public abstract Object HISPj7KHQ7(int i);

    public abstract Object Wja3o2vx62(int i);

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                if (((AbstractMapBasedMultiset) this.o0000Oo0).backingMap.DxDJysLV5r == this.o0000OOo) {
                    return this.o0000OO >= 0;
                }
                throw new ConcurrentModificationException();
            default:
                return this.o0000OOO >= 0;
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                if (hasNext()) {
                    Object Wja3o2vx62 = Wja3o2vx62(this.o0000OO);
                    int i = this.o0000OO;
                    this.o0000OOO = i;
                    this.o0000OO = ((AbstractMapBasedMultiset) this.o0000Oo0).backingMap.OooO00o(i);
                    return Wja3o2vx62;
                }
                throw new NoSuchElementException();
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.o0000Oo0;
                if (compactHashMap.metadata != this.o0000OO) {
                    throw new ConcurrentModificationException();
                } else if (hasNext()) {
                    int i2 = this.o0000OOO;
                    this.o0000OOo = i2;
                    Object HISPj7KHQ7 = HISPj7KHQ7(i2);
                    this.o0000OOO = compactHashMap.getSuccessor(this.o0000OOO);
                    return HISPj7KHQ7;
                } else {
                    throw new NoSuchElementException();
                }
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this.o0000Oo0;
                if (abstractMapBasedMultiset.backingMap.DxDJysLV5r == this.o0000OOo) {
                    C8275HISPj7KHQ7.OooOO0o(this.o0000OOO != -1);
                    abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.OooO0o0(this.o0000OOO);
                    this.o0000OO = abstractMapBasedMultiset.backingMap.OooO0O0(this.o0000OO, this.o0000OOO);
                    this.o0000OOO = -1;
                    this.o0000OOo = abstractMapBasedMultiset.backingMap.DxDJysLV5r;
                    return;
                }
                throw new ConcurrentModificationException();
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.o0000Oo0;
                if (compactHashMap.metadata == this.o0000OO) {
                    C8275HISPj7KHQ7.OooOO0o(this.o0000OOo >= 0);
                    this.o0000OO += 32;
                    compactHashMap.remove(compactHashMap.key(this.o0000OOo));
                    this.o0000OOO = compactHashMap.adjustAfterRemove(this.o0000OOO, this.o0000OOo);
                    this.o0000OOo = -1;
                    return;
                }
                throw new ConcurrentModificationException();
        }
    }

    public OooOOOO(CompactHashMap compactHashMap) {
        this.o0000Oo0 = compactHashMap;
        this.o0000OO = compactHashMap.metadata;
        this.o0000OOO = compactHashMap.firstEntryIndex();
        this.o0000OOo = -1;
    }
}
