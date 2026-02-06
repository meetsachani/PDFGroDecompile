package oOOO0O0O.o0O0O0o;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o0O0OO0O.C3786OooO0Oo;

public final class BsUTWEAMAI {
    private final C0798eyd3OXAZgV registeredResourceClassCache = new C0787OooOOo();
    private final AtomicReference<C3786OooO0Oo> resourceClassKeyRef = new AtomicReference<>();

    public final List HISPj7KHQ7(Class cls, Class cls2, Class cls3) {
        List list;
        C3786OooO0Oo andSet = this.resourceClassKeyRef.getAndSet((Object) null);
        if (andSet == null) {
            andSet = new C3786OooO0Oo(cls, cls2, cls3);
        } else {
            andSet.HISPj7KHQ7(cls, cls2, cls3);
        }
        synchronized (this.registeredResourceClassCache) {
            list = (List) this.registeredResourceClassCache.get(andSet);
        }
        this.resourceClassKeyRef.set(andSet);
        return list;
    }

    public final void Wja3o2vx62(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.registeredResourceClassCache) {
            this.registeredResourceClassCache.put(new C3786OooO0Oo(cls, cls2, cls3), list);
        }
    }
}
