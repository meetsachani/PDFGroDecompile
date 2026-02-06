package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;
import oOOO0O0O.o0Ooo.C5243o0000oo;

public final class o0O0O00 extends AbstractSequentialList {
    public final /* synthetic */ LinkedListMultimap o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o0O0O00(LinkedListMultimap linkedListMultimap, int i) {
        this.o0000OO0 = i;
        this.o0000OO = linkedListMultimap;
    }

    public final ListIterator listIterator(int i) {
        switch (this.o0000OO0) {
            case 0:
                C5243o0000oo o0000oo = new C5243o0000oo(this.o0000OO, i);
                return new oo0o0Oo(o0000oo, o0000oo);
            default:
                return new C5243o0000oo(this.o0000OO, i);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.size;
            default:
                return this.o0000OO.size;
        }
    }
}
