package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoo.SJowARcXwM  reason: case insensitive filesystem */
public final class C8321SJowARcXwM implements Iterator, C8271HISPj7KHQ7 {
    private Object nextItem;
    private int nextState = -2;
    public final /* synthetic */ C8319OyIbF7L6XB o0000OO0;

    public C8321SJowARcXwM(C8319OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
    }

    public final void HISPj7KHQ7() {
        Object obj;
        int i = this.nextState;
        C8319OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (i == -2) {
            obj = oyIbF7L6XB.getInitialValue.invoke();
        } else {
            Function1 eyd3OXAZgV = oyIbF7L6XB.getNextValue;
            Object obj2 = this.nextItem;
            C8255OooO0o0.OooOO0(obj2);
            obj = eyd3OXAZgV.invoke(obj2);
        }
        this.nextItem = obj;
        this.nextState = obj == null ? 0 : 1;
    }

    public final boolean hasNext() {
        if (this.nextState < 0) {
            HISPj7KHQ7();
        }
        return this.nextState == 1;
    }

    public final Object next() {
        if (this.nextState < 0) {
            HISPj7KHQ7();
        }
        if (this.nextState != 0) {
            Object obj = this.nextItem;
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.nextState = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
