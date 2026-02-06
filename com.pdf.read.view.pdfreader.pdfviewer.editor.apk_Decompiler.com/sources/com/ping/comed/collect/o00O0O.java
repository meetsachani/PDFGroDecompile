package com.ping.comed.collect;

import com.ping.comed.base.BsUTWEAMAI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

public final class o00O0O extends C6994OoooO0O {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ C9824o0000OoO o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o00O0O(C9824o0000OoO o0000ooo, int i) {
        super(o0000ooo);
        this.o0000OOO = i;
        this.o0000OOo = o0000ooo;
    }

    public final boolean remove(Object obj) {
        C9824o0000OoO o0000ooo = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                if (obj == null) {
                    return false;
                }
                OooOO0O DxDJysLV5r = BsUTWEAMAI.DxDJysLV5r(obj);
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return ((o00Oo0) o0000ooo).R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV(DxDJysLV5r, Maps$EntryFunction.VALUE));
            default:
                oo000o oo000o = (oo000o) o0000ooo;
                for (Map.Entry entry : oo000o.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        Map unused = oo000o.o0000OO0.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
        }
    }

    public final boolean removeAll(Collection collection) {
        C9824o0000OoO o0000ooo = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                OooOO0O BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(collection);
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return ((o00Oo0) o0000ooo).R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI, Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                oo000o oo000o = (oo000o) o0000ooo;
                Iterator it2 = C9850o000Ooo.OooOO0(oo000o.o0000OO0.columnKeySet().iterator()).iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (collection.contains(oo000o.o0000OO0.column(next))) {
                        Map unused = oo000o.o0000OO0.removeColumn(next);
                        z = true;
                    }
                }
                return z;
        }
    }

    public final boolean retainAll(Collection collection) {
        C9824o0000OoO o0000ooo = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                OooOO0O R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.BsUTWEAMAI(collection));
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return ((o00Oo0) o0000ooo).R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV(R7N8DF4OVS, Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                oo000o oo000o = (oo000o) o0000ooo;
                Iterator it2 = C9850o000Ooo.OooOO0(oo000o.o0000OO0.columnKeySet().iterator()).iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!collection.contains(oo000o.o0000OO0.column(next))) {
                        Map unused = oo000o.o0000OO0.removeColumn(next);
                        z = true;
                    }
                }
                return z;
        }
    }
}
