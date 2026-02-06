package oOOO0O0O.o0o00oo0;

import java.util.Iterator;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oOo  reason: case insensitive filesystem */
public final class C6181o0000oOo implements Iterator {
    Iterator<String> iter;
    final /* synthetic */ C6183o0000oo0 this$0;

    public C6181o0000oOo(C6183o0000oo0 o0000oo0) {
        this.this$0 = o0000oo0;
        this.iter = o0000oo0.list.iterator();
    }

    public boolean hasNext() {
        return this.iter.hasNext();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public String next() {
        return this.iter.next();
    }
}
