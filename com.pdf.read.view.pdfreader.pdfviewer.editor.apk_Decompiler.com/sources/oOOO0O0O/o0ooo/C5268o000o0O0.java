package oOOO0O0O.o0Ooo;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.o000o0O0  reason: case insensitive filesystem */
public final class C5268o000o0O0 extends C5270o000o0Oo {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ Set o0000OOO;
    public final /* synthetic */ Set o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5268o000o0O0(Set set, Set set2, int i) {
        super(1);
        this.o0000OO = i;
        this.o0000OOO = set;
        this.o0000OOo = set2;
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO) {
            case 0:
                return this.o0000OOO.contains(obj) || this.o0000OOo.contains(obj);
            default:
                return this.o0000OOO.contains(obj) && this.o0000OOo.contains(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.o0000OO) {
            case 1:
                return this.o0000OOO.containsAll(collection) && this.o0000OOo.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO) {
            case 0:
                return this.o0000OOO.isEmpty() && this.o0000OOo.isEmpty();
            default:
                return Collections.disjoint(this.o0000OOo, this.o0000OOO);
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO) {
            case 0:
                return new C5296oooo00o(this);
            default:
                return new o000000(this);
        }
    }

    public final int size() {
        switch (this.o0000OO) {
            case 0:
                Set set = this.o0000OOO;
                int size = set.size();
                for (Object contains : this.o0000OOo) {
                    if (!set.contains(contains)) {
                        size++;
                    }
                }
                return size;
            default:
                int i = 0;
                for (Object contains2 : this.o0000OOO) {
                    if (this.o0000OOo.contains(contains2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
