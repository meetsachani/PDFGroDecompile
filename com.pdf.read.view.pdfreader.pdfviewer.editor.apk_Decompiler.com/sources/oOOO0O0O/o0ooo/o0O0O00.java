package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o0O0O00 extends C5200OoooO {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ Iterable o0000OO0;

    public o0O0O00(Iterable iterable, int i) {
        this.o0000OO0 = iterable;
        this.o0000OO = i;
    }

    public final Iterator iterator() {
        Iterable iterable = this.o0000OO0;
        boolean z = iterable instanceof List;
        int i = this.o0000OO;
        if (z) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), i), list.size()).iterator();
        }
        Iterator it2 = iterable.iterator();
        it2.getClass();
        C5505OooOOO0.Oooo0oO(i >= 0, "numberToAdvance must be nonnegative");
        for (int i2 = 0; i2 < i && it2.hasNext(); i2++) {
            it2.next();
        }
        return new oo0o0Oo(it2);
    }
}
