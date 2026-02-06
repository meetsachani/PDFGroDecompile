package oOOO0O0O.o0Ooo;

import com.google.j2objc.annotations.Weak;
import java.util.Set;

public final class o000O extends o000O0Oo {
    /* access modifiers changed from: private */
    @Weak
    public final o000OO0O multimap;

    public o000O(o000OO0O o000oo0o) {
        o000oo0o.getClass();
        this.multimap = o000oo0o;
    }

    public final Set HISPj7KHQ7() {
        return new C5245o0000ooO(this, 2);
    }

    public final void cWbN6pumKk(Object obj) {
        this.multimap.keySet().remove(obj);
    }

    public final void clear() {
        this.multimap.clear();
    }

    public final boolean containsKey(Object obj) {
        return this.multimap.containsKey(obj);
    }

    public final Object get(Object obj) {
        if (this.multimap.containsKey(obj)) {
            return this.multimap.get(obj);
        }
        return null;
    }

    public final boolean isEmpty() {
        return this.multimap.isEmpty();
    }

    public final Set keySet() {
        return this.multimap.keySet();
    }

    public final Object remove(Object obj) {
        if (this.multimap.containsKey(obj)) {
            return this.multimap.removeAll(obj);
        }
        return null;
    }

    public final int size() {
        return this.multimap.keySet().size();
    }
}
