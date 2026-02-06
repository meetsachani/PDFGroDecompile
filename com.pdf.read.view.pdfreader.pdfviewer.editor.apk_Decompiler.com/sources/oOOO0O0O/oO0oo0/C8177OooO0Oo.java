package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C8177OooO0Oo extends C8176HISPj7KHQ7 implements Set {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        C8255OooO0o0.OooOOO0(set, "other");
        if (size() != set.size()) {
            return false;
        }
        return containsAll(set);
    }

    public final int hashCode() {
        Iterator it2 = iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }
}
