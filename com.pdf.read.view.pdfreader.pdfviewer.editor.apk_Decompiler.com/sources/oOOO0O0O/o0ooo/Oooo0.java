package oOOO0O0O.o0Ooo;

import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class Oooo0 extends C5211Ooooo0o {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Oooo0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return obj != null && C8368OooOo0o.OoooOo0(obj, (Set) this.o0000OO);
            default:
                return super.contains(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m263delegate() {
        switch (this.o0000OO0) {
            case 0:
                return (Set) this.o0000OO;
            default:
                return ((MutableClassToInstanceMap) this.o0000OO).delegate().entrySet();
        }
    }

    public Iterator iterator() {
        switch (this.o0000OO0) {
            case 1:
                return new C5174OooO0oO(delegate().iterator(), 4);
            default:
                return super.iterator();
        }
    }

    public boolean remove(Object obj) {
        boolean z;
        switch (this.o0000OO0) {
            case 0:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.o0000OO;
                set.getClass();
                try {
                    z = set.remove(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    z = false;
                }
                return z;
            default:
                return super.remove(obj);
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    public Object[] toArray() {
        switch (this.o0000OO0) {
            case 1:
                return standardToArray();
            default:
                return super.toArray();
        }
    }

    public Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 1:
                return standardToArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }

    public Object delegate() {
        switch (this.o0000OO0) {
            case 0:
                return (Set) this.o0000OO;
            default:
                return super.delegate();
        }
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public Collection m262delegate() {
        switch (this.o0000OO0) {
            case 0:
                return (Set) this.o0000OO;
            default:
                return super.delegate();
        }
    }
}
