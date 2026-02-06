package oOOO0O0O.o000oOoo;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o000oOoo.o00O0O  reason: case insensitive filesystem */
public class C1741o00O0O extends AbstractSet {
    public final /* synthetic */ C1742o00Oo0 o0000OO0;

    public C1741o00O0O(C1742o00Oo0 o00oo0) {
        this.o0000OO0 = o00oo0;
    }

    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (contains(entry)) {
            return false;
        }
        Object value = entry.getValue();
        this.o0000OO0.OooO0Oo((Comparable) entry.getKey(), value);
        return true;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean contains(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.o0000OO0.get(entry.getKey());
        Object value = entry.getValue();
        return obj2 == value || (obj2 != null && obj2.equals(value));
    }

    public Iterator iterator() {
        return new C1752ooOO(this.o0000OO0);
    }

    public final boolean remove(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (!contains(entry)) {
            return false;
        }
        this.o0000OO0.remove(entry.getKey());
        return true;
    }

    public final int size() {
        return this.o0000OO0.size();
    }
}
