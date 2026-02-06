package oOOO0O0O.o0Ooo;

import com.google.common.cache.R7N8DF4OVS;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oo.C5408OooO0oo;

public class o000O0 extends AbstractCollection {
    public final Map o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;

    public o000O0(Map map) {
        map.getClass();
        this.o0000OO = map;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.clear();
                return;
            default:
                ((R7N8DF4OVS) this.o0000OO).clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.containsValue(obj);
            default:
                return ((R7N8DF4OVS) this.o0000OO).containsValue(obj);
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.isEmpty();
            default:
                return ((R7N8DF4OVS) this.o0000OO).isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C5174OooO0oO(this.o0000OO.entrySet().iterator(), 1);
            default:
                return new C5408OooO0oo((R7N8DF4OVS) this.o0000OO, 2);
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Map map = this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (C4651Wja3o2vx62.OooOo00(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.size();
            default:
                return ((R7N8DF4OVS) this.o0000OO).size();
        }
    }

    public Object[] toArray() {
        switch (this.o0000OO0) {
            case 1:
                return R7N8DF4OVS.HISPj7KHQ7(this).toArray();
            default:
                return super.toArray();
        }
    }

    public Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 1:
                return R7N8DF4OVS.HISPj7KHQ7(this).toArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }

    public o000O0(R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = r7n8df4ovs;
    }
}
