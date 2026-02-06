package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9767OooO0Oo;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.OooO00o;
import oOOO0O0O.oOo00Oo0.OyIbF7L6XB;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.OoooOo0  reason: case insensitive filesystem */
public final class C6998OoooOo0 extends OooO00o {
    public final C9832o0000oOO o0000OO0;

    public C6998OoooOo0(C9832o0000oOO o0000ooo) {
        this.o0000OO0 = o0000ooo;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean contains(Object obj) {
        return this.o0000OO0.containsKey(obj);
    }

    public final int count(Object obj) {
        Collection collection = (Collection) C6997OoooOOo.SJowARcXwM(obj, this.o0000OO0.asMap());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public final Set createEntrySet() {
        return new OyIbF7L6XB(this, 2);
    }

    public final int distinctElements() {
        return this.o0000OO0.asMap().size();
    }

    public final Set elementSet() {
        return this.o0000OO0.keySet();
    }

    public final Iterator entryIterator() {
        return new C9767OooO0Oo(this.o0000OO0.asMap().entrySet().iterator(), 1);
    }

    public final Iterator iterator() {
        Iterator it2 = this.o0000OO0.entries().iterator();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.KEY);
    }

    public final int remove(Object obj, int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        Collection collection = (Collection) C6997OoooOOo.SJowARcXwM(obj, this.o0000OO0.asMap());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i >= size) {
            collection.clear();
        } else {
            Iterator it2 = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it2.next();
                it2.remove();
            }
        }
        return size;
    }
}
