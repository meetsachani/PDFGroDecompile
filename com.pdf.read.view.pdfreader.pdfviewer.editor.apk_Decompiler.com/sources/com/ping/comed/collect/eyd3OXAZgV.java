package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9795OoooO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public final class eyd3OXAZgV extends C9795OoooO {
    public final /* synthetic */ AbstractBiMap o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Set o0000OOO;

    public eyd3OXAZgV(AbstractBiMap abstractBiMap, int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                this.o0000OO = abstractBiMap;
                this.o0000OOO = abstractBiMap.inverse.keySet();
                return;
            default:
                this.o0000OO = abstractBiMap;
                this.o0000OOO = abstractBiMap.delegate.entrySet();
                return;
        }
    }

    public void clear() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return C6997OoooOOo.Wja3o2vx62(obj, this.o0000OOO);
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

    public final Object delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return this.o0000OOO;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new Wja3o2vx62(this, this.o0000OOO.iterator(), 0);
            default:
                Iterator it2 = this.o0000OO.entrySet().iterator();
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.VALUE);
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Set set = this.o0000OOO;
                if (!set.contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                this.o0000OO.inverse.delegate.remove(entry.getValue());
                set.remove(entry);
                return true;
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

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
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

    public String toString() {
        switch (this.o0000OO0) {
            case 1:
                return standardToString();
            default:
                return super.toString();
        }
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4319delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return this.o0000OOO;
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

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m4320delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return this.o0000OOO;
        }
    }
}
