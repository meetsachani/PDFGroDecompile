package oOOO0O0O.o0Ooo;

import java.util.NoSuchElementException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5171HISPj7KHQ7 extends o00O00OO {
    private int position;
    private final int size;

    public C5171HISPj7KHQ7(int i, int i2) {
        C5505OooOOO0.OoooO(i2, i);
        this.size = i;
        this.position = i2;
    }

    public abstract Object HISPj7KHQ7(int i);

    public final boolean hasNext() {
        return this.position < this.size;
    }

    public final boolean hasPrevious() {
        return this.position > 0;
    }

    public final Object next() {
        if (hasNext()) {
            int i = this.position;
            this.position = i + 1;
            return HISPj7KHQ7(i);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.position;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i = this.position - 1;
            this.position = i;
            return HISPj7KHQ7(i);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.position - 1;
    }
}
