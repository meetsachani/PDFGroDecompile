package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.R7N8DF4OVS;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.oO00OOOo.OooOOOo  reason: case insensitive filesystem */
public final class C7300OooOOOo extends AbstractCollection {
    private final ConcurrentMap<?, ?> map;
    public final /* synthetic */ R7N8DF4OVS o0000OO0;

    public C7300OooOOOo(R7N8DF4OVS r7n8df4ovs, ConcurrentMap concurrentMap) {
        this.o0000OO0 = r7n8df4ovs;
        this.map = concurrentMap;
    }

    public final void clear() {
        this.map.clear();
    }

    public final boolean contains(Object obj) {
        return this.map.containsValue(obj);
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    public final Iterator iterator() {
        return new C7296OooO0o0(this.o0000OO0, 2);
    }

    public final int size() {
        return this.map.size();
    }
}
