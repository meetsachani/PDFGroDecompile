package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;

public final class eyd3OXAZgV extends HISPj7KHQ7 implements List, C8274eyd3OXAZgV {
    /* access modifiers changed from: private */
    public final List<Object> del;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Object obj, List list) {
        super(obj, list);
        C8255OooO0o0.OooOOO0(list, "del");
        this.del = list;
    }

    public final void add(int i, Object obj) {
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$add$1 concurrentMutableList$add$1 = new ConcurrentMutableList$add$1(this, i, obj);
        synchronized (DxDJysLV5r) {
            concurrentMutableList$add$1.invoke();
        }
    }

    public final boolean addAll(int i, Collection collection) {
        Object invoke;
        C8255OooO0o0.OooOOO0(collection, "elements");
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$addAll$1 concurrentMutableList$addAll$1 = new ConcurrentMutableList$addAll$1(this, i, collection);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$addAll$1.invoke();
        }
        return ((Boolean) invoke).booleanValue();
    }

    public final Object get(int i) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$get$1 concurrentMutableList$get$1 = new ConcurrentMutableList$get$1(this, i);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$get$1.invoke();
        }
        return invoke;
    }

    public final int indexOf(Object obj) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$indexOf$1 concurrentMutableList$indexOf$1 = new ConcurrentMutableList$indexOf$1(this, obj);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$indexOf$1.invoke();
        }
        return ((Number) invoke).intValue();
    }

    public final int lastIndexOf(Object obj) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$lastIndexOf$1 concurrentMutableList$lastIndexOf$1 = new ConcurrentMutableList$lastIndexOf$1(this, obj);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$lastIndexOf$1.invoke();
        }
        return ((Number) invoke).intValue();
    }

    public final ListIterator listIterator() {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$listIterator$1 concurrentMutableList$listIterator$1 = new ConcurrentMutableList$listIterator$1(this);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$listIterator$1.invoke();
        }
        return (ListIterator) invoke;
    }

    public final Object remove(int i) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$removeAt$1 concurrentMutableList$removeAt$1 = new ConcurrentMutableList$removeAt$1(this, i);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$removeAt$1.invoke();
        }
        return invoke;
    }

    public final Object set(int i, Object obj) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$set$1 concurrentMutableList$set$1 = new ConcurrentMutableList$set$1(this, i, obj);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$set$1.invoke();
        }
        return invoke;
    }

    public final List subList(int i, int i2) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$subList$1 concurrentMutableList$subList$1 = new ConcurrentMutableList$subList$1(this, i, i2);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$subList$1.invoke();
        }
        return (List) invoke;
    }

    public final ListIterator listIterator(int i) {
        Object invoke;
        Object DxDJysLV5r = DxDJysLV5r();
        ConcurrentMutableList$listIterator$2 concurrentMutableList$listIterator$2 = new ConcurrentMutableList$listIterator$2(this, i);
        synchronized (DxDJysLV5r) {
            invoke = concurrentMutableList$listIterator$2.invoke();
        }
        return (ListIterator) invoke;
    }
}
