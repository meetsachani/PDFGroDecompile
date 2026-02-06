package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6997OoooOOo;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import oOOO0O0O.o0Ooo.o00O0000;
import oOOO0O0O.oO000oo0.OyIbF7L6XB;
import oOOO0O0O.oO00OOO.OooO0o;

public final class o00oO0O extends C9852o000OooO {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o00oO0O(Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = it2;
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return ((Iterator) this.o0000OO).hasNext();
            case 1:
                return ((Iterator) this.o0000OO).hasNext();
            default:
                return !((PriorityQueue) this.o0000OO).isEmpty();
        }
    }

    public final Object next() {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return ((Iterator) obj).next();
            case 1:
                Map.Entry entry = (Map.Entry) ((Iterator) obj).next();
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                entry.getClass();
                return new C9821o0000OOo(entry);
            default:
                PriorityQueue priorityQueue = (PriorityQueue) obj;
                C9861o0ooOoO o0ooooo = (C9861o0ooOoO) priorityQueue.remove();
                Object next = o0ooooo.next();
                if (o0ooooo.hasNext()) {
                    priorityQueue.add(o0ooooo);
                }
                return next;
        }
    }

    public o00oO0O(o00Ooo o00ooo, Comparator comparator) {
        this.o0000OO0 = 2;
        this.o0000OO = new PriorityQueue(2, new OyIbF7L6XB(comparator, 1));
        Iterator it2 = o00ooo.iterator();
        while (true) {
            o00O0000 o00o0000 = (o00O0000) it2;
            if (o00o0000.o0000OO.hasNext()) {
                Iterator it3 = (Iterator) o00o0000.next();
                if (it3.hasNext()) {
                    ((PriorityQueue) this.o0000OO).add(it3 instanceof C9861o0ooOoO ? (C9861o0ooOoO) it3 : new C9861o0ooOoO(it3));
                }
            } else {
                return;
            }
        }
    }
}
