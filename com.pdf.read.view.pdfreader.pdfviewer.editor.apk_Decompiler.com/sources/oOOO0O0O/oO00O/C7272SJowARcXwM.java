package oOOO0O0O.oO00O;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oO00O.SJowARcXwM  reason: case insensitive filesystem */
public final class C7272SJowARcXwM extends AbstractSet {
    public final /* synthetic */ C7270OyIbF7L6XB o0000OO0;

    public C7272SJowARcXwM(C7270OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
    }

    public final void clear() {
        C7270OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        for (String HISPj7KHQ7 : oyIbF7L6XB.o0000OO0.HISPj7KHQ7) {
            oyIbF7L6XB.o0000OO0.HISPj7KHQ7(HISPj7KHQ7).cWbN6pumKk(oyIbF7L6XB.o0000OO, (Object) null);
        }
    }

    public final boolean isEmpty() {
        C7270OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        for (String HISPj7KHQ7 : oyIbF7L6XB.o0000OO0.HISPj7KHQ7) {
            if (oyIbF7L6XB.o0000OO0.HISPj7KHQ7(HISPj7KHQ7).eyd3OXAZgV(oyIbF7L6XB.o0000OO) != null) {
                return false;
            }
        }
        return true;
    }

    public final Iterator iterator() {
        return new C7274cWbN6pumKk(this.o0000OO0);
    }

    public final int size() {
        C7270OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        int i = 0;
        for (String HISPj7KHQ7 : oyIbF7L6XB.o0000OO0.HISPj7KHQ7) {
            if (oyIbF7L6XB.o0000OO0.HISPj7KHQ7(HISPj7KHQ7).eyd3OXAZgV(oyIbF7L6XB.o0000OO) != null) {
                i++;
            }
        }
        return i;
    }
}
