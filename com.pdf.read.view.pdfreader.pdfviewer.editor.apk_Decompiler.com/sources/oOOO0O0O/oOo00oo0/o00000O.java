package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6997OoooOOo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;

public final class o00000O extends C9795OoooO {
    /* access modifiers changed from: private */
    public final C9816o000000o constraint;
    private final Set<Map.Entry<Object, Collection<Object>>> entries;

    public o00000O(Set set, C9816o000000o o000000o) {
        this.entries = set;
        this.constraint = o000000o;
    }

    public final boolean contains(Object obj) {
        return C6997OoooOOo.Wja3o2vx62(obj, this.entries);
    }

    public final boolean containsAll(Collection collection) {
        return standardContainsAll(collection);
    }

    public final Object delegate() {
        return this.entries;
    }

    public final boolean equals(Object obj) {
        return standardEquals(obj);
    }

    public final int hashCode() {
        return standardHashCode();
    }

    public final Iterator iterator() {
        return new o00000O0(this, this.entries.iterator(), 0);
    }

    public final boolean remove(Object obj) {
        Set<Map.Entry<Object, Collection<Object>>> set = this.entries;
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        return set.remove(new C9821o0000OOo(entry));
    }

    public final boolean removeAll(Collection collection) {
        return standardRemoveAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        return standardRetainAll(collection);
    }

    public final Object[] toArray() {
        return standardToArray();
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4442delegate() {
        return this.entries;
    }

    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m4443delegate() {
        return this.entries;
    }
}
