package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ConcurrentHashMultiset;
import com.ping.comed.collect.OooOOOO;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOo0O  reason: case insensitive filesystem */
public final class C9777OooOo0O extends C9793Oooo0oO {
    private C9836o0000ooO last;
    public final /* synthetic */ Iterator o0000OO;
    public final /* synthetic */ ConcurrentHashMultiset o0000OO0;

    public C9777OooOo0O(ConcurrentHashMultiset concurrentHashMultiset, OooOOOO oooOOOO) {
        this.o0000OO0 = concurrentHashMultiset;
        this.o0000OO = oooOOOO;
    }

    public final Iterator HISPj7KHQ7() {
        return this.o0000OO;
    }

    public final Object delegate() {
        return this.o0000OO;
    }

    public final Object next() {
        C9836o0000ooO o0000ooo = (C9836o0000ooO) super.next();
        this.last = o0000ooo;
        return o0000ooo;
    }

    public final void remove() {
        C9850o000Ooo.OooO00o(this.last != null);
        this.o0000OO0.setCount(this.last.getElement(), 0);
        this.last = null;
    }
}
