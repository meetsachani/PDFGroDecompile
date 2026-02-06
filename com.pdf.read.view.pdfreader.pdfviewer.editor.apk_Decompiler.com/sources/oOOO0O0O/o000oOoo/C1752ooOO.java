package oOOO0O0O.o000oOoo;

import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o000oOoo.ooOO  reason: case insensitive filesystem */
public final class C1752ooOO implements Iterator {
    private Iterator<Map.Entry<Comparable<Object>, Object>> lazyOverflowIterator;
    private boolean nextCalledBeforeRemove;
    public final /* synthetic */ C1742o00Oo0 o0000OO0;
    private int pos = -1;

    public C1752ooOO(C1742o00Oo0 o00oo0) {
        this.o0000OO0 = o00oo0;
    }

    public final Iterator HISPj7KHQ7() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.o0000OO0.overflowEntries.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    public final boolean hasNext() {
        int i = this.pos + 1;
        C1742o00Oo0 o00oo0 = this.o0000OO0;
        if (i >= o00oo0.entryList.size()) {
            return !o00oo0.overflowEntries.isEmpty() && HISPj7KHQ7().hasNext();
        }
        return true;
    }

    public final Object next() {
        this.nextCalledBeforeRemove = true;
        int i = this.pos + 1;
        this.pos = i;
        C1742o00Oo0 o00oo0 = this.o0000OO0;
        return i < o00oo0.entryList.size() ? (Map.Entry) o00oo0.entryList.get(this.pos) : (Map.Entry) HISPj7KHQ7().next();
    }

    public final void remove() {
        if (this.nextCalledBeforeRemove) {
            this.nextCalledBeforeRemove = false;
            int i = C1742o00Oo0.o0000OO0;
            C1742o00Oo0 o00oo0 = this.o0000OO0;
            o00oo0.R7N8DF4OVS();
            if (this.pos < o00oo0.entryList.size()) {
                int i2 = this.pos;
                this.pos = i2 - 1;
                o00oo0.OooO0o0(i2);
                return;
            }
            HISPj7KHQ7().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
