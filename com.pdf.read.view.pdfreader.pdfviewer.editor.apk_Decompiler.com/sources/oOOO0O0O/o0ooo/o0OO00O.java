package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

public final class o0OO00O extends C5200OoooO {
    public final /* synthetic */ Iterable o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ o0OO00O(Iterable iterable, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = iterable;
        this.o0000OOO = obj;
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                Iterator it2 = this.o0000OO.iterator();
                it2.getClass();
                C5380OooOOo0 oooOOo0 = (C5380OooOOo0) this.o0000OOO;
                oooOOo0.getClass();
                return new o000000(it2, oooOOo0);
            default:
                return new o000000O(this.o0000OO.iterator(), (C5368OooO0o) this.o0000OOO);
        }
    }
}
