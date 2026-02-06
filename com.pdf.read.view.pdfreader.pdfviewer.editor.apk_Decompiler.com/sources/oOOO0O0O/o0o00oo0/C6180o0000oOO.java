package oOOO0O0O.o0o00oo0;

import java.util.ListIterator;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oOO  reason: case insensitive filesystem */
public final class C6180o0000oOO implements ListIterator {
    ListIterator<String> iter;
    final /* synthetic */ C6183o0000oo0 this$0;
    final /* synthetic */ int val$index;

    public C6180o0000oOO(C6183o0000oo0 o0000oo0, int i) {
        this.this$0 = o0000oo0;
        this.val$index = i;
        this.iter = o0000oo0.list.listIterator(i);
    }

    public boolean hasNext() {
        return this.iter.hasNext();
    }

    public boolean hasPrevious() {
        return this.iter.hasPrevious();
    }

    public int nextIndex() {
        return this.iter.nextIndex();
    }

    public int previousIndex() {
        return this.iter.previousIndex();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public void add(String str) {
        throw new UnsupportedOperationException();
    }

    public String next() {
        return this.iter.next();
    }

    public String previous() {
        return this.iter.previous();
    }

    public void set(String str) {
        throw new UnsupportedOperationException();
    }
}
