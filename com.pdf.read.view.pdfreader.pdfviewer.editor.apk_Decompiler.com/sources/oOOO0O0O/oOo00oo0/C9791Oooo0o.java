package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6971OooOOoo;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooo0o  reason: case insensitive filesystem */
public abstract class C9791Oooo0o extends C6971OooOOoo implements ConcurrentMap {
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
