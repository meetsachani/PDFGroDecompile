package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.R7N8DF4OVS;
import java.util.Iterator;
import oOOO0O0O.oO00OOO.OooOO0O;

/* renamed from: oOOO0O0O.oOo00Oo0.o0ooOO0  reason: case insensitive filesystem */
public final class C9860o0ooOO0 extends R7N8DF4OVS {
    public final /* synthetic */ Iterator o0000OO;
    public final /* synthetic */ OooOO0O o0000OO0;

    public C9860o0ooOO0(Iterator it2, OooOO0O oooOO0O) {
        this.o0000OO = it2;
        this.o0000OO0 = oooOO0O;
    }

    public final Object HISPj7KHQ7() {
        Object next;
        do {
            Iterator it2 = this.o0000OO;
            if (it2.hasNext()) {
                next = it2.next();
            } else {
                Wja3o2vx62();
                return null;
            }
        } while (!this.o0000OO0.apply(next));
        return next;
    }
}
