package com.ping.comed.collect;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

/* renamed from: com.ping.comed.collect.OooOooO  reason: case insensitive filesystem */
public final class C6980OooOooO extends C9852o000OooO {
    public final /* synthetic */ Iterator o0000OO0;

    public C6980OooOooO(C9852o000OooO o000oooo) {
        this.o0000OO0 = o000oooo;
    }

    public final boolean hasNext() {
        return this.o0000OO0.hasNext();
    }

    public final Object next() {
        return new C6978OooOoo((Map.Entry) this.o0000OO0.next());
    }
}
