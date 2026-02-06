package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6998OoooOo0;
import java.util.Collection;
import java.util.Iterator;

public class OyIbF7L6XB extends C9822o0000Oo {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ o000 o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OyIbF7L6XB(o000 o000, int i) {
        super(2);
        this.o0000OOO = i;
        this.o0000OOo = o000;
    }

    public o000 Wja3o2vx62() {
        switch (this.o0000OOO) {
            case 0:
                return (OooO00o) this.o0000OOo;
            case 1:
                return (C9788Oooo00o) this.o0000OOo;
            default:
                return (C6998OoooOo0) this.o0000OOo;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OOO) {
            case 2:
                if (obj instanceof C9836o0000ooO) {
                    C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
                    Collection collection = (Collection) ((C6998OoooOo0) this.o0000OOo).o0000OO0.asMap().get(o0000ooo.getElement());
                    return collection != null && collection.size() == o0000ooo.getCount();
                }
            default:
                return super.contains(obj);
        }
    }

    public boolean isEmpty() {
        switch (this.o0000OOO) {
            case 2:
                return ((C6998OoooOo0) this.o0000OOo).o0000OO0.isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OOO) {
            case 0:
                return ((OooO00o) this.o0000OOo).entryIterator();
            case 1:
                return ((OooO0OO) ((C9788Oooo00o) this.o0000OOo)).o0000OO0.descendingEntryIterator();
            default:
                return ((C6998OoooOo0) this.o0000OOo).entryIterator();
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OOO) {
            case 2:
                if (obj instanceof C9836o0000ooO) {
                    C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
                    Collection collection = (Collection) ((C6998OoooOo0) this.o0000OOo).o0000OO0.asMap().get(o0000ooo.getElement());
                    if (collection != null && collection.size() == o0000ooo.getCount()) {
                        collection.clear();
                        return true;
                    }
                }
                return false;
            default:
                return super.remove(obj);
        }
    }

    public final int size() {
        switch (this.o0000OOO) {
            case 0:
                return ((OooO00o) this.o0000OOo).distinctElements();
            case 1:
                return ((OooO0OO) ((C9788Oooo00o) this.o0000OOo)).o0000OO0.entrySet().size();
            default:
                return ((C6998OoooOo0) this.o0000OOo).distinctElements();
        }
    }
}
