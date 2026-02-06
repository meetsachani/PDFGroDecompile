package oOOO0O0O.o0Ooo;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public class o000O00 extends C5204OoooOO0 {
    private final Collection<Map.Entry<Object, Object>> entries;

    public o000O00(Collection collection) {
        this.entries = collection;
    }

    public final Object delegate() {
        return this.entries;
    }

    public final Iterator iterator() {
        return new C5251o000OOo((Iterator) this.entries.iterator(), 1);
    }

    public final Object[] toArray() {
        return standardToArray();
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m267delegate() {
        return this.entries;
    }

    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }
}
