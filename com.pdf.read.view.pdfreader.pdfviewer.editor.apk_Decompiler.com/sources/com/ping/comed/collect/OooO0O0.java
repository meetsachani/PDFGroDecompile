package com.ping.comed.collect;

import com.ping.comed.base.BsUTWEAMAI;
import com.ping.comed.collect.HashBiMap;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public class OooO0O0 extends C6996OoooOOO {
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        super(map);
        this.o0000OOo = 0;
        this.o0000Oo0 = abstractMapBasedMultimap;
    }

    public void clear() {
        switch (this.o0000OOo) {
            case 0:
                o0OOO0o.Wja3o2vx62(iterator());
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OOo) {
            case 2:
                o00Oo0 o00oo0 = (o00Oo0) this.o0000Oo0;
                return o00oo0.o0000OO.contains(obj, o00oo0.o0000OO0);
            default:
                return super.contains(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000OOO.keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public boolean equals(Object obj) {
        switch (this.o0000OOo) {
            case 0:
                return this == obj || this.o0000OOO.keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000OOO.keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    public Iterator iterator() {
        switch (this.o0000OOo) {
            case 0:
                return new Wja3o2vx62(this, this.o0000OOO.entrySet().iterator(), 2);
            case 1:
                return new OooOo(HashBiMap.this, 0);
            default:
                return super.iterator();
        }
    }

    public final boolean remove(Object obj) {
        int i;
        switch (this.o0000OOo) {
            case 0:
                Collection collection = (Collection) this.o0000OOO.remove(obj);
                if (collection != null) {
                    i = collection.size();
                    collection.clear();
                    AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) this.o0000Oo0, i);
                } else {
                    i = 0;
                }
                return i > 0;
            case 1:
                HashBiMap.Inverse inverse = (HashBiMap.Inverse) this.o0000Oo0;
                HashBiMap.BiEntry access$600 = HashBiMap.this.seekByValue(obj, HashBiMap.hash(obj));
                if (access$600 == null) {
                    return false;
                }
                HashBiMap.this.delete(access$600);
                return true;
            default:
                o00Oo0 o00oo0 = (o00Oo0) this.o0000Oo0;
                return o00oo0.o0000OO.remove(obj, o00oo0.o0000OO0) != null;
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OOo) {
            case 2:
                OooOO0O R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.BsUTWEAMAI(collection));
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return ((o00Oo0) this.o0000Oo0).R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV(R7N8DF4OVS, Maps$EntryFunction.KEY));
            default:
                return super.retainAll(collection);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO0O0(AbstractMap abstractMap, int i) {
        super((Map) abstractMap);
        this.o0000OOo = i;
        this.o0000Oo0 = abstractMap;
    }
}
