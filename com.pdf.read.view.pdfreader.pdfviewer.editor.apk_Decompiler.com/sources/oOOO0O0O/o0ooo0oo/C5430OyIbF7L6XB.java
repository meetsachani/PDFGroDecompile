package oOOO0O0O.o0Ooo0oo;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooo.C5209OoooOoo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C5430OyIbF7L6XB extends C5209OoooOoo implements C5435eyd3OXAZgV {
    public ConcurrentMap<Object, Object> asMap() {
        return delegate().asMap();
    }

    public void cleanUp() {
        delegate().cleanUp();
    }

    public abstract C5435eyd3OXAZgV delegate();

    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return delegate().get(obj, callable);
    }

    public ImmutableMap<Object, Object> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    public Object getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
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

    public C5432SJowARcXwM stats() {
        return delegate().stats();
    }

    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
