package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8320R7N8DF4OVS implements Iterator, C8271HISPj7KHQ7 {
    private final Iterator<Object> iterator;
    private Object nextItem;
    private int nextState = -1;
    public final /* synthetic */ C8323cWbN6pumKk o0000OO0;

    public C8320R7N8DF4OVS(C8323cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
        this.iterator = cwbn6pumkk.sequence.iterator();
    }

    public final void HISPj7KHQ7() {
        while (this.iterator.hasNext()) {
            Object next = this.iterator.next();
            C8323cWbN6pumKk cwbn6pumkk = this.o0000OO0;
            if (((Boolean) cwbn6pumkk.predicate.invoke(next)).booleanValue() == cwbn6pumkk.sendWhen) {
                this.nextItem = next;
                this.nextState = 1;
                return;
            }
        }
        this.nextState = 0;
    }

    public final boolean hasNext() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        return this.nextState == 1;
    }

    public final Object next() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        if (this.nextState != 0) {
            Object obj = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
