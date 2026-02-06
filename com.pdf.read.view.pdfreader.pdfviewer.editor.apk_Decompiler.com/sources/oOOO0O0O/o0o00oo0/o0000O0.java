package oOOO0O0O.o0o00oo0;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class o0000O0 implements Iterator {
    private Iterator<Map.Entry<Comparable<Object>, Object>> lazyOverflowIterator;
    private int pos;
    final /* synthetic */ C6171o0000Oo0 this$0;

    private o0000O0(C6171o0000Oo0 o0000oo0) {
        this.this$0 = o0000oo0;
        this.pos = o0000oo0.entryList.size();
    }

    private Iterator<Map.Entry<Comparable<Object>, Object>> getOverflowIterator() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntriesDescending.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    public boolean hasNext() {
        int i = this.pos;
        return (i > 0 && i <= this.this$0.entryList.size()) || getOverflowIterator().hasNext();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public Map.Entry<Comparable<Object>, Object> next() {
        if (getOverflowIterator().hasNext()) {
            return getOverflowIterator().next();
        }
        List access$600 = this.this$0.entryList;
        int i = this.pos - 1;
        this.pos = i;
        return (Map.Entry) access$600.get(i);
    }

    public /* synthetic */ o0000O0(C6171o0000Oo0 o0000oo0, C6178o0000oO o0000oo) {
        this(o0000oo0);
    }
}
