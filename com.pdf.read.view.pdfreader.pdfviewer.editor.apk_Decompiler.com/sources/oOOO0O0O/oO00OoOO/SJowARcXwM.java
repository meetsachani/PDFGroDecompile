package oOOO0O0O.oO00OOOo;

import com.ping.comed.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.oOo00Oo0.C9796OoooO0;

public abstract class SJowARcXwM extends C9796OoooO0 implements eyd3OXAZgV {
    public ConcurrentMap<Object, Object> asMap() {
        return delegate().asMap();
    }

    public void cleanUp() {
        delegate().cleanUp();
    }

    public abstract eyd3OXAZgV delegate();

    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return delegate().get(obj, callable);
    }

    public ImmutableMap<Object, Object> getAllPresent(Iterable<?> iterable) {
        return delegate().getAllPresent(iterable);
    }

    public Object getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    public void invalidateAll() {
        delegate().invalidateAll();
    }

    public void put(Object obj, Object obj2) {
        delegate().put(obj, obj2);
    }

    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    public long size() {
        return delegate().size();
    }

    public cWbN6pumKk stats() {
        return delegate().stats();
    }

    public void invalidateAll(Iterable<?> iterable) {
        delegate().invalidateAll(iterable);
    }
}
