package oOOO0O0O.oOo00Oo0;

import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooO0O  reason: case insensitive filesystem */
public abstract class C9798OoooO0O extends C9792Oooo0o0 implements Queue {
    public abstract Queue delegate();

    public Object element() {
        return delegate().element();
    }

    public Object peek() {
        return delegate().peek();
    }

    public Object poll() {
        return delegate().poll();
    }

    public Object remove() {
        return delegate().remove();
    }

    public boolean standardOffer(Object obj) {
        try {
            return add(obj);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public Object standardPeek() {
        try {
            return element();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    public Object standardPoll() {
        try {
            return remove();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }
}
