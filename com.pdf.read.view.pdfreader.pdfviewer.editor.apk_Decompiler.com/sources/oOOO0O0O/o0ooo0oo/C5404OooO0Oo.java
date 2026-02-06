package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.R7N8DF4OVS;
import java.util.AbstractSet;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C5404OooO0Oo extends AbstractSet {
    public final ConcurrentMap o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;

    public C5404OooO0Oo(ConcurrentMap concurrentMap) {
        this.o0000OO = concurrentMap;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((R7N8DF4OVS) this.o0000OO).clear();
                return;
            default:
                this.o0000OO.clear();
                return;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return ((R7N8DF4OVS) this.o0000OO).isEmpty();
            default:
                return this.o0000OO.isEmpty();
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((R7N8DF4OVS) this.o0000OO).size();
            default:
                return this.o0000OO.size();
        }
    }

    public Object[] toArray() {
        switch (this.o0000OO0) {
            case 0:
                return R7N8DF4OVS.HISPj7KHQ7(this).toArray();
            default:
                return super.toArray();
        }
    }

    public C5404OooO0Oo(R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = r7n8df4ovs;
    }

    public Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 0:
                return R7N8DF4OVS.HISPj7KHQ7(this).toArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }
}
