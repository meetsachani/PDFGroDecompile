package com.google.common.collect;

import com.google.common.base.R7N8DF4OVS;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.o000O0;
import oOOO0O0O.o0Ooo.o000O0Oo;

public final class o00000 extends o000O0 {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ o000O0Oo o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o00000(o000O0Oo o000o0oo, int i) {
        super((Map) o000o0oo);
        this.o0000OOO = i;
        this.o0000OOo = o000o0oo;
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OOO) {
            case 0:
                if (obj != null) {
                    if (((o00000O0) this.o0000OOo).R7N8DF4OVS(R7N8DF4OVS.DxDJysLV5r(R7N8DF4OVS.BsUTWEAMAI(obj), Maps$EntryFunction.VALUE))) {
                        return true;
                    }
                }
                return false;
            default:
                C4937o00000o0 o00000o0 = (C4937o00000o0) this.o0000OOo;
                for (Map.Entry entry : o00000o0.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        Map unused = o00000o0.o0000OO0.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.o0000OOO) {
            case 0:
                return ((o00000O0) this.o0000OOo).R7N8DF4OVS(R7N8DF4OVS.DxDJysLV5r(R7N8DF4OVS.R7N8DF4OVS(collection), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                C4937o00000o0 o00000o0 = (C4937o00000o0) this.o0000OOo;
                Iterator it2 = C4924OoooOoO.OooOO0o(o00000o0.o0000OO0.columnKeySet().iterator()).iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (collection.contains(o00000o0.o0000OO0.column(next))) {
                        Map unused = o00000o0.o0000OO0.removeColumn(next);
                        z = true;
                    }
                }
                return z;
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.o0000OOO) {
            case 0:
                return ((o00000O0) this.o0000OOo).R7N8DF4OVS(R7N8DF4OVS.DxDJysLV5r(R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS.R7N8DF4OVS(collection)), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                C4937o00000o0 o00000o0 = (C4937o00000o0) this.o0000OOo;
                Iterator it2 = C4924OoooOoO.OooOO0o(o00000o0.o0000OO0.columnKeySet().iterator()).iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!collection.contains(o00000o0.o0000OO0.column(next))) {
                        Map unused = o00000o0.o0000OO0.removeColumn(next);
                        z = true;
                    }
                }
                return z;
        }
    }
}
