package com.ping.comed.collect;

import com.ping.comed.base.BsUTWEAMAI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.OoooOOO  reason: case insensitive filesystem */
public class C6996OoooOOO extends C5270o000o0Oo {
    public final /* synthetic */ int o0000OO = 1;
    public final Map o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6996OoooOOO(o00Oo0 o00oo0) {
        super(2);
        this.o0000OOO = o00oo0;
    }

    public Map HISPj7KHQ7() {
        return this.o0000OOO;
    }

    public void clear() {
        switch (this.o0000OO) {
            case 0:
                HISPj7KHQ7().clear();
                return;
            default:
                ((o00Oo0) this.o0000OOO).R7N8DF4OVS(BsUTWEAMAI.Wja3o2vx62());
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO) {
            case 0:
                return HISPj7KHQ7().containsKey(obj);
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                o00Oo0 o00oo0 = (o00Oo0) this.o0000OOO;
                return o00oo0.o0000OO.containsMapping(entry.getKey(), o00oo0.o0000OO0, entry.getValue());
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO) {
            case 0:
                return HISPj7KHQ7().isEmpty();
            default:
                o00Oo0 o00oo0 = (o00Oo0) this.o0000OOO;
                return !o00oo0.o0000OO.containsColumn(o00oo0.o0000OO0);
        }
    }

    public Iterator iterator() {
        switch (this.o0000OO) {
            case 0:
                Iterator it2 = HISPj7KHQ7().entrySet().iterator();
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.KEY);
            default:
                return new C7015ooOO((o00Oo0) this.o0000OOO);
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                HISPj7KHQ7().remove(obj);
                return true;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                o00Oo0 o00oo0 = (o00Oo0) this.o0000OOO;
                return o00oo0.o0000OO.removeMapping(entry.getKey(), o00oo0.o0000OO0, entry.getValue());
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO) {
            case 1:
                return ((o00Oo0) this.o0000OOO).R7N8DF4OVS(BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.BsUTWEAMAI(collection)));
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.o0000OO) {
            case 0:
                return HISPj7KHQ7().size();
            default:
                o00Oo0 o00oo0 = (o00Oo0) this.o0000OOO;
                int i = 0;
                for (Map<C, V> containsKey : o00oo0.o0000OO.backingMap.values()) {
                    if (containsKey.containsKey(o00oo0.o0000OO0)) {
                        i++;
                    }
                }
                return i;
        }
    }

    public C6996OoooOOO(Map map) {
        super(2);
        map.getClass();
        this.o0000OOO = map;
    }
}
