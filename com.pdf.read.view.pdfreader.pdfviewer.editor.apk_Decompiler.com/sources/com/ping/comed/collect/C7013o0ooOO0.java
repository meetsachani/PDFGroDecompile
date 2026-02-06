package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9793Oooo0oO;

/* renamed from: com.ping.comed.collect.o0ooOO0  reason: case insensitive filesystem */
public final class C7013o0ooOO0 extends C9793Oooo0oO {
    public final /* synthetic */ Iterator o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Synchronized$SynchronizedCollection o0000OOO;

    public /* synthetic */ C7013o0ooOO0(Synchronized$SynchronizedCollection synchronized$SynchronizedCollection, Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = synchronized$SynchronizedCollection;
        this.o0000OO = it2;
    }

    public final Iterator HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Object delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                return new HISPj7KHQ7(this, (Map.Entry) super.next(), 1);
            default:
                return o0ooOOo.Wja3o2vx62(((Synchronized$SynchronizedAsMapValues) this.o0000OOO).mutex, (Collection) super.next());
        }
    }
}
