package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4899OooOo0o;
import com.google.common.collect.ConcurrentHashMultiset;
import java.util.Iterator;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo.Oooo0O0  reason: case insensitive filesystem */
public final class C5194Oooo0O0 extends C5209OoooOoo implements Iterator {
    private C5250o000OO0o last;
    public final /* synthetic */ ConcurrentHashMultiset o0000OO;
    public final /* synthetic */ Iterator o0000OO0;

    public C5194Oooo0O0(ConcurrentHashMultiset concurrentHashMultiset, C4899OooOo0o oooOo0o) {
        this.o0000OO = concurrentHashMultiset;
        this.o0000OO0 = oooOo0o;
    }

    public final Object delegate() {
        return this.o0000OO0;
    }

    public final boolean hasNext() {
        return this.o0000OO0.hasNext();
    }

    public final Object next() {
        C5250o000OO0o o000oo0o = (C5250o000OO0o) this.o0000OO0.next();
        this.last = o000oo0o;
        return o000oo0o;
    }

    public final void remove() {
        C5505OooOOO0.OoooOoO(this.last != null, "no calls to next() since the last call to remove()");
        this.o0000OO.setCount(this.last.getElement(), 0);
        this.last = null;
    }
}
