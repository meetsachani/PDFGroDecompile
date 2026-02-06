package oOOO0O0O.o0o00oo0;

import java.util.Iterator;
import java.util.Map;

public final class o0000OOO implements Iterator {
    private Iterator<Map.Entry<Comparable<Object>, Object>> lazyOverflowIterator;
    private boolean nextCalledBeforeRemove;
    private int pos;
    final /* synthetic */ C6171o0000Oo0 this$0;

    private o0000OOO(C6171o0000Oo0 o0000oo0) {
        this.this$0 = o0000oo0;
        this.pos = -1;
    }

    private Iterator<Map.Entry<Comparable<Object>, Object>> getOverflowIterator() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntries.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    public boolean hasNext() {
        if (this.pos + 1 >= this.this$0.entryList.size()) {
            return !this.this$0.overflowEntries.isEmpty() && getOverflowIterator().hasNext();
        }
        return true;
    }

    public void remove() {
        if (this.nextCalledBeforeRemove) {
            this.nextCalledBeforeRemove = false;
            this.this$0.checkMutable();
            if (this.pos < this.this$0.entryList.size()) {
                C6171o0000Oo0 o0000oo0 = this.this$0;
                int i = this.pos;
                this.pos = i - 1;
                Object unused = o0000oo0.removeArrayEntryAt(i);
                return;
            }
            getOverflowIterator().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    public Map.Entry<Comparable<Object>, Object> next() {
        this.nextCalledBeforeRemove = true;
        int i = this.pos + 1;
        this.pos = i;
        if (i < this.this$0.entryList.size()) {
            return (Map.Entry) this.this$0.entryList.get(this.pos);
        }
        return getOverflowIterator().next();
    }

    public /* synthetic */ o0000OOO(C6171o0000Oo0 o0000oo0, C6178o0000oO o0000oo) {
        this(o0000oo0);
    }
}
