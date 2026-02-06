package oOOO0O0O.o0ooO00o;

import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: oOOO0O0O.o0ooO00o.OooO00o  reason: case insensitive filesystem */
public final class C6672OooO00o {
    private final int limit = 16;
    private LinkedList<Object> queue = new LinkedList<>();

    public final Object HISPj7KHQ7(Object obj) {
        if (this.queue.size() > 0 && this.queue.getFirst() == obj) {
            return null;
        }
        Iterator<Object> it2 = this.queue.iterator();
        while (it2.hasNext()) {
            if (obj == it2.next()) {
                it2.remove();
                this.queue.addFirst(obj);
                return null;
            }
        }
        this.queue.addFirst(obj);
        if (this.queue.size() > this.limit) {
            return this.queue.removeLast();
        }
        return null;
    }
}
