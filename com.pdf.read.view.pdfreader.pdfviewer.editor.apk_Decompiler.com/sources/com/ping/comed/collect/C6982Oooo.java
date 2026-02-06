package com.ping.comed.collect;

import com.ping.comed.collect.MapMakerInternalMap;
import java.util.AbstractQueue;
import java.util.Iterator;
import oOOO0O0O.oO00OOOo.C7295OooO0Oo;
import oOOO0O0O.oOo00Oo0.C9820o00000oo;
import oOOO0O0O.oOo00Oo0.o0000;

/* renamed from: com.ping.comed.collect.Oooo  reason: case insensitive filesystem */
public final class C6982Oooo extends AbstractQueue {
    public final C9820o00000oo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public C6982Oooo(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                C9820o00000oo o00000oo = new C9820o00000oo(1);
                o00000oo.o0000OO = o00000oo;
                o00000oo.o0000OOO = o00000oo;
                this.o0000OO = o00000oo;
                return;
            default:
                C9820o00000oo o00000oo2 = new C9820o00000oo(0);
                o00000oo2.o0000OO = o00000oo2;
                o00000oo2.o0000OOO = o00000oo2;
                this.o0000OO = o00000oo2;
                return;
        }
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                o0000 o0000 = o00000oo.o0000OO;
                while (o0000 != o00000oo) {
                    o0000 nextEvictable = o0000.getNextEvictable();
                    MapMakerInternalMap.nullifyEvictable(o0000);
                    o0000 = nextEvictable;
                }
                o00000oo.o0000OO = o00000oo;
                o00000oo.o0000OOO = o00000oo;
                return;
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                o0000 o00002 = o00000oo2.o0000OO;
                while (o00002 != o00000oo2) {
                    o0000 nextExpirable = o00002.getNextExpirable();
                    MapMakerInternalMap.nullifyExpirable(o00002);
                    o00002 = nextExpirable;
                }
                o00000oo2.o0000OO = o00000oo2;
                o00000oo2.o0000OOO = o00000oo2;
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((o0000) obj).getNextEvictable() != MapMakerInternalMap.NullEntry.INSTANCE;
            default:
                return ((o0000) obj).getNextExpirable() != MapMakerInternalMap.NullEntry.INSTANCE;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                return o00000oo.o0000OO == o00000oo;
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                return o00000oo2.o0000OO == o00000oo2;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                o0000 o0000 = o00000oo.o0000OO;
                if (o0000 == o00000oo) {
                    o0000 = null;
                }
                return new C7295OooO0Oo(this, o0000, 2);
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                o0000 o00002 = o00000oo2.o0000OO;
                if (o00002 == o00000oo2) {
                    o00002 = null;
                }
                return new C7295OooO0Oo(this, o00002, 3);
        }
    }

    public final boolean offer(Object obj) {
        o0000 o0000 = (o0000) obj;
        switch (this.o0000OO0) {
            case 0:
                MapMakerInternalMap.connectEvictables(o0000.getPreviousEvictable(), o0000.getNextEvictable());
                C9820o00000oo o00000oo = this.o0000OO;
                MapMakerInternalMap.connectEvictables(o00000oo.o0000OOO, o0000);
                MapMakerInternalMap.connectEvictables(o0000, o00000oo);
                return true;
            default:
                MapMakerInternalMap.connectExpirables(o0000.getPreviousExpirable(), o0000.getNextExpirable());
                C9820o00000oo o00000oo2 = this.o0000OO;
                MapMakerInternalMap.connectExpirables(o00000oo2.o0000OOO, o0000);
                MapMakerInternalMap.connectExpirables(o0000, o00000oo2);
                return true;
        }
    }

    public final Object peek() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                o0000 o0000 = o00000oo.o0000OO;
                if (o0000 == o00000oo) {
                    return null;
                }
                return o0000;
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                o0000 o00002 = o00000oo2.o0000OO;
                if (o00002 == o00000oo2) {
                    return null;
                }
                return o00002;
        }
    }

    public final Object poll() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                o0000 o0000 = o00000oo.o0000OO;
                if (o0000 == o00000oo) {
                    return null;
                }
                remove(o0000);
                return o0000;
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                o0000 o00002 = o00000oo2.o0000OO;
                if (o00002 == o00000oo2) {
                    return null;
                }
                remove(o00002);
                return o00002;
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                o0000 o0000 = (o0000) obj;
                o0000 previousEvictable = o0000.getPreviousEvictable();
                o0000 nextEvictable = o0000.getNextEvictable();
                MapMakerInternalMap.connectEvictables(previousEvictable, nextEvictable);
                MapMakerInternalMap.nullifyEvictable(o0000);
                return nextEvictable != MapMakerInternalMap.NullEntry.INSTANCE;
            default:
                o0000 o00002 = (o0000) obj;
                o0000 previousExpirable = o00002.getPreviousExpirable();
                o0000 nextExpirable = o00002.getNextExpirable();
                MapMakerInternalMap.connectExpirables(previousExpirable, nextExpirable);
                MapMakerInternalMap.nullifyExpirable(o00002);
                return nextExpirable != MapMakerInternalMap.NullEntry.INSTANCE;
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                C9820o00000oo o00000oo = this.o0000OO;
                int i = 0;
                for (o0000 o0000 = o00000oo.o0000OO; o0000 != o00000oo; o0000 = o0000.getNextEvictable()) {
                    i++;
                }
                return i;
            default:
                C9820o00000oo o00000oo2 = this.o0000OO;
                int i2 = 0;
                for (o0000 o00002 = o00000oo2.o0000OO; o00002 != o00000oo2; o00002 = o00002.getNextExpirable()) {
                    i2++;
                }
                return i2;
        }
    }
}
