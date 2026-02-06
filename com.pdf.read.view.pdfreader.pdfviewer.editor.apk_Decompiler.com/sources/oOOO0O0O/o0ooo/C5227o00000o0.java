package oOOO0O0O.o0Ooo;

import com.google.common.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* renamed from: oOOO0O0O.o0Ooo.o00000o0  reason: case insensitive filesystem */
public final class C5227o00000o0 extends AbstractSequentialList {
    public final /* synthetic */ LinkedListMultimap o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5227o00000o0(LinkedListMultimap linkedListMultimap, int i) {
        this.o0000OO0 = i;
        this.o0000OO = linkedListMultimap;
    }

    public final ListIterator listIterator(int i) {
        switch (this.o0000OO0) {
            case 0:
                return new C5243o0000oo(this.o0000OO, i);
            default:
                C5243o0000oo o0000oo = new C5243o0000oo(this.o0000OO, i);
                return new C5228o00000oO(o0000oo, o0000oo);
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
