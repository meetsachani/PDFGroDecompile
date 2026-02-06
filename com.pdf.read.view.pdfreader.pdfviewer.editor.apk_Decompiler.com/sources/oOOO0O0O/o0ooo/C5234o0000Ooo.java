package oOOO0O0O.o0Ooo;

import com.google.common.collect.LinkedListMultimap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo.o0000Ooo  reason: case insensitive filesystem */
public class C5234o0000Ooo extends C5270o000o0Oo {
    public final /* synthetic */ int o0000OO = 0;
    public final Object o0000OOO;

    public C5234o0000Ooo(Map map) {
        super(0);
        map.getClass();
        this.o0000OOO = map;
    }

    public Map HISPj7KHQ7() {
        return (Map) this.o0000OOO;
    }

    public void clear() {
        switch (this.o0000OO) {
            case 1:
                HISPj7KHQ7().clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO) {
            case 0:
                return ((LinkedListMultimap) this.o0000OOO).containsKey(obj);
            default:
                return HISPj7KHQ7().containsKey(obj);
        }
    }

    public boolean isEmpty() {
        switch (this.o0000OO) {
            case 1:
                return HISPj7KHQ7().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public Iterator iterator() {
        switch (this.o0000OO) {
            case 0:
                return new C5229o00000oo((LinkedListMultimap) this.o0000OOO);
            default:
                return new o00O0000(HISPj7KHQ7().entrySet().iterator(), 0);
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO) {
            case 0:
                return !((LinkedListMultimap) this.o0000OOO).removeAll(obj).isEmpty();
            default:
                if (!contains(obj)) {
                    return false;
                }
                HISPj7KHQ7().remove(obj);
                return true;
        }
    }

    public final int size() {
        switch (this.o0000OO) {
            case 0:
                return ((LinkedListMultimap) this.o0000OOO).keyToKeyList.size();
            default:
                return HISPj7KHQ7().size();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5234o0000Ooo(LinkedListMultimap linkedListMultimap) {
        super(0);
        this.o0000OOO = linkedListMultimap;
    }
}
