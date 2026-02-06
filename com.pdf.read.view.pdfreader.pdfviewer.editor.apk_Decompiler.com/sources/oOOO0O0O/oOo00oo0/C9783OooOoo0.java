package oOOO0O0O.oOo00Oo0;

import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOoo0  reason: case insensitive filesystem */
public final class C9783OooOoo0 extends C9793Oooo0oO implements ListIterator {
    private final C9780OooOoO0 constraint;
    private final ListIterator<Object> delegate;

    public C9783OooOoo0(ListIterator listIterator, C9780OooOoO0 oooOoO0) {
        this.delegate = listIterator;
        this.constraint = oooOoO0;
    }

    public final Iterator HISPj7KHQ7() {
        return this.delegate;
    }

    public final void add(Object obj) {
        this.constraint.BsUTWEAMAI(obj);
        this.delegate.add(obj);
    }

    public final Object delegate() {
        return this.delegate;
    }

    public final boolean hasPrevious() {
        return this.delegate.hasPrevious();
    }

    public final int nextIndex() {
        return this.delegate.nextIndex();
    }

    public final Object previous() {
        return this.delegate.previous();
    }

    public final int previousIndex() {
        return this.delegate.previousIndex();
    }

    public final void set(Object obj) {
        this.constraint.BsUTWEAMAI(obj);
        this.delegate.set(obj);
    }
}
