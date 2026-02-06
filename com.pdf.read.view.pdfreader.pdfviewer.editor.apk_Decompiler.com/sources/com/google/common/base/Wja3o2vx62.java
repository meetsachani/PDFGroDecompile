package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class Wja3o2vx62 implements Iterator {
    private Object next;
    private AbstractIterator$State state = AbstractIterator$State.NOT_READY;

    public abstract Object HISPj7KHQ7();

    public final void Wja3o2vx62() {
        this.state = AbstractIterator$State.DONE;
    }

    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.state;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        C5505OooOOO0.OoooOo0(abstractIterator$State != abstractIterator$State2);
        int i = HISPj7KHQ7.HISPj7KHQ7[this.state.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        this.state = abstractIterator$State2;
        this.next = HISPj7KHQ7();
        if (this.state == AbstractIterator$State.DONE) {
            return false;
        }
        this.state = AbstractIterator$State.READY;
        return true;
    }

    public final Object next() {
        if (hasNext()) {
            this.state = AbstractIterator$State.NOT_READY;
            Object obj = this.next;
            this.next = null;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
