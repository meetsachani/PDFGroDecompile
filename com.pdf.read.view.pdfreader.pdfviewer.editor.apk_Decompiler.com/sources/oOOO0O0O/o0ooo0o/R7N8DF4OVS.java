package oOOO0O0O.o0OOO0o;

import java.util.ConcurrentModificationException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class R7N8DF4OVS extends DxDJysLV5r {
    private final BsUTWEAMAI builder;
    private int expectedModCount;
    private Object lastIteratedKey;
    private boolean nextWasInvoked;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, OooO[] oooOArr) {
        super(bsUTWEAMAI.OooO00o(), oooOArr);
        this.builder = bsUTWEAMAI;
        this.expectedModCount = bsUTWEAMAI.SJowARcXwM();
    }

    public final void OooO00o(Object obj, Object obj2) {
        if (this.builder.containsKey(obj)) {
            if (hasNext()) {
                Object HISPj7KHQ7 = HISPj7KHQ7();
                this.builder.put(obj, obj2);
                SJowARcXwM(HISPj7KHQ7 != null ? HISPj7KHQ7.hashCode() : 0, this.builder.OooO00o(), HISPj7KHQ7, 0);
            } else {
                this.builder.put(obj, obj2);
            }
            this.expectedModCount = this.builder.SJowARcXwM();
        }
    }

    public final void SJowARcXwM(int i, C3458OooO0oo oooO0oo, Object obj, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            BsUTWEAMAI()[i2].OooO0OO(oooO0oo.OooO00o(), oooO0oo.OooO00o().length, 0);
            while (!C8255OooO0o0.OooO0o(BsUTWEAMAI()[i2].HISPj7KHQ7(), obj)) {
                BsUTWEAMAI()[i2].OooO00o();
            }
            cWbN6pumKk(i2);
            return;
        }
        int Oooo000 = 1 << C3607eyd3OXAZgV.Oooo000(i, i3);
        if (oooO0oo.OooO0O0(Oooo000)) {
            BsUTWEAMAI()[i2].OooO0OO(oooO0oo.OooO00o(), oooO0oo.cWbN6pumKk() * 2, oooO0oo.SJowARcXwM(Oooo000));
            cWbN6pumKk(i2);
            return;
        }
        int OooOOO = oooO0oo.OooOOO(Oooo000);
        C3458OooO0oo OooOOO0 = oooO0oo.OooOOO0(OooOOO);
        BsUTWEAMAI()[i2].OooO0OO(oooO0oo.OooO00o(), oooO0oo.cWbN6pumKk() * 2, OooOOO);
        SJowARcXwM(i, OooOOO0, obj, i2 + 1);
    }

    public final Object next() {
        if (this.builder.SJowARcXwM() == this.expectedModCount) {
            this.lastIteratedKey = HISPj7KHQ7();
            this.nextWasInvoked = true;
            return super.next();
        }
        throw new ConcurrentModificationException();
    }

    public final void remove() {
        if (this.nextWasInvoked) {
            if (hasNext()) {
                Object HISPj7KHQ7 = HISPj7KHQ7();
                C8259OooOO0O.OooO0O0(this.builder).remove(this.lastIteratedKey);
                SJowARcXwM(HISPj7KHQ7 != null ? HISPj7KHQ7.hashCode() : 0, this.builder.OooO00o(), HISPj7KHQ7, 0);
            } else {
                C8259OooOO0O.OooO0O0(this.builder).remove(this.lastIteratedKey);
            }
            this.lastIteratedKey = null;
            this.nextWasInvoked = false;
            this.expectedModCount = this.builder.SJowARcXwM();
            return;
        }
        throw new IllegalStateException();
    }
}
