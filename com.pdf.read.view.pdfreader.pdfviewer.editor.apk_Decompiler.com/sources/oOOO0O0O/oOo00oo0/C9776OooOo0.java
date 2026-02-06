package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Set;
import oOOO0O0O.oO00OOO.C7289OooO0o0;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOo0  reason: case insensitive filesystem */
public final class C9776OooOo0 extends C9795OoooO {
    public final /* synthetic */ Set o0000OO0;

    public C9776OooOo0(Set set) {
        this.o0000OO0 = set;
    }

    public final boolean contains(Object obj) {
        boolean z;
        if (obj == null) {
            return false;
        }
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        Set set = this.o0000OO0;
        set.getClass();
        try {
            z = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z = false;
        }
        return z;
    }

    public final boolean containsAll(Collection collection) {
        return standardContainsAll(collection);
    }

    public final Object delegate() {
        return this.o0000OO0;
    }

    public final boolean remove(Object obj) {
        boolean z;
        if (obj == null) {
            return false;
        }
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        Set set = this.o0000OO0;
        set.getClass();
        try {
            z = set.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z = false;
        }
        return z;
    }

    public final boolean removeAll(Collection collection) {
        return standardRemoveAll(collection);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4432delegate() {
        return this.o0000OO0;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m4433delegate() {
        return this.o0000OO0;
    }
}
