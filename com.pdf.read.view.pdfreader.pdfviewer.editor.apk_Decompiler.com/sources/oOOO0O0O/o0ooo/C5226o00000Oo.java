package oOOO0O0O.o0Ooo;

import com.google.common.collect.LinkedListMultimap;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.ListIterator;
import oOOO0O0O.oOo00Oo0.C9842o000OOo;

/* renamed from: oOOO0O0O.o0Ooo.o00000Oo  reason: case insensitive filesystem */
public final class C5226o00000Oo extends AbstractSequentialList {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Serializable o0000OOO;

    public /* synthetic */ C5226o00000Oo(Serializable serializable, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = serializable;
        this.o0000OO = obj;
    }

    public final ListIterator listIterator(int i) {
        switch (this.o0000OO0) {
            case 0:
                return new C5239o0000oO((LinkedListMultimap) this.o0000OOO, this.o0000OO, i);
            default:
                return new C5239o0000oO((com.ping.comed.collect.LinkedListMultimap) this.o0000OOO, this.o0000OO, i);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                o0000 o0000 = (o0000) ((LinkedListMultimap) this.o0000OOO).keyToKeyList.get(this.o0000OO);
                if (o0000 == null) {
                    return 0;
                }
                return o0000.eyd3OXAZgV;
            default:
                C9842o000OOo o000ooo = (C9842o000OOo) ((com.ping.comed.collect.LinkedListMultimap) this.o0000OOO).keyToKeyList.get(this.o0000OO);
                if (o000ooo == null) {
                    return 0;
                }
                return o000ooo.HISPj7KHQ7;
        }
    }
}
