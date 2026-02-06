package oOOO0O0O.o0Ooo;

import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.o0Ooo.o000oOoO  reason: case insensitive filesystem */
public abstract class C5275o000oOoO extends C5205OoooOOO implements ConcurrentMap {
    public abstract ConcurrentMap delegate();

    public Object putIfAbsent(Object obj, Object obj2) {
        return delegate().putIfAbsent(obj, obj2);
    }

    public boolean remove(Object obj, Object obj2) {
        return delegate().remove(obj, obj2);
    }

    public Object replace(Object obj, Object obj2) {
        return delegate().replace(obj, obj2);
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        return delegate().replace(obj, obj2, obj3);
    }
}
