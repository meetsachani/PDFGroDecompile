package oOOO0O0O.o0o00oo0;

import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.Ooooo0o  reason: case insensitive filesystem */
public final class C6152Ooooo0o implements Iterator {
    private Iterator<Map.Entry<Object, Object>> iterator;

    public C6152Ooooo0o(Iterator<Map.Entry<Object, Object>> it2) {
        this.iterator = it2;
    }

    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    public void remove() {
        this.iterator.remove();
    }

    public Map.Entry<Object, Object> next() {
        Map.Entry<Object, Object> next = this.iterator.next();
        return next.getValue() instanceof C6153OooooO0 ? new C6151Ooooo00(next) : next;
    }
}
