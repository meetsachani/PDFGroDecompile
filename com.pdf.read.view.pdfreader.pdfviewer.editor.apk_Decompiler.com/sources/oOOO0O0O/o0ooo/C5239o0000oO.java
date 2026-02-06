package oOOO0O0O.o0Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.LinkedListMultimap;
import java.io.Serializable;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo00Oo0.C9842o000OOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000000;

/* renamed from: oOOO0O0O.o0Ooo.o0000oO  reason: case insensitive filesystem */
public final class C5239o0000oO implements ListIterator {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public int o0000OOO;
    public Map.Entry o0000OOo;
    public Map.Entry o0000Oo;
    public Map.Entry o0000Oo0;
    public final /* synthetic */ Serializable o0000OoO;

    public C5239o0000oO(LinkedListMultimap linkedListMultimap, Object obj) {
        this.o0000OoO = linkedListMultimap;
        this.o0000OO = obj;
        C9842o000OOo o000ooo = (C9842o000OOo) linkedListMultimap.keyToKeyList.get(obj);
        this.o0000Oo0 = o000ooo == null ? null : o000ooo.Wja3o2vx62;
    }

    public final void add(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000Oo = ((com.google.common.collect.LinkedListMultimap) this.o0000OoO).addNode(this.o0000OO, obj, (o0000O00) this.o0000OOo);
                this.o0000OOO++;
                this.o0000Oo0 = null;
                return;
            default:
                this.o0000Oo = ((LinkedListMultimap) this.o0000OoO).addNode(this.o0000OO, obj, (o000000) this.o0000Oo0);
                this.o0000OOO++;
                this.o0000OOo = null;
                return;
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return ((o0000O00) this.o0000OOo) != null;
            default:
                return ((o000000) this.o0000Oo0) != null;
        }
    }

    public final boolean hasPrevious() {
        switch (this.o0000OO0) {
            case 0:
                return ((o0000O00) this.o0000Oo) != null;
            default:
                return ((o000000) this.o0000Oo) != null;
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                o0000O00 o0000o00 = (o0000O00) this.o0000OOo;
                if (o0000o00 != null) {
                    this.o0000Oo0 = o0000o00;
                    this.o0000Oo = o0000o00;
                    this.o0000OOo = o0000o00.o0000Oo0;
                    this.o0000OOO++;
                    return o0000o00.o0000OO;
                }
                throw new NoSuchElementException();
            default:
                LinkedListMultimap.checkElement((o000000) this.o0000Oo0);
                o000000 o000000 = (o000000) this.o0000Oo0;
                this.o0000OOo = o000000;
                this.o0000Oo = o000000;
                this.o0000Oo0 = o000000.o0000OOO;
                this.o0000OOO++;
                return o000000.o0000Oo;
        }
    }

    public final int nextIndex() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return this.o0000OOO;
        }
    }

    public final Object previous() {
        switch (this.o0000OO0) {
            case 0:
                o0000O00 o0000o00 = (o0000O00) this.o0000Oo;
                if (o0000o00 != null) {
                    this.o0000Oo0 = o0000o00;
                    this.o0000OOo = o0000o00;
                    this.o0000Oo = o0000o00.o0000Oo;
                    this.o0000OOO--;
                    return o0000o00.o0000OO;
                }
                throw new NoSuchElementException();
            default:
                LinkedListMultimap.checkElement((o000000) this.o0000Oo);
                o000000 o000000 = (o000000) this.o0000Oo;
                this.o0000OOo = o000000;
                this.o0000Oo0 = o000000;
                this.o0000Oo = o000000.o0000Oo0;
                this.o0000OOO--;
                return o000000.o0000Oo;
        }
    }

    public final int previousIndex() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO - 1;
            default:
                return this.o0000OOO - 1;
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                C5505OooOOO0.OoooOoO(((o0000O00) this.o0000Oo0) != null, "no calls to next() since the last call to remove()");
                o0000O00 o0000o00 = (o0000O00) this.o0000Oo0;
                if (o0000o00 != ((o0000O00) this.o0000OOo)) {
                    this.o0000Oo = o0000o00.o0000Oo;
                    this.o0000OOO--;
                } else {
                    this.o0000OOo = o0000o00.o0000Oo0;
                }
                ((com.google.common.collect.LinkedListMultimap) this.o0000OoO).removeNode(o0000o00);
                this.o0000Oo0 = null;
                return;
            default:
                C9850o000Ooo.OooO00o(((o000000) this.o0000OOo) != null);
                o000000 o000000 = (o000000) this.o0000OOo;
                if (o000000 != ((o000000) this.o0000Oo0)) {
                    this.o0000Oo = o000000.o0000Oo0;
                    this.o0000OOO--;
                } else {
                    this.o0000Oo0 = o000000.o0000OOO;
                }
                ((LinkedListMultimap) this.o0000OoO).removeNode(o000000);
                this.o0000OOo = null;
                return;
        }
    }

    public final void set(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C5505OooOOO0.OoooOo0(((o0000O00) this.o0000Oo0) != null);
                ((o0000O00) this.o0000Oo0).o0000OO = obj;
                return;
            default:
                C6887OooO0oo.OooOOo0(((o000000) this.o0000OOo) != null);
                ((o000000) this.o0000OOo).o0000Oo = obj;
                return;
        }
    }

    public C5239o0000oO(LinkedListMultimap linkedListMultimap, Object obj, int i) {
        this.o0000OoO = linkedListMultimap;
        C9842o000OOo o000ooo = (C9842o000OOo) linkedListMultimap.keyToKeyList.get(obj);
        int i2 = o000ooo == null ? 0 : o000ooo.HISPj7KHQ7;
        C6887OooO0oo.OooOOOO(i, i2);
        if (i >= i2 / 2) {
            this.o0000Oo = o000ooo == null ? null : o000ooo.eyd3OXAZgV;
            this.o0000OOO = i2;
            while (i < i2) {
                previous();
                i++;
            }
        } else {
            this.o0000Oo0 = o000ooo == null ? null : o000ooo.Wja3o2vx62;
            while (i > 0) {
                next();
                i--;
            }
        }
        this.o0000OO = obj;
        this.o0000OOo = null;
    }

    public C5239o0000oO(com.google.common.collect.LinkedListMultimap linkedListMultimap, Object obj) {
        o0000O00 o0000o00;
        this.o0000OoO = linkedListMultimap;
        this.o0000OO = obj;
        o0000 o0000 = (o0000) linkedListMultimap.keyToKeyList.get(obj);
        if (o0000 == null) {
            o0000o00 = null;
        } else {
            o0000o00 = o0000.HISPj7KHQ7;
        }
        this.o0000OOo = o0000o00;
    }

    public C5239o0000oO(com.google.common.collect.LinkedListMultimap linkedListMultimap, Object obj, int i) {
        int i2;
        o0000O00 o0000o00;
        o0000O00 o0000o002;
        this.o0000OoO = linkedListMultimap;
        o0000 o0000 = (o0000) linkedListMultimap.keyToKeyList.get(obj);
        if (o0000 == null) {
            i2 = 0;
        } else {
            i2 = o0000.eyd3OXAZgV;
        }
        C5505OooOOO0.OoooO(i, i2);
        if (i < i2 / 2) {
            if (o0000 == null) {
                o0000o00 = null;
            } else {
                o0000o00 = o0000.HISPj7KHQ7;
            }
            this.o0000OOo = o0000o00;
            while (true) {
                int i3 = i - 1;
                if (i <= 0) {
                    break;
                }
                next();
                i = i3;
            }
        } else {
            if (o0000 == null) {
                o0000o002 = null;
            } else {
                o0000o002 = o0000.Wja3o2vx62;
            }
            this.o0000Oo = o0000o002;
            this.o0000OOO = i2;
            while (true) {
                int i4 = i + 1;
                if (i >= i2) {
                    break;
                }
                previous();
                i = i4;
            }
        }
        this.o0000OO = obj;
        this.o0000Oo0 = null;
    }
}
