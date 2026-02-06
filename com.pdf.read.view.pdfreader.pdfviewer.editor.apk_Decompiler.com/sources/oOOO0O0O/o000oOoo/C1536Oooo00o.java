package oOOO0O0O.o000Oooo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Oooo.Oooo00o  reason: case insensitive filesystem */
public final class C1536Oooo00o implements Iterator, C8271HISPj7KHQ7 {
    private final Function1<Object, Iterator<Object>> getChildIterator;
    private Iterator<Object> iterator;
    private final List<Iterator<Object>> stack = new ArrayList();

    public C1536Oooo00o(C1551OoooOoO ooooOoO, Function1 function1) {
        this.getChildIterator = function1;
        this.iterator = ooooOoO;
    }

    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    public final Object next() {
        Object next = this.iterator.next();
        Iterator<Object> invoke = this.getChildIterator.invoke(next);
        if (invoke == null || !invoke.hasNext()) {
            while (!this.iterator.hasNext() && (!this.stack.isEmpty())) {
                this.iterator = (Iterator) OooOO0.o000OO(this.stack);
                C8182OooOOOo.o000OOo(this.stack);
            }
        } else {
            this.stack.add(this.iterator);
            this.iterator = invoke;
        }
        return next;
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
