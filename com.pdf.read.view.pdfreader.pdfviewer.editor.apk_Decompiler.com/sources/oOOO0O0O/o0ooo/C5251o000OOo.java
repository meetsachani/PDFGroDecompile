package oOOO0O0O.o0Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: oOOO0O0O.o0Ooo.o000OOo  reason: case insensitive filesystem */
public final class C5251o000OOo extends oOO00O {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5251o000OOo(Iterator it2, int i) {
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
        switch (this.o0000OO0) {
            case 0:
                return ((Iterator) this.o0000OO).next();
            case 1:
                Map.Entry entry = (Map.Entry) ((Iterator) this.o0000OO).next();
                entry.getClass();
                return new C5244o0000oo0(entry);
            default:
                PriorityQueue priorityQueue = (PriorityQueue) this.o0000OO;
                o00000O0 o00000o0 = (o00000O0) priorityQueue.remove();
                Object next = o00000o0.next();
                if (o00000o0.hasNext()) {
                    priorityQueue.add(o00000o0);
                }
                return next;
        }
    }

    public C5251o000OOo(o0OO00O o0oo00o, Comparator comparator) {
        this.o0000OO0 = 2;
        this.o0000OO = new PriorityQueue(2, new C5294o0ooOoO(comparator, 1));
        Iterator it2 = o0oo00o.iterator();
        while (true) {
            o00O0000 o00o0000 = (o00O0000) it2;
            if (o00o0000.o0000OO.hasNext()) {
                Iterator it3 = (Iterator) o00o0000.next();
                if (it3.hasNext()) {
                    ((PriorityQueue) this.o0000OO).add(C6887OooO0oo.Oooo0o(it3));
                }
            } else {
                return;
            }
        }
    }
}
