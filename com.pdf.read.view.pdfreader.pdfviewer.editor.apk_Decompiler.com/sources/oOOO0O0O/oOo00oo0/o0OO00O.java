package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.LinkedListMultimap;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5229o00000oo;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;

public final class o0OO00O extends C5270o000o0Oo {
    public final /* synthetic */ LinkedListMultimap o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0OO00O(LinkedListMultimap linkedListMultimap) {
        super(2);
        this.o0000OO = linkedListMultimap;
    }

    public final boolean contains(Object obj) {
        return this.o0000OO.containsKey(obj);
    }

    public final Iterator iterator() {
        return new C5229o00000oo(this.o0000OO);
    }

    public final boolean remove(Object obj) {
        return !this.o0000OO.removeAll(obj).isEmpty();
    }

    public final int size() {
        return this.o0000OO.keyToKeyList.size();
    }
}
