package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8273Wja3o2vx62;

public abstract class HISPj7KHQ7 implements Collection, C8273Wja3o2vx62 {
    /* access modifiers changed from: private */
    public final Collection<Object> del;
    private final Object syncTarget;

    public HISPj7KHQ7(Object obj, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "del");
        this.del = collection;
        this.syncTarget = obj == null ? this : obj;
    }

    public final Object DxDJysLV5r() {
        return this.syncTarget;
    }

    public final boolean add(Object obj) {
        Object invoke;
        Object obj2 = this.syncTarget;
        ConcurrentMutableCollection$add$1 concurrentMutableCollection$add$1 = new ConcurrentMutableCollection$add$1(this, obj);
        synchronized (obj2) {
            invoke = concurrentMutableCollection$add$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean addAll(Collection collection) {
        Object invoke;
        C8255OooO0o0.OooOOO0(collection, "elements");
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$addAll$1 concurrentMutableCollection$addAll$1 = new ConcurrentMutableCollection$addAll$1(this, collection);
        synchronized (obj) {
            invoke = concurrentMutableCollection$addAll$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final void clear() {
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$clear$1 concurrentMutableCollection$clear$1 = new ConcurrentMutableCollection$clear$1(this);
        synchronized (obj) {
            concurrentMutableCollection$clear$1.invoke();
        }
    }

    public final boolean contains(Object obj) {
        Object invoke;
        Object obj2 = this.syncTarget;
        ConcurrentMutableCollection$contains$1 concurrentMutableCollection$contains$1 = new ConcurrentMutableCollection$contains$1(this, obj);
        synchronized (obj2) {
            invoke = concurrentMutableCollection$contains$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean containsAll(Collection collection) {
        Object invoke;
        C8255OooO0o0.OooOOO0(collection, "elements");
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$containsAll$1 concurrentMutableCollection$containsAll$1 = new ConcurrentMutableCollection$containsAll$1(this, collection);
        synchronized (obj) {
            invoke = concurrentMutableCollection$containsAll$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean isEmpty() {
        Object invoke;
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$isEmpty$1 concurrentMutableCollection$isEmpty$1 = new ConcurrentMutableCollection$isEmpty$1(this);
        synchronized (obj) {
            invoke = concurrentMutableCollection$isEmpty$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final Iterator iterator() {
        Object invoke;
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$iterator$1 concurrentMutableCollection$iterator$1 = new ConcurrentMutableCollection$iterator$1(this);
        synchronized (obj) {
            invoke = concurrentMutableCollection$iterator$1.invoke();
        }
        return (Iterator) invoke;
    }

    public final boolean remove(Object obj) {
        Object invoke;
        Object obj2 = this.syncTarget;
        ConcurrentMutableCollection$remove$1 concurrentMutableCollection$remove$1 = new ConcurrentMutableCollection$remove$1(this, obj);
        synchronized (obj2) {
            invoke = concurrentMutableCollection$remove$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean removeAll(Collection collection) {
        Object invoke;
        C8255OooO0o0.OooOOO0(collection, "elements");
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$removeAll$1 concurrentMutableCollection$removeAll$1 = new ConcurrentMutableCollection$removeAll$1(this, collection);
        synchronized (obj) {
            invoke = concurrentMutableCollection$removeAll$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean retainAll(Collection collection) {
        Object invoke;
        C8255OooO0o0.OooOOO0(collection, "elements");
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$retainAll$1 concurrentMutableCollection$retainAll$1 = new ConcurrentMutableCollection$retainAll$1(this, collection);
        synchronized (obj) {
            invoke = concurrentMutableCollection$retainAll$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final int size() {
        Object invoke;
        Object obj = this.syncTarget;
        ConcurrentMutableCollection$size$1 concurrentMutableCollection$size$1 = new ConcurrentMutableCollection$size$1(this);
        synchronized (obj) {
            invoke = concurrentMutableCollection$size$1.invoke();
        }
        return ((Number) invoke).intValue();
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
