package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6997OoooOOo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O0o0.HISPj7KHQ7;
import oOOO0O0O.oO00OOO.OooO0o;

public class o00000OO extends C9792Oooo0o0 {
    public final Collection o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ o00000OO(Collection collection, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = collection;
        this.o0000OOO = obj;
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return standardContains(obj);
            default:
                return C6997OoooOOo.Wja3o2vx62(obj, this.o0000OO);
        }
    }

    public final boolean containsAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardContainsAll(collection);
            default:
                return standardContainsAll(collection);
        }
    }

    public final Object delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new HISPj7KHQ7(((Set) this.o0000OOO).iterator(), 2);
            default:
                return new o00000O0(this, this.o0000OO.iterator(), 1);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return standardRemove(obj);
            default:
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return this.o0000OO.remove(new C9821o0000OOo(entry));
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return standardRemoveAll(collection);
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardRetainAll(collection);
            default:
                return standardRetainAll(collection);
        }
    }

    public final Object[] toArray() {
        switch (this.o0000OO0) {
            case 0:
                return standardToArray();
            default:
                return standardToArray();
        }
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4444delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 0:
                return standardToArray(objArr);
            default:
                return standardToArray(objArr);
        }
    }
}
