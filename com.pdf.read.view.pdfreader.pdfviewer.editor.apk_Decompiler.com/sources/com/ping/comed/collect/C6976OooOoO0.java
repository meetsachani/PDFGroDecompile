package com.ping.comed.collect;

import com.ping.comed.collect.HashBiMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.OooOoO0  reason: case insensitive filesystem */
public abstract class C6976OooOoO0 implements Iterator {
    public HashBiMap.BiEntry o0000OO = null;
    public int o0000OO0;
    public int o0000OOO = 0;
    public final /* synthetic */ HashBiMap o0000OOo;
    public HashBiMap.BiEntry o0000Oo0 = null;

    public C6976OooOoO0(HashBiMap hashBiMap) {
        this.o0000OOo = hashBiMap;
        this.o0000OO0 = hashBiMap.modCount;
    }

    public abstract Object HISPj7KHQ7(HashBiMap.BiEntry biEntry);

    public final boolean hasNext() {
        HashBiMap hashBiMap = this.o0000OOo;
        if (hashBiMap.modCount != this.o0000OO0) {
            throw new ConcurrentModificationException();
        } else if (this.o0000OO != null) {
            return true;
        } else {
            while (this.o0000OOO < hashBiMap.hashTableKToV.length) {
                HashBiMap.BiEntry[] access$100 = hashBiMap.hashTableKToV;
                int i = this.o0000OOO;
                if (access$100[i] != null) {
                    HashBiMap.BiEntry[] access$1002 = hashBiMap.hashTableKToV;
                    int i2 = this.o0000OOO;
                    this.o0000OOO = i2 + 1;
                    this.o0000OO = access$1002[i2];
                    return true;
                }
                this.o0000OOO = i + 1;
            }
            return false;
        }
    }

    public final Object next() {
        if (this.o0000OOo.modCount != this.o0000OO0) {
            throw new ConcurrentModificationException();
        } else if (hasNext()) {
            HashBiMap.BiEntry biEntry = this.o0000OO;
            this.o0000OO = biEntry.nextInKToVBucket;
            this.o0000Oo0 = biEntry;
            return HISPj7KHQ7(biEntry);
        } else {
            throw new NoSuchElementException();
        }
    }

    public final void remove() {
        HashBiMap hashBiMap = this.o0000OOo;
        if (hashBiMap.modCount == this.o0000OO0) {
            C9850o000Ooo.OooO00o(this.o0000Oo0 != null);
            hashBiMap.delete(this.o0000Oo0);
            this.o0000OO0 = hashBiMap.modCount;
            this.o0000Oo0 = null;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
