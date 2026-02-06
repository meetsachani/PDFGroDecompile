package oOOO0O0O.oO00O;

import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.oO00O.OooO0O0  reason: case insensitive filesystem */
public final class C7261OooO0O0 implements Iterator {
    private final Iterator<Map.Entry<String, Object>> fieldIterator;
    private boolean startedUnknown;
    private final Iterator<Map.Entry<String, Object>> unknownIterator;

    public C7261OooO0O0(C7263OooO0Oo oooO0Oo, C7272SJowARcXwM sJowARcXwM) {
        this.fieldIterator = new C7274cWbN6pumKk(sJowARcXwM.o0000OO0);
        this.unknownIterator = oooO0Oo.o0000OO.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.fieldIterator.hasNext() || this.unknownIterator.hasNext();
    }

    public final Object next() {
        Iterator<Map.Entry<String, Object>> it2;
        if (!this.startedUnknown) {
            if (this.fieldIterator.hasNext()) {
                it2 = this.fieldIterator;
                return it2.next();
            }
            this.startedUnknown = true;
        }
        it2 = this.unknownIterator;
        return it2.next();
    }

    public final void remove() {
        if (this.startedUnknown) {
            this.unknownIterator.remove();
        }
        this.fieldIterator.remove();
    }
}
