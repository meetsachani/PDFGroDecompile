package oOOO0O0O.o0Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.LinkedListMultimap;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000000;

/* renamed from: oOOO0O0O.o0Ooo.o0000oo  reason: case insensitive filesystem */
public final class C5243o0000oo implements ListIterator {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public int o0000OOO;
    public Map.Entry o0000OOo;
    public Map.Entry o0000Oo;
    public Map.Entry o0000Oo0;
    public final /* synthetic */ Serializable o0000OoO;

    public C5243o0000oo(LinkedListMultimap linkedListMultimap, int i) {
        this.o0000OoO = linkedListMultimap;
        this.o0000OO = linkedListMultimap.modCount;
        int size = linkedListMultimap.size();
        C6887OooO0oo.OooOOOO(i, size);
        if (i >= size / 2) {
            this.o0000Oo = linkedListMultimap.tail;
            this.o0000OOO = size;
            while (i < size) {
                HISPj7KHQ7();
                LinkedListMultimap.checkElement((o000000) this.o0000Oo);
                o000000 o000000 = (o000000) this.o0000Oo;
                this.o0000OOo = o000000;
                this.o0000Oo0 = o000000;
                this.o0000Oo = o000000.o0000OOo;
                this.o0000OOO--;
                i++;
            }
        } else {
            this.o0000Oo0 = linkedListMultimap.head;
            while (i > 0) {
                HISPj7KHQ7();
                LinkedListMultimap.checkElement((o000000) this.o0000Oo0);
                o000000 o0000002 = (o000000) this.o0000Oo0;
                this.o0000OOo = o0000002;
                this.o0000Oo = o0000002;
                this.o0000Oo0 = o0000002.o0000OO;
                this.o0000OOO++;
                i--;
            }
        }
        this.o0000OOo = null;
    }

    public final void HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                if (((com.google.common.collect.LinkedListMultimap) this.o0000OoO).modCount != this.o0000OOO) {
                    throw new ConcurrentModificationException();
                }
                return;
            default:
                if (((LinkedListMultimap) this.o0000OoO).modCount != this.o0000OO) {
                    throw new ConcurrentModificationException();
                }
                return;
        }
    }

    public final void add(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                throw new UnsupportedOperationException();
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                throw new UnsupportedOperationException();
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                return ((o0000O00) this.o0000OOo) != null;
            default:
                HISPj7KHQ7();
                return ((o000000) this.o0000Oo0) != null;
        }
    }

    public final boolean hasPrevious() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                return ((o0000O00) this.o0000Oo) != null;
            default:
                HISPj7KHQ7();
                return ((o000000) this.o0000Oo) != null;
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                o0000O00 o0000o00 = (o0000O00) this.o0000OOo;
                if (o0000o00 != null) {
                    this.o0000Oo0 = o0000o00;
                    this.o0000Oo = o0000o00;
                    this.o0000OOo = o0000o00.o0000OOO;
                    this.o0000OO++;
                    return o0000o00;
                }
                throw new NoSuchElementException();
            default:
                HISPj7KHQ7();
                LinkedListMultimap.checkElement((o000000) this.o0000Oo0);
                o000000 o000000 = (o000000) this.o0000Oo0;
                this.o0000OOo = o000000;
                this.o0000Oo = o000000;
                this.o0000Oo0 = o000000.o0000OO;
                this.o0000OOO++;
                return o000000;
        }
    }

    public final int nextIndex() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OOO;
        }
    }

    public final Object previous() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                o0000O00 o0000o00 = (o0000O00) this.o0000Oo;
                if (o0000o00 != null) {
                    this.o0000Oo0 = o0000o00;
                    this.o0000OOo = o0000o00;
                    this.o0000Oo = o0000o00.o0000OOo;
                    this.o0000OO--;
                    return o0000o00;
                }
                throw new NoSuchElementException();
            default:
                HISPj7KHQ7();
                LinkedListMultimap.checkElement((o000000) this.o0000Oo);
                o000000 o000000 = (o000000) this.o0000Oo;
                this.o0000OOo = o000000;
                this.o0000Oo0 = o000000;
                this.o0000Oo = o000000.o0000OOo;
                this.o0000OOO--;
                return o000000;
        }
    }

    public final int previousIndex() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO - 1;
            default:
                return this.o0000OOO - 1;
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                C5505OooOOO0.OoooOoO(((o0000O00) this.o0000Oo0) != null, "no calls to next() since the last call to remove()");
                o0000O00 o0000o00 = (o0000O00) this.o0000Oo0;
                if (o0000o00 != ((o0000O00) this.o0000OOo)) {
                    this.o0000Oo = o0000o00.o0000OOo;
                    this.o0000OO--;
                } else {
                    this.o0000OOo = o0000o00.o0000OOO;
                }
                com.google.common.collect.LinkedListMultimap linkedListMultimap = (com.google.common.collect.LinkedListMultimap) this.o0000OoO;
                linkedListMultimap.removeNode(o0000o00);
                this.o0000Oo0 = null;
                this.o0000OOO = linkedListMultimap.modCount;
                return;
            default:
                HISPj7KHQ7();
                C9850o000Ooo.OooO00o(((o000000) this.o0000OOo) != null);
                o000000 o000000 = (o000000) this.o0000OOo;
                if (o000000 != ((o000000) this.o0000Oo0)) {
                    this.o0000Oo = o000000.o0000OOo;
                    this.o0000OOO--;
                } else {
                    this.o0000Oo0 = o000000.o0000OO;
                }
                LinkedListMultimap linkedListMultimap2 = (LinkedListMultimap) this.o0000OoO;
                linkedListMultimap2.removeNode(o000000);
                this.o0000OOo = null;
                this.o0000OO = linkedListMultimap2.modCount;
                return;
        }
    }

    public final void set(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                throw new UnsupportedOperationException();
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                throw new UnsupportedOperationException();
        }
    }

    public C5243o0000oo(com.google.common.collect.LinkedListMultimap linkedListMultimap, int i) {
        this.o0000OoO = linkedListMultimap;
        this.o0000OOO = linkedListMultimap.modCount;
        int size = linkedListMultimap.size();
        C5505OooOOO0.OoooO(i, size);
        if (i < size / 2) {
            this.o0000OOo = linkedListMultimap.head;
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                HISPj7KHQ7();
                o0000O00 o0000o00 = (o0000O00) this.o0000OOo;
                if (o0000o00 != null) {
                    this.o0000Oo0 = o0000o00;
                    this.o0000Oo = o0000o00;
                    this.o0000OOo = o0000o00.o0000OOO;
                    this.o0000OO++;
                    i = i2;
                } else {
                    throw new NoSuchElementException();
                }
            }
        } else {
            this.o0000Oo = linkedListMultimap.tail;
            this.o0000OO = size;
            while (true) {
                int i3 = i + 1;
                if (i >= size) {
                    break;
                }
                HISPj7KHQ7();
                o0000O00 o0000o002 = (o0000O00) this.o0000Oo;
                if (o0000o002 != null) {
                    this.o0000Oo0 = o0000o002;
                    this.o0000OOo = o0000o002;
                    this.o0000Oo = o0000o002.o0000OOo;
                    this.o0000OO--;
                    i = i3;
                } else {
                    throw new NoSuchElementException();
                }
            }
        }
        this.o0000Oo0 = null;
    }
}
