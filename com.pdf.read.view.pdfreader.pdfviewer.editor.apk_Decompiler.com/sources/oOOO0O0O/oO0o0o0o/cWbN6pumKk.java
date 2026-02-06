package oOOO0O0O.oO0O0o0O;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final Iterator<Object> delegateIterator;
    public final /* synthetic */ SJowARcXwM o0000OO0;

    public cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = sJowARcXwM;
        this.delegateIterator = sJowARcXwM.delegate.iterator();
    }

    public final boolean hasNext() {
        return this.delegateIterator.hasNext();
    }

    public final Object next() {
        return this.o0000OO0.convertTo.invoke(this.delegateIterator.next());
    }

    public final void remove() {
        this.delegateIterator.remove();
    }
}
