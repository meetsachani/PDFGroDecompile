package oOOO0O0O.oOo00Oo0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oOo00Oo0.o0ooOoO  reason: case insensitive filesystem */
public final class C9861o0ooOoO implements Iterator {
    private boolean hasPeeked;
    private final Iterator<Object> iterator;
    private Object peekedElement;

    public C9861o0ooOoO(Iterator it2) {
        it2.getClass();
        this.iterator = it2;
    }

    public final Object HISPj7KHQ7() {
        if (!this.hasPeeked) {
            this.peekedElement = this.iterator.next();
            this.hasPeeked = true;
        }
        return this.peekedElement;
    }

    public final boolean hasNext() {
        return this.hasPeeked || this.iterator.hasNext();
    }

    public final Object next() {
        if (!this.hasPeeked) {
            return this.iterator.next();
        }
        Object obj = this.peekedElement;
        this.hasPeeked = false;
        this.peekedElement = null;
        return obj;
    }

    public final void remove() {
        C6887OooO0oo.OooOOo(!this.hasPeeked, "Can't remove after you've peeked at next");
        this.iterator.remove();
    }
}
