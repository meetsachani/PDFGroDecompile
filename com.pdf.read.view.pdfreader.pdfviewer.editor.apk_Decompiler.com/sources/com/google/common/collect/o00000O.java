package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5225o000000o;

public final class o00000O extends R7N8DF4OVS {
    public final Iterator o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final Object o0000OOO;
    public Object o0000OOo;

    public o00000O(StandardTable standardTable) {
        this.o0000OOO = (Map) standardTable.factory.get();
        this.o0000OO = standardTable.backingMap.values().iterator();
        this.o0000OOo = C5225o000000o.o0000OO0;
    }

    public final Object HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                break;
            default:
                Iterator it2 = this.o0000OO;
                if (!it2.hasNext()) {
                    Wja3o2vx62();
                    return null;
                }
                Range range = (Range) it2.next();
                if (((Cut) this.o0000OOO).isLessThan(range.lowerBound)) {
                    Wja3o2vx62();
                    return null;
                }
                Range intersection = range.intersection(((o0000O) this.o0000OOo).restriction);
                return new ImmutableEntry(intersection.lowerBound, intersection);
        }
        while (true) {
            if (((Iterator) this.o0000OOo).hasNext()) {
                Map.Entry entry = (Map.Entry) ((Iterator) this.o0000OOo).next();
                Object key = entry.getKey();
                Map map = (Map) this.o0000OOO;
                if (!map.containsKey(key)) {
                    map.put(entry.getKey(), entry.getValue());
                    return entry.getKey();
                }
            } else {
                Iterator it3 = this.o0000OO;
                if (it3.hasNext()) {
                    this.o0000OOo = ((Map) it3.next()).entrySet().iterator();
                } else {
                    Wja3o2vx62();
                    return null;
                }
            }
        }
    }

    public o00000O(o0000O o0000o, Iterator it2, Cut cut) {
        this.o0000OOo = o0000o;
        this.o0000OO = it2;
        this.o0000OOO = cut;
    }
}
