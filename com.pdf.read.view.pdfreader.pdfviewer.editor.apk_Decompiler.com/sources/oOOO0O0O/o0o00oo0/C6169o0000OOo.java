package oOOO0O0O.o0o00oo0;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.o0000OOo  reason: case insensitive filesystem */
public class C6169o0000OOo extends AbstractSet {
    final /* synthetic */ C6171o0000Oo0 this$0;

    private C6169o0000OOo(C6171o0000Oo0 o0000oo0) {
        this.this$0 = o0000oo0;
    }

    public void clear() {
        this.this$0.clear();
    }

    public boolean contains(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.this$0.get(entry.getKey());
        Object value = entry.getValue();
        return obj2 == value || (obj2 != null && obj2.equals(value));
    }

    public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
        return new o0000OOO(this.this$0, (C6178o0000oO) null);
    }

    public boolean remove(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (!contains(entry)) {
            return false;
        }
        this.this$0.remove(entry.getKey());
        return true;
    }

    public int size() {
        return this.this$0.size();
    }

    public /* synthetic */ C6169o0000OOo(C6171o0000Oo0 o0000oo0, C6178o0000oO o0000oo) {
        this(o0000oo0);
    }

    public boolean add(Map.Entry<Comparable<Object>, Object> entry) {
        if (contains(entry)) {
            return false;
        }
        this.this$0.put(entry.getKey(), entry.getValue());
        return true;
    }
}
