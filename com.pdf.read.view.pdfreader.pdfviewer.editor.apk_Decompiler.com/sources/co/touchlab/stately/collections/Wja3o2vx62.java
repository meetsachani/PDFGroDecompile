package co.touchlab.stately.collections;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public class Wja3o2vx62 implements Iterator, C8271HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final Iterator<Object> del;
    private final Object root;

    public Wja3o2vx62(Object obj, Iterator it2) {
        C8255OooO0o0.OooOOO0(obj, "root");
        C8255OooO0o0.OooOOO0(it2, "del");
        this.root = obj;
        this.del = it2;
    }

    public final boolean hasNext() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableIterator$hasNext$1 concurrentMutableIterator$hasNext$1 = new ConcurrentMutableIterator$hasNext$1(this);
        synchronized (obj) {
            invoke = concurrentMutableIterator$hasNext$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final Object next() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableIterator$next$1 concurrentMutableIterator$next$1 = new ConcurrentMutableIterator$next$1(this);
        synchronized (obj) {
            invoke = concurrentMutableIterator$next$1.invoke();
        }
        return invoke;
    }

    public final void remove() {
        Object obj = this.root;
        ConcurrentMutableIterator$remove$1 concurrentMutableIterator$remove$1 = new ConcurrentMutableIterator$remove$1(this);
        synchronized (obj) {
            concurrentMutableIterator$remove$1.invoke();
        }
    }
}
