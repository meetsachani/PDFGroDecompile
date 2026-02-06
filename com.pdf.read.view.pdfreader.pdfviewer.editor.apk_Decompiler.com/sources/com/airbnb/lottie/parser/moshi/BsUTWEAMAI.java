package com.airbnb.lottie.parser.moshi;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o00oo.C3212BsUTWEAMAI;

public abstract class BsUTWEAMAI implements Iterator {
    public C3212BsUTWEAMAI o0000OO = null;
    public C3212BsUTWEAMAI o0000OO0;
    public int o0000OOO;
    public final /* synthetic */ LinkedHashTreeMap o0000OOo;

    public BsUTWEAMAI(LinkedHashTreeMap linkedHashTreeMap) {
        this.o0000OOo = linkedHashTreeMap;
        this.o0000OO0 = linkedHashTreeMap.header.o0000OOo;
        this.o0000OOO = linkedHashTreeMap.modCount;
    }

    public final C3212BsUTWEAMAI HISPj7KHQ7() {
        C3212BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        LinkedHashTreeMap linkedHashTreeMap = this.o0000OOo;
        if (bsUTWEAMAI == linkedHashTreeMap.header) {
            throw new NoSuchElementException();
        } else if (linkedHashTreeMap.modCount == this.o0000OOO) {
            this.o0000OO0 = bsUTWEAMAI.o0000OOo;
            this.o0000OO = bsUTWEAMAI;
            return bsUTWEAMAI;
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        return this.o0000OO0 != this.o0000OOo.header;
    }

    public Object next() {
        return HISPj7KHQ7();
    }

    public final void remove() {
        C3212BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
        if (bsUTWEAMAI != null) {
            LinkedHashTreeMap linkedHashTreeMap = this.o0000OOo;
            linkedHashTreeMap.removeInternal(bsUTWEAMAI, true);
            this.o0000OO = null;
            this.o0000OOO = linkedHashTreeMap.modCount;
            return;
        }
        throw new IllegalStateException();
    }
}
