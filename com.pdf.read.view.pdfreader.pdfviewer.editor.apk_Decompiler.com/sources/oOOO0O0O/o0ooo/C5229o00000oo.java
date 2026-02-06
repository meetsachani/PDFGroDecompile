package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.LinkedListMultimap;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000000;

/* renamed from: oOOO0O0O.o0Ooo.o00000oo  reason: case insensitive filesystem */
public final class C5229o00000oo implements Iterator {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final HashSet o0000OOO;
    public Map.Entry o0000OOo;
    public final /* synthetic */ Serializable o0000Oo;
    public Map.Entry o0000Oo0;

    public C5229o00000oo(LinkedListMultimap linkedListMultimap) {
        this.o0000Oo = linkedListMultimap;
        this.o0000OOO = new HashSet(C6997OoooOOo.HISPj7KHQ7(linkedListMultimap.keySet().size()));
        this.o0000Oo0 = linkedListMultimap.head;
        this.o0000OO = linkedListMultimap.modCount;
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                if (((com.google.common.collect.LinkedListMultimap) this.o0000Oo).modCount == this.o0000OO) {
                    return ((o0000O00) this.o0000OOo) != null;
                }
                throw new ConcurrentModificationException();
            default:
                if (((LinkedListMultimap) this.o0000Oo).modCount == this.o0000OO) {
                    return ((o000000) this.o0000Oo0) != null;
                }
                throw new ConcurrentModificationException();
        }
    }

    public final Object next() {
        o0000O00 o0000o00;
        o000000 o000000;
        switch (this.o0000OO0) {
            case 0:
                if (((com.google.common.collect.LinkedListMultimap) this.o0000Oo).modCount == this.o0000OO) {
                    o0000O00 o0000o002 = (o0000O00) this.o0000OOo;
                    if (o0000o002 != null) {
                        this.o0000Oo0 = o0000o002;
                        HashSet hashSet = this.o0000OOO;
                        hashSet.add(o0000o002.o0000OO0);
                        do {
                            o0000o00 = ((o0000O00) this.o0000OOo).o0000OOO;
                            this.o0000OOo = o0000o00;
                            if (o0000o00 == null || hashSet.add(o0000o00.o0000OO0)) {
                                return ((o0000O00) this.o0000Oo0).o0000OO0;
                            }
                            o0000o00 = ((o0000O00) this.o0000OOo).o0000OOO;
                            this.o0000OOo = o0000o00;
                            return ((o0000O00) this.o0000Oo0).o0000OO0;
                        } while (hashSet.add(o0000o00.o0000OO0));
                        return ((o0000O00) this.o0000Oo0).o0000OO0;
                    }
                    throw new NoSuchElementException();
                }
                throw new ConcurrentModificationException();
            default:
                if (((LinkedListMultimap) this.o0000Oo).modCount == this.o0000OO) {
                    LinkedListMultimap.checkElement((o000000) this.o0000Oo0);
                    o000000 o0000002 = (o000000) this.o0000Oo0;
                    this.o0000OOo = o0000002;
                    HashSet hashSet2 = this.o0000OOO;
                    hashSet2.add(o0000002.o0000OO0);
                    do {
                        o000000 = ((o000000) this.o0000Oo0).o0000OO;
                        this.o0000Oo0 = o000000;
                        if (o000000 == null || hashSet2.add(o000000.o0000OO0)) {
                            return ((o000000) this.o0000OOo).o0000OO0;
                        }
                        o000000 = ((o000000) this.o0000Oo0).o0000OO;
                        this.o0000Oo0 = o000000;
                        return ((o000000) this.o0000OOo).o0000OO0;
                    } while (hashSet2.add(o000000.o0000OO0));
                    return ((o000000) this.o0000OOo).o0000OO0;
                }
                throw new ConcurrentModificationException();
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                com.google.common.collect.LinkedListMultimap linkedListMultimap = (com.google.common.collect.LinkedListMultimap) this.o0000Oo;
                if (linkedListMultimap.modCount == this.o0000OO) {
                    C5505OooOOO0.OoooOoO(((o0000O00) this.o0000Oo0) != null, "no calls to next() since the last call to remove()");
                    linkedListMultimap.removeAllNodes(((o0000O00) this.o0000Oo0).o0000OO0);
                    this.o0000Oo0 = null;
                    this.o0000OO = linkedListMultimap.modCount;
                    return;
                }
                throw new ConcurrentModificationException();
            default:
                LinkedListMultimap linkedListMultimap2 = (LinkedListMultimap) this.o0000Oo;
                if (linkedListMultimap2.modCount == this.o0000OO) {
                    C9850o000Ooo.OooO00o(((o000000) this.o0000OOo) != null);
                    linkedListMultimap2.removeAllNodes(((o000000) this.o0000OOo).o0000OO0);
                    this.o0000OOo = null;
                    this.o0000OO = linkedListMultimap2.modCount;
                    return;
                }
                throw new ConcurrentModificationException();
        }
    }

    public C5229o00000oo(com.google.common.collect.LinkedListMultimap linkedListMultimap) {
        this.o0000Oo = linkedListMultimap;
        this.o0000OOO = new HashSet(C4924OoooOoO.OyIbF7L6XB(linkedListMultimap.keySet().size()));
        this.o0000OOo = linkedListMultimap.head;
        this.o0000OO = linkedListMultimap.modCount;
    }
}
