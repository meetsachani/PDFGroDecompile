package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000o  reason: case insensitive filesystem */
public class C9826o0000o extends C9792Oooo0o0 {
    private final Collection<Map.Entry<Object, Object>> entries;

    public C9826o0000o(Collection collection) {
        this.entries = collection;
    }

    public final Object delegate() {
        return this.entries;
    }

    public final Iterator iterator() {
        return new o00oO0O((Iterator) super.iterator(), 1);
    }

    public final Object[] toArray() {
        return standardToArray();
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4445delegate() {
        return this.entries;
    }

    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }
}
