package co.touchlab.stately.collections;

import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r extends Wja3o2vx62 implements ListIterator {
    /* access modifiers changed from: private */
    public final ListIterator<Object> del;
    private final Object root;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(Object obj, ListIterator listIterator) {
        super(obj, listIterator);
        C8255OooO0o0.OooOOO0(obj, "root");
        C8255OooO0o0.OooOOO0(listIterator, "del");
        this.root = obj;
        this.del = listIterator;
    }

    public final void add(Object obj) {
        Object obj2 = this.root;
        ConcurrentMutableListIterator$add$1 concurrentMutableListIterator$add$1 = new ConcurrentMutableListIterator$add$1(this, obj);
        synchronized (obj2) {
            concurrentMutableListIterator$add$1.invoke();
        }
    }

    public final boolean hasPrevious() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableListIterator$hasPrevious$1 concurrentMutableListIterator$hasPrevious$1 = new ConcurrentMutableListIterator$hasPrevious$1(this);
        synchronized (obj) {
            invoke = concurrentMutableListIterator$hasPrevious$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final int nextIndex() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableListIterator$nextIndex$1 concurrentMutableListIterator$nextIndex$1 = new ConcurrentMutableListIterator$nextIndex$1(this);
        synchronized (obj) {
            invoke = concurrentMutableListIterator$nextIndex$1.invoke();
        }
        return ((Number) invoke).intValue();
    }

    public final Object previous() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableListIterator$previous$1 concurrentMutableListIterator$previous$1 = new ConcurrentMutableListIterator$previous$1(this);
        synchronized (obj) {
            invoke = concurrentMutableListIterator$previous$1.invoke();
        }
        return invoke;
    }

    public final int previousIndex() {
        Object invoke;
        Object obj = this.root;
        ConcurrentMutableListIterator$previousIndex$1 concurrentMutableListIterator$previousIndex$1 = new ConcurrentMutableListIterator$previousIndex$1(this);
        synchronized (obj) {
            invoke = concurrentMutableListIterator$previousIndex$1.invoke();
        }
        return ((Number) invoke).intValue();
    }

    public final void set(Object obj) {
        Object obj2 = this.root;
        ConcurrentMutableListIterator$set$1 concurrentMutableListIterator$set$1 = new ConcurrentMutableListIterator$set$1(this, obj);
        synchronized (obj2) {
            concurrentMutableListIterator$set$1.invoke();
        }
    }
}
