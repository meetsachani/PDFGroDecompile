package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5174OooO0oO;
import oOOO0O0O.o0Ooo.C5211Ooooo0o;
import oOOO0O0O.o0Ooo.C5244o0000oo0;

public final class eyd3OXAZgV extends C5211Ooooo0o {
    public final Set o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AbstractBiMap o0000OOO;

    public eyd3OXAZgV(AbstractBiMap abstractBiMap, int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                this.o0000OOO = abstractBiMap;
                this.o0000OO = abstractBiMap.inverse.keySet();
                return;
            default:
                this.o0000OOO = abstractBiMap;
                this.o0000OO = abstractBiMap.delegate.entrySet();
                return;
        }
    }

    public void clear() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return this.o0000OO.contains(new C5244o0000oo0(entry));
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
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO.entrySetIterator();
            default:
                return new C5174OooO0oO(this.o0000OOO.entrySet().iterator(), 1);
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Set set = this.o0000OO;
                if (!set.contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                this.o0000OOO.inverse.delegate.remove(entry.getValue());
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
    public final Collection m259delegate() {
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

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m260delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }
}
