package com.ping.comed.collect;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9823o0000Oo0;

/* renamed from: com.ping.comed.collect.ooOO  reason: case insensitive filesystem */
public final class C7015ooOO extends R7N8DF4OVS {
    public final /* synthetic */ o00Oo0 o0000OO;
    public final Iterator o0000OO0;

    public C7015ooOO(o00Oo0 o00oo0) {
        this.o0000OO = o00oo0;
        this.o0000OO0 = o00oo0.o0000OO.backingMap.entrySet().iterator();
    }

    public final Object HISPj7KHQ7() {
        Map.Entry entry;
        do {
            Iterator it2 = this.o0000OO0;
            if (it2.hasNext()) {
                entry = (Map.Entry) it2.next();
            } else {
                Wja3o2vx62();
                return null;
            }
        } while (!((Map) entry.getValue()).containsKey(this.o0000OO.o0000OO0));
        return new C9823o0000Oo0(this, entry);
    }
}
